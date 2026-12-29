package online.kingdomkeys.kingdomkeys.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.Axis;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.Vec3i;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.client.sound.ModSounds;
import online.kingdomkeys.kingdomkeys.data.PlayerData;
import online.kingdomkeys.kingdomkeys.entity.GummiEnemyEntity;
import online.kingdomkeys.kingdomkeys.entity.GummiShipEntity;
import online.kingdomkeys.kingdomkeys.handler.ClientEvents;
import online.kingdomkeys.kingdomkeys.network.PacketHandler;
import online.kingdomkeys.kingdomkeys.network.cts.CSGummiCrashPacket;
import online.kingdomkeys.kingdomkeys.sound.GummiEngineSoundInstance;
import online.kingdomkeys.kingdomkeys.world.dimension.ModDimensions;
import online.kingdomkeys.kingdomkeys.world.worldmap.GummiRoutes;
import online.kingdomkeys.kingdomkeys.world.worldmap.GummiWorld;
import online.kingdomkeys.kingdomkeys.world.worldmap.GummiWorldLoader;
import org.joml.Matrix4f;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@EventBusSubscriber(value = Dist.CLIENT)
public class GummiShipClientEffects {

	private static final ResourceLocation SIGHT = KingdomKeys.rl("textures/gui/gummi_sight.png");
	private static final ResourceLocation SIGHT_LOCKED = KingdomKeys.rl("textures/gui/gummi_sight_locked.png");

	private static final double CRASH_SPEED = 0.4, RING_PUSH = 3, RING_TOP_SPEED = 4;

	private static final Map<Integer, GummiEngineSoundInstance> ENGINES = new HashMap<>();
	private static List<GummiRoutes.Ring> rings = List.of();
	private static int ringBoost, crashCooldown, lastBoostCooldown;
	private static float kick, oldKick;
	private static Vec3 lastMotion = Vec3.ZERO;

	@SubscribeEvent
	public static void tick(ClientTickEvent.Post event) {
		Minecraft mc = Minecraft.getInstance();
		if (mc.level == null || mc.player == null) {
			ENGINES.clear();
			rings = List.of();
			kick = oldKick = 0;
			return;
		}
		if (mc.isPaused()) {
			return;
		}

		ENGINES.values().removeIf(GummiEngineSoundInstance::isStopped);
		for (Entity entity : mc.level.entitiesForRendering()) {
			if (entity instanceof GummiShipEntity ship && ship.isRunning() && !ENGINES.containsKey(ship.getId())) {
				GummiEngineSoundInstance sound = new GummiEngineSoundInstance(ship);
				ENGINES.put(ship.getId(), sound);
				mc.getSoundManager().play(sound);
			}
		}

		LocalPlayer player = mc.player;
		boolean inSpace = mc.level.dimension().equals(ModDimensions.OCEAN_BETWEEN);
		if (inSpace && player.tickCount % 20 == 0) {
			refreshRings(player);
		} else if (!inSpace) {
			rings = List.of();
		}

		if (ringBoost > 0)
			ringBoost--;
		if (crashCooldown > 0)
			crashCooldown--;

		GummiShipEntity ship = player.getVehicle() instanceof GummiShipEntity s ? s : null;
		// The cooldown only ever jumps up when the boost key has just been used
		if (ship != null && ClientEvents.gummiBoostCD > lastBoostCooldown) {
			playBoost();
		}
		lastBoostCooldown = ClientEvents.gummiBoostCD;
		oldKick = kick;
		boolean boosting = ship != null && isBoosting();
		kick = Mth.lerp(boosting ? 0.35F : 0.15F, kick, boosting ? 1F : 0F);

		if (ship == null || ship.getControllingPassenger() != player) {
			lastMotion = Vec3.ZERO;
			return;
		}

		Vec3 previous = new Vec3(ship.xo, ship.yo, ship.zo);
		Vec3 motion = ship.position().subtract(previous);
		if (inSpace) {
			if (crashCooldown == 0 && (ship.horizontalCollision || ship.verticalCollision) && lastMotion.length() > CRASH_SPEED) {
				float speed = (float) lastMotion.length();
				ship.bounce(lastMotion);
				PacketHandler.sendToServer(new CSGummiCrashPacket(ship.getId(), speed));
				crashCooldown = 15;
			}
			crossRings(ship, previous, motion);
		}
		lastMotion = motion;
	}

	/** Whether the player's own ship is being propelled, by the boost key or by a ring */
	public static boolean isBoosting() {
		return ClientEvents.gummiBoostTicks > 0 || ringBoost > 0;
	}

	// Entity.playSound does nothing on the client, so it goes through the sound manager
	private static void playBoost() {
		Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(ModSounds.gummiBoost.get(), 1F, 0.9F));
	}

	private static void refreshRings(LocalPlayer player) {
		PlayerData data = PlayerData.get(player);
		if (data == null) {
			return;
		}
		Collection<GummiWorld> worlds = GummiWorldLoader.all().values();
		rings = GummiRoutes.rings(worlds, worlds.stream().filter(data::knowsWorld).collect(Collectors.toSet()));
	}

	private static void crossRings(GummiShipEntity ship, Vec3 previous, Vec3 motion) {
		if (motion.lengthSqr() < 0.01) {
			return;
		}
		for (GummiRoutes.Ring ring : rings) {
			double before = previous.subtract(ring.pos()).dot(ring.direction());
			double after = ship.position().subtract(ring.pos()).dot(ring.direction());
			if (before * after > 0 || before == after) {
				continue;
			}
			Vec3 crossing = previous.add(motion.scale(before / (before - after)));
			if (crossing.distanceTo(ring.pos()) <= GummiRoutes.RADIUS) {
				// Pushes whichever way the ship is going along the route
				Vec3 way = ring.direction().scale(after > before ? 1 : -1);
				// Capped, so a row of rings doesn't keep piling speed up
				Vec3 push = way.scale(Mth.clamp(RING_TOP_SPEED - motion.dot(way), 0, RING_PUSH));
				ship.push(push.x, 0, push.z);
				ship.boostVertically(push.y);
				playBoost();
				ringBoost = 20;
				return;
			}
		}
	}

	@SubscribeEvent
	public static void renderRings(RenderLevelStageEvent event) {
		if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_ENTITIES || rings.isEmpty()) {
			return;
		}
		Minecraft mc = Minecraft.getInstance();
		Vec3 camera = event.getCamera().getPosition();
		MultiBufferSource.BufferSource buffers = mc.renderBuffers().bufferSource();
		VertexConsumer consumer = buffers.getBuffer(RenderType.lightning());
		Matrix4f m = event.getPoseStack().last().pose();
		float time = mc.level.getGameTime() + event.getPartialTick().getGameTimeDeltaPartialTick(false);

		for (GummiRoutes.Ring ring : rings) {
			Vec3 centre = ring.pos().subtract(camera);
			if (centre.lengthSqr() > 200 * 200) {
				continue;
			}
			Vec3 side = ring.direction().cross(Math.abs(ring.direction().y) < 0.99 ? new Vec3(0, 1, 0) : new Vec3(1, 0, 0)).normalize();
			Vec3 up = ring.direction().cross(side).normalize();
			int segments = 32;
			for (int i = 0; i < segments; i++) {
				float a = Mth.TWO_PI * i / segments, b = Mth.TWO_PI * (i + 1) / segments;
				int alpha = (int) (110 + 90 * Mth.sin(a * 3 + time * 0.2F));
				Vec3 da = side.scale(Mth.cos(a)).add(up.scale(Mth.sin(a)));
				Vec3 db = side.scale(Mth.cos(b)).add(up.scale(Mth.sin(b)));
				Vec3[] q = {centre.add(da.scale(GummiRoutes.RADIUS)), centre.add(db.scale(GummiRoutes.RADIUS)), centre.add(db.scale(GummiRoutes.RADIUS + 0.6)), centre.add(da.scale(GummiRoutes.RADIUS + 0.6))};
				// Both windings, so the ring shows from either side
				for (int v : new int[]{0, 1, 2, 3, 3, 2, 1, 0}) {
					consumer.addVertex(m, (float) q[v].x, (float) q[v].y, (float) q[v].z).setColor(90, 210, 255, alpha);
				}
			}
		}
		buffers.endBatch(RenderType.lightning());
	}

	/** How far up the camera has to go for the line to the sight to pass over the whole ship */
	public static float cameraRise(Camera camera, GummiShipEntity ship, Vec3 eye, float partialTick) {
		Vec3 forward = new Vec3(camera.getLookVector()), up = new Vec3(camera.getUpVector());
		double distance = eye.subtract(camera.getPosition()).dot(forward);
		Vec3i size = ship.getRealSize();
		double rise = 0;
		for (int i = 0; i < 8; i++) {
			Vec3 corner = new Vec3(((i & 1) - 0.5) * size.getX(), (i >> 1 & 1) * size.getY(), ((i >> 2) - 0.5) * size.getZ())
					.xRot(-ship.getViewXRot(partialTick) * Mth.DEG_TO_RAD).yRot(-ship.getViewYRot(partialTick) * Mth.DEG_TO_RAD)
					.add(ship.getPosition(partialTick)).subtract(eye);
			double ahead = corner.dot(forward);
			double gap = (distance + ahead) * 0.05;
			rise = Math.max(rise, (corner.dot(up) + gap) * (GummiShipEntity.AIM_DISTANCE + distance) / (GummiShipEntity.AIM_DISTANCE - ahead));
		}
		// Any higher and the ship would leave the screen
		rise = Math.min(rise, distance * 0.6);

		Vec3 from = camera.getPosition();
		HitResult hit = ship.level().clip(new ClipContext(from, from.add(up.scale(rise + 0.3)), ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, ship));
		return (float) (hit.getType() == HitResult.Type.MISS ? rise : Math.max(0, hit.getLocation().distanceTo(from) - 0.3));
	}

	/** Third person only: first person already has the game's crosshair */
	@SubscribeEvent
	public static void renderSight(RenderLevelStageEvent event) {
		Minecraft mc = Minecraft.getInstance();
		if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_PARTICLES || mc.options.hideGui || mc.options.getCameraType().isFirstPerson()
				|| mc.player == null || !(mc.player.getVehicle() instanceof GummiShipEntity ship) || ship.getControllingPassenger() != mc.player) {
			return;
		}
		float partialTick = event.getPartialTick().getGameTimeDeltaPartialTick(false);
		GummiEnemyEntity target = ship.aimTarget(mc.player, partialTick);
		// Drawn on the point the shots go to, so it is right wherever the camera is
		Vec3 centre = ship.aimPoint(mc.player, target, ship.getSightSpeed(), partialTick).subtract(event.getCamera().getPosition());
		float size = (float) centre.length() * 0.15F;
		Vec3 right = new Vec3(event.getCamera().getLeftVector()).scale(-size);
		Vec3 up = new Vec3(event.getCamera().getUpVector()).scale(size);
		Matrix4f m = event.getPoseStack().last().pose();
		RenderSystem.disableDepthTest();
		RenderSystem.disableCull();
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		RenderSystem.setShader(GameRenderer::getPositionTexShader);
		RenderSystem.setShaderTexture(0, target == null ? SIGHT : SIGHT_LOCKED);
		BufferBuilder buffer = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
		for (int[] uv : new int[][]{{0, 0}, {0, 1}, {1, 1}, {1, 0}}) {
			Vec3 v = centre.add(right.scale(uv[0] * 2 - 1)).add(up.scale(1 - uv[1] * 2));
			buffer.addVertex(m, (float) v.x, (float) v.y, (float) v.z).setUv(uv[0], uv[1]);
		}
		BufferUploader.drawWithShader(buffer.buildOrThrow());

		RenderSystem.disableBlend();
		RenderSystem.enableCull();
		RenderSystem.enableDepthTest();
	}

	@SubscribeEvent
	public static void fov(ViewportEvent.ComputeFov event) {
		float amount = Mth.lerp((float) event.getPartialTick(), oldKick, kick);
		// The hand has a fixed FOV of its own
		if (amount > 0.001F && event.usedConfiguredFov()) {
			event.setFOV(event.getFOV() + 14F * amount * Minecraft.getInstance().options.fovEffectScale().get());
		}
	}

	@SubscribeEvent
	public static void speedLines(RenderGuiEvent.Pre event) {
		if (kick < 0.05F || Minecraft.getInstance().options.hideGui) {
			return;
		}
		GuiGraphics gui = event.getGuiGraphics();
		int width = gui.guiWidth(), height = gui.guiHeight();
		float reach = Mth.sqrt(width * width + height * height) / 2F;
		RandomSource random = RandomSource.create(Minecraft.getInstance().level.getGameTime());
		for (int i = 0; i < 40; i++) {
			int length = (int) (reach * (0.12F + random.nextFloat() * 0.22F));
			int start = (int) (reach * (0.55F + random.nextFloat() * 0.25F));
			PoseStack pose = gui.pose();
			pose.pushPose();
			pose.translate(width / 2F, height / 2F, 0);
			pose.mulPose(Axis.ZP.rotation(random.nextFloat() * Mth.TWO_PI));
			gui.fill(start, 0, start + length, 1, ((int) (kick * 110) << 24) | 0xCFE8FF);
			pose.popPose();
		}
	}
}
