package online.kingdomkeys.kingdomkeys.client.render.magic;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.util.FastColor;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.neoforged.neoforge.client.event.RenderLivingEvent;
import online.kingdomkeys.kingdomkeys.data.PlayerData;
import online.kingdomkeys.kingdomkeys.effects.ModMobEffects;
import online.kingdomkeys.kingdomkeys.network.stc.SCMagicEffectPacket;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

import static online.kingdomkeys.kingdomkeys.client.render.magic.MagicShapes.color;
import static online.kingdomkeys.kingdomkeys.client.render.magic.MagicShapes.easeOut;

/** Effects of the spells that have no entity of their own: domes, impacts, healing and the clocks of Stop and Slow */
@EventBusSubscriber(value = Dist.CLIENT)
public class MagicEffectRenderer {

	public static final int GRAVITY_COLOR = 0xC070FF, WARP_COLOR = 0xE8B040;

	private static final float DOME_RADIUS = 1.5F, HEXAGON_SIZE = 0.93F;

	private static final Map<Integer, Integer> DOMES = new HashMap<>();
	private static final List<Effect> EFFECTS = new ArrayList<>();
	// How long the effect of each entity was going to last
	private static final Map<LivingEntity, Integer> STOPPED = new WeakHashMap<>(), SLOWED = new WeakHashMap<>();

	private record Effect(SCMagicEffectPacket packet, int start) {}

	public static void add(SCMagicEffectPacket packet) {
		EFFECTS.add(new Effect(packet, Minecraft.getInstance().levelRenderer.getTicks()));
	}

	@SubscribeEvent
	public static void render(RenderLevelStageEvent event) {
		if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_PARTICLES) {
			return;
		}
		Minecraft mc = Minecraft.getInstance();
		MultiBufferSource.BufferSource buffers = mc.renderBuffers().bufferSource();
		VertexConsumer consumer = buffers.getBuffer(MagicShapes.TRANSLUCENT);
		PoseStack poseStack = event.getPoseStack();
		Vec3 camera = event.getCamera().getPosition();
		float partialTick = event.getPartialTick().getGameTimeDeltaPartialTick(false);

		for (Player player : mc.level.players()) {
			PlayerData playerData = PlayerData.get(player);
			if (playerData == null || playerData.getReflectTicks() <= 0) {
				DOMES.remove(player.getId());
				continue;
			}
			float age = event.getRenderTick() - DOMES.computeIfAbsent(player.getId(), id -> event.getRenderTick()) + partialTick;
			Vec3 centre = player.getPosition(partialTick).add(0, 1, 0).subtract(camera);
			poseStack.pushPose();
			poseStack.translate(centre.x, centre.y, centre.z);
			dome(poseStack, consumer, centre, age, playerData.getReflectTicks() - partialTick, playerData.getReflectActive());
			poseStack.popPose();
		}

		EFFECTS.removeIf(effect -> event.getRenderTick() - effect.start >= effect.packet.magicType().ticks);
		for (Effect effect : EFFECTS) {
			SCMagicEffectPacket packet = effect.packet;
			float age = event.getRenderTick() - effect.start + partialTick;
			float progress = Math.min(1, age / packet.magicType().ticks);
			Entity entity = mc.level.getEntity(packet.entity());
			Vec3 centre = (entity == null ? packet.pos() : entity.getPosition(partialTick)).subtract(camera);
			float height = entity == null ? 2 : entity.getBbHeight();

			poseStack.pushPose();
			poseStack.translate(centre.x, centre.y, centre.z);
			switch (packet.magicType()) {
				case REFLECT -> burst(poseStack, consumer, centre, packet.size(), progress);
				case GRAVITY -> crush(poseStack, consumer, centre, packet.pos(), packet.size(), age);
				case WARP -> implode(poseStack, consumer, centre, packet.size(), age);
				case WATER -> splash(poseStack.last(), consumer, packet.size(), progress);
				case CURE -> cure(poseStack.last(), consumer, event.getCamera(), height, packet.size(), age);
				case ESUNA -> esuna(poseStack.last(), consumer, event.getCamera(), height, age);
				case FIRE -> explosion(poseStack, consumer, centre, packet.size(), packet.color(), progress, age, false);
				case THUNDER -> discharge(poseStack.last(), consumer, packet.size(), progress, age);
				case ICE -> freeze(poseStack, consumer, packet.size(), progress, age);
				case ICICLES -> icicles(poseStack, consumer, centre, packet.pos().hashCode(), packet.size(), age);
				case ZERO_GRAVITY -> lift(poseStack.last(), consumer, packet.size(), age);
				case STATUS -> aura(poseStack.last(), consumer, event.getCamera(), packet.size(), packet.color(), progress, age);
			}
			poseStack.popPose();
		}
		buffers.endBatch(MagicShapes.TRANSLUCENT);

		VertexConsumer glow = buffers.getBuffer(MagicShapes.GLOW);
		for (Effect effect : EFFECTS) {
			SCMagicEffectPacket packet = effect.packet;
			float age = event.getRenderTick() - effect.start + partialTick, progress = Math.min(1, age / packet.magicType().ticks);
			Vec3 centre = packet.pos().subtract(camera);
			poseStack.pushPose();
			poseStack.translate(centre.x, centre.y, centre.z);
			switch (packet.magicType()) {
				case FIRE -> explosion(poseStack, glow, centre, packet.size(), packet.color(), progress, age, true);
				case ICICLES -> {
					MagicShapes.light(poseStack, glow, event.getCamera().rotation(), packet.size() * 0.7F * easeOut(age / 3F), 0x90D8FF, 0.45F * (1 - progress));
					MagicShapes.light(poseStack, glow, event.getCamera().rotation(), packet.size() * 0.35F * easeOut(age / 3F), 0xFFFFFF, 1 - progress);
				}
			}
			poseStack.popPose();
		}
		buffers.endBatch(MagicShapes.GLOW);
	}

	// Once hit it turns bright, as it is going to strike back when it ends
	private static void dome(PoseStack poseStack, VertexConsumer consumer, Vec3 view, float age, float remaining, boolean charged) {
		float radius = DOME_RADIUS * easeOut(age / 5F);
		float alpha = (charged ? 1.5F : Mth.clamp(remaining / 5F, 0, 1)) * insideAlpha(view, radius);
		float sweep = age % 24 / 24F * 3F - 1.5F;
		MagicShapes.sphere(poseStack, consumer, view, radius, 1, HEXAGON_SIZE, (point, rim, border) -> {
			float shine = Math.max(0, 1 - Math.abs(point.y - sweep) * 4) * 0.25F;
			return color(charged ? 0xE8FCFF : 0x8FE0FF, alpha * (shine + (border ? 0.35F + 0.35F * rim : 0.03F + 0.12F * rim)));
		});
	}

	// The hexagons fly apart as they shrink
	private static void burst(PoseStack poseStack, VertexConsumer consumer, Vec3 view, float reach, float progress) {
		float radius = Mth.lerp(easeOut(progress), DOME_RADIUS, reach * 1.3F);
		float alpha = (1 - progress) * insideAlpha(view, radius);
		MagicShapes.sphere(poseStack, consumer, view, radius, 1, HEXAGON_SIZE * (1 - progress * 0.8F), (point, rim, border) -> color(0xE8FCFF, alpha * (border ? 0.9F : 0.35F)));
	}

	// It ends flattened from top to bottom against the ground, or against its own bottom if there is no ground within reach
	private static void crush(PoseStack poseStack, VertexConsumer consumer, Vec3 view, Vec3 pos, float reach, float age) {
		float left = Mth.clamp((SCMagicEffectPacket.MagicType.GRAVITY.ticks - age) / 6F, 0, 1);
		float radius = reach * easeOut(age / 4F) * (1.2F - 0.2F * left);
		float height = left * left;
		if (height < 1) {
			// The centre is a block above the impact, so it starts there to not begin inside a ceiling
			Vec3 ground = Minecraft.getInstance().level.clip(new ClipContext(pos.subtract(0, 1, 0), pos.subtract(0, reach, 0), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, CollisionContext.empty())).getLocation();
			poseStack.translate(0, (ground.y + 0.05 - pos.y) * (1 - height), 0);
		}
		MagicShapes.darkSphere(poseStack, consumer, view, radius, height, age, GRAVITY_COLOR, left * insideAlpha(view, radius));
	}

	// It swallows itself, spinning faster and faster
	private static void implode(PoseStack poseStack, VertexConsumer consumer, Vec3 view, float reach, float age) {
		float left = Mth.clamp((SCMagicEffectPacket.MagicType.WARP.ticks - age) / 9F, 0, 1);
		float radius = reach * easeOut(age / 5F) * left * left;
		MagicShapes.darkSphere(poseStack, consumer, view, radius, 1, age * age * 0.15F, WARP_COLOR, insideAlpha(view, radius));
	}

	// A crown of water that rises and falls as it widens, and a ripple under it
	private static void splash(PoseStack.Pose pose, VertexConsumer consumer, float reach, float progress) {
		float radius = reach * easeOut(progress), left = 1 - progress;
		float height = Math.min(reach, 2.5F) * 0.8F * Mth.sin(progress * Mth.PI);
		MagicShapes.ring(pose, consumer, radius, 0, color(0x2E86E8, 0.65F * left), radius * 1.25F, height, color(0xE4F8FF, 0.8F * left), 0.5F);
		MagicShapes.ring(pose, consumer, radius, 0.05F, color(0xE4F8FF, 0.6F * left), radius * 1.6F, 0.05F, color(0x2E86E8, 0), 0);
	}

	private static void cure(PoseStack.Pose pose, VertexConsumer consumer, Camera camera, float height, float tier, float age) {
		float opening = easeOut(age / 12F), radius = opening * (0.7F + 0.3F * tier);
		MagicShapes.ring(pose, consumer, radius, 0.05F, color(0xC8FFB0, 0.7F * (1 - opening)), radius * 0.6F, 0.05F, color(0x50E070, 0), 0);
		stars(pose, consumer, camera, height, (int) (tier * 8), age, 0x5CF07C, 0xD8FF80);
	}

	// Rings of light going up the body
	private static void esuna(PoseStack.Pose pose, VertexConsumer consumer, Camera camera, float height, float age) {
		for (int delay = 0; delay <= 8; delay += 8) {
			float progress = Mth.clamp((age - delay) / 16F, 0, 1), y = progress * height * 1.1F;
			MagicShapes.ring(pose, consumer, 0.75F, y, color(0xFFFBE0, 0.9F * Mth.sin(progress * Mth.PI)), 0.75F, y - 0.5F, color(0xFFD860, 0), 0);
		}
		stars(pose, consumer, camera, height, 8, age, 0xFFE070, 0xC0F0FF);
	}

	// A blaze with smaller flames moving away from it. The glow is what burns inside each of them
	private static void explosion(PoseStack poseStack, VertexConsumer consumer, Vec3 view, float reach, int rgb, float progress, float age, boolean glow) {
		float rise = easeOut(progress * 2.5F), radius = reach * (0.3F + 0.6F * easeOut(progress));
		float alpha = (1 - progress * progress) * insideAlpha(view, radius) * (glow ? 0.7F : 0.85F);
		int bright = FastColor.ARGB32.lerp(0.5F, 0xFF000000 | rgb, 0xFFFFF4C0), dark = FastColor.ARGB32.lerp(0.4F, 0xFF000000 | rgb, 0xFF500000);
		int bottom = glow ? bright : rgb, top = glow ? rgb : dark;
		float width = glow ? 0.55F : 1, height = glow ? 0.7F : 1;

		if (!glow) {
			MagicShapes.ring(poseStack.last(), consumer, radius * 0.3F, 0.05F, color(bright, 0.6F * alpha), radius * 1.4F, 0.05F, color(rgb, 0), 0);
		}
		MagicShapes.flames(poseStack.last(), consumer, reach * 2 * rise * height, reach * 0.4F * width, age, bottom, top, alpha);
		for (int i = 0; i < 6; i++) {
			float angle = Mth.TWO_PI * i / 6;
			poseStack.pushPose();
			poseStack.translate(Mth.cos(angle) * radius, 0, Mth.sin(angle) * radius);
			MagicShapes.flames(poseStack.last(), consumer, reach * 1.1F * rise * height, reach * 0.2F * width, age + i * 11, bottom, top, alpha);
			poseStack.popPose();
		}
	}

	// Rings of lightning that change shape every tick
	private static void discharge(PoseStack.Pose pose, VertexConsumer consumer, float reach, float progress, float age) {
		RandomSource random = RandomSource.create((long) age * 7919);
		int segments = 28;
		for (int ring = 0; ring < 3; ring++) {
			float radius = reach * easeOut(progress) * (1 - 0.25F * ring), width = 0.06F * (1 - progress * 0.5F);
			int color = color(ring == 0 ? 0xFFFFFF : 0xFFE640, 1 - progress * progress);
			Vector3f[] points = new Vector3f[segments];
			for (int i = 0; i < segments; i++) {
				float angle = Mth.TWO_PI * i / segments, distance = radius * (0.85F + 0.3F * random.nextFloat());
				points[i] = new Vector3f(Mth.cos(angle) * distance, (random.nextFloat() - 0.5F) * 0.7F, Mth.sin(angle) * distance);
			}
			for (int i = 0; i < segments; i++) {
				Vector3f from = points[i], to = points[(i + 1) % segments];
				MagicShapes.quad(pose, consumer, new Vector3f(from).add(0, width, 0), new Vector3f(from).sub(0, width, 0), color, new Vector3f(to).sub(0, width, 0), new Vector3f(to).add(0, width, 0), color);
			}
		}
	}

	// Crystals coming out of the ground, which sink back at the end
	private static void freeze(PoseStack poseStack, VertexConsumer consumer, float reach, float progress, float age) {
		float frost = reach * easeOut(age / 6F);
		MagicShapes.ring(poseStack.last(), consumer, 0, 0.05F, color(0xE8FAFF, 0.15F * (1 - progress)), frost, 0.05F, color(0x90D8FF, 0.6F * (1 - progress)), 0);

		float grown = easeOut(age / 5F) * Mth.clamp((SCMagicEffectPacket.MagicType.ICE.ticks - age) / 6F, 0, 1);
		int amount = Mth.clamp((int) (reach * 5), 10, 30);
		for (int i = 0; i < amount; i++) {
			// Two rows, the outer one longer
			boolean outer = i % 2 == 0;
			poseStack.pushPose();
			poseStack.mulPose(Axis.YP.rotationDegrees(360F * i / amount));
			poseStack.translate(0, 0, reach * (outer ? 0.85F : 0.5F));
			poseStack.mulPose(Axis.XN.rotationDegrees(outer ? 55 : 70));
			MagicShapes.crystal(poseStack.last(), consumer, (outer ? 1.8F : 1.2F) * grown, 0.2F * grown);
			poseStack.popPose();
		}
	}

	// Icicles shooting out of the impact in every direction like a hedgehog, one in three as long as the spell reaches
	private static void icicles(PoseStack poseStack, VertexConsumer consumer, Vec3 view, long seed, float reach, float age) {
		RandomSource random = RandomSource.create(seed);
		int amount = 48, breaking = SCMagicEffectPacket.MagicType.ICICLES.ticks - 9;
		float left = Mth.clamp(1 - (age - breaking) / 5F, 0, 1);
		float alpha = left * insideAlpha(view, reach * 0.6F);

		List<Vector3f> tips = new ArrayList<>();
		for (int i = 0; i < amount; i++) {
			float y = 1 - 2 * (i + 0.5F) / amount, flat = Mth.sqrt(1 - y * y), angle = i * 2.4F + random.nextFloat() * 0.5F;
			float length = i % 3 == 0 ? 0.8F + 0.2F * random.nextFloat() : 0.35F + 0.3F * random.nextFloat();
			float grown = easeOut((age - random.nextFloat() * 1.5F) / 3.5F);
			if (grown > 0) {
				tips.add(new Vector3f(Mth.cos(angle) * flat, y, Mth.sin(angle) * flat).mul(reach * length * grown));
			}
		}
		// The furthest go first, as they are translucent
		Vector3f away = view.toVector3f();
		tips.sort(Comparator.comparingDouble(tip -> -tip.dot(away)));
		for (Vector3f tip : tips) {
			MagicShapes.icicle(poseStack.last(), consumer, view, tip, 0.06F * tip.length() + 0.02F * reach, alpha);
		}

		// Half of the splinters fly off with the impact, and the rest when the icicles break
		for (int i = 0; i < 60; i++) {
			float flying = age - (i % 2 == 0 ? 0 : breaking), start = i % 2 == 0 ? 0.2F : 0.2F + 0.7F * random.nextFloat();
			float angle = random.nextFloat() * Mth.TWO_PI, y = random.nextFloat() * 1.4F - 0.4F, flat = Mth.sqrt(1 - y * y), size = 0.15F + 0.2F * random.nextFloat();
			if (flying < 0 || flying > 12) {
				continue;
			}
			float distance = reach * (start + (i % 2 == 0 ? 0.9F : 0.3F) * easeOut(flying / 12F));
			poseStack.pushPose();
			poseStack.translate(Mth.cos(angle) * flat * distance, y * distance - 0.015F * flying * flying, Mth.sin(angle) * flat * distance);
			poseStack.mulPose(Axis.YP.rotation(angle * 5 + flying * 0.3F));
			poseStack.mulPose(Axis.XP.rotation(angle * 3 + flying * 0.4F));
			MagicShapes.crystal(poseStack.last(), consumer, size * 2 * (1 - flying / 12), size * 0.5F * (1 - flying / 12));
			poseStack.popPose();
		}
	}

	private static void lift(PoseStack.Pose pose, VertexConsumer consumer, float reach, float age) {
		for (int delay = 0; delay <= 12; delay += 4) {
			float progress = Mth.clamp((age - delay) / 14F, 0, 1), y = progress * (1 + reach), alpha = Mth.sin(progress * Mth.PI);
			MagicShapes.ring(pose, consumer, reach, y, color(0xE8C8FF, 0.8F * alpha), reach, y - 0.6F, color(GRAVITY_COLOR, 0), 0);
			MagicShapes.ring(pose, consumer, reach * 0.8F, y, color(GRAVITY_COLOR, 0), reach, y, color(GRAVITY_COLOR, 0.35F * alpha), 0);
		}
	}

	private static void aura(PoseStack.Pose pose, VertexConsumer consumer, Camera camera, float reach, int rgb, float progress, float age) {
		float radius = reach * easeOut(progress * 1.5F), left = 1 - progress;
		MagicShapes.ring(pose, consumer, radius * 0.5F, 0.05F, color(rgb, 0), radius, 0.05F, color(rgb, 0.7F * left), 0);
		MagicShapes.ring(pose, consumer, radius, 0.05F, color(rgb, 0.7F * left), radius, 1.4F, color(rgb, 0), 0.3F);
		stars(pose, consumer, camera, 2, 10, age, rgb, rgb);
	}

	// They go up in a spiral, each a bit after the last
	private static void stars(PoseStack.Pose pose, VertexConsumer consumer, Camera camera, float height, int amount, float age, int rgb1, int rgb2) {
		Vector3f right = new Vector3f(camera.getLeftVector()).negate(), up = new Vector3f(camera.getUpVector());
		for (int i = 0; i < amount; i++) {
			float progress = (age - 10F * i / amount) / 18F;
			if (progress <= 0 || progress >= 1) {
				continue;
			}
			float angle = i * 2.4F + progress * 4;
			Vector3f point = new Vector3f(Mth.cos(angle) * 0.75F, progress * height * 1.1F, Mth.sin(angle) * 0.75F);
			MagicShapes.star(pose, consumer, point, right, up, 0.16F + 0.06F * (i % 3), i % 2 == 0 ? rgb1 : rgb2, Mth.sin(progress * Mth.PI));
		}
	}

	/** Clock over whoever is stopped or slowed, whose hand completes the lap when the effect ends */
	@SubscribeEvent
	public static void clocks(RenderLivingEvent.Post<? extends LivingEntity, ? extends EntityModel<?>> event) {
		LivingEntity entity = event.getEntity();
		MobEffectInstance slowness = entity.getEffect(MobEffects.MOVEMENT_SLOWDOWN);
		// The spell uses the vanilla effect, but unlike potions it hides its particles
		boolean slowSpell = slowness != null && !slowness.isVisible();
		float stopped = lap(entity, entity.getEffect(ModMobEffects.STOP), STOPPED, event.getPartialTick());
		float slowed = lap(entity, slowSpell ? slowness : null, SLOWED, event.getPartialTick());
		if (stopped >= 0) {
			clock(event, stopped, 0x203070, 0x101838, 0xFFF0B0, 0xD09830, 0xFFFFFF);
		} else if (slowed >= 0) {
			clock(event, slowed, 0x3A1060, 0x16042A, 0xA860F0, 0x4C1880, 0xE4CCFF);
		}
	}

	// From 0 to 1, or -1 without the effect
	private static float lap(LivingEntity entity, MobEffectInstance effect, Map<LivingEntity, Integer> durations, float partialTick) {
		if (effect == null || effect.getDuration() <= 0) {
			durations.remove(entity);
			return -1;
		}
		return Math.max(0, 1 - (effect.getDuration() - partialTick) / durations.merge(entity, effect.getDuration(), Math::max));
	}

	private static void clock(RenderLivingEvent.Post<? extends LivingEntity, ? extends EntityModel<?>> event, float progress, int centre, int edge, int light, int dark, int hand) {
		LivingEntity entity = event.getEntity();
		float size = 0.35F + 0.1F * entity.getBbWidth();

		PoseStack poseStack = event.getPoseStack();
		poseStack.pushPose();
		poseStack.translate(0, entity.getBbHeight() + 0.5F + size, 0);
		poseStack.mulPose(Minecraft.getInstance().getEntityRenderDispatcher().cameraOrientation());
		poseStack.scale(size, size, size);
		VertexConsumer consumer = event.getMultiBufferSource().getBuffer(MagicShapes.TRANSLUCENT);

		poseStack.pushPose();
		poseStack.mulPose(Axis.XP.rotationDegrees(90));
		MagicShapes.ring(poseStack.last(), consumer, 0, 0, color(centre, 0.45F), 0.9F, 0, color(edge, 0.6F), 0);
		MagicShapes.ring(poseStack.last(), consumer, 0.88F, 0, color(light, 0.95F), 1, 0, color(dark, 0.95F), 0);
		poseStack.popPose();

		for (int hour = 0; hour < 12; hour++) {
			hand(poseStack.last(), consumer, Mth.TWO_PI * hour / 12, hour % 3 == 0 ? 0.62F : 0.72F, 0.82F, 0.03F, light);
		}
		hand(poseStack.last(), consumer, Mth.TWO_PI * progress, -0.15F, 0.7F, 0.05F, hand);
		poseStack.popPose();
	}

	private static void hand(PoseStack.Pose pose, VertexConsumer consumer, float angle, float from, float to, float width, int rgb) {
		float sin = Mth.sin(angle), cos = Mth.cos(angle), x = cos * width, y = -sin * width;
		MagicShapes.quad(pose, consumer, new Vector3f(sin * from - x, cos * from - y, 0), new Vector3f(sin * from + x, cos * from + y, 0), color(rgb, 0.95F),
				new Vector3f(sin * to + x, cos * to + y, 0), new Vector3f(sin * to - x, cos * to - y, 0), color(rgb, 0.95F));
	}

	// Fainter with the camera inside, or it would cover the whole screen
	private static float insideAlpha(Vec3 view, float radius) {
		return view.length() < radius ? 0.5F : 1;
	}
}
