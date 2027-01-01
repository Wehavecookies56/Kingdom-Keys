package online.kingdomkeys.kingdomkeys.client;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.Axis;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.BlockPos;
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

	private static final double CRASH_SPEED = 0.4, TUBE_SPEED = 4, TUBE_ACCELERATION = 0.5, TUBE_PULL = 0.025;
	private static final int TUBE_VIEW = 320, TUBE_STEP = 5, TUBE_SIDES = 24, TUBE_MOUTH = 15;
	private static final ResourceLocation TUBE = KingdomKeys.rl("textures/environment/gummi_tube.png");

	private static final Map<Integer, GummiEngineSoundInstance> ENGINES = new HashMap<>();
	private static List<GummiRoutes.Tube> tubes = List.of();
	private static int tubeBoost, tubeWay = 1, crashCooldown, lastBoostCooldown;
	private static float kick, oldKick, tubeFlow;
	private static Vec3 lastMotion = Vec3.ZERO;

	@SubscribeEvent
	public static void tick(ClientTickEvent.Post event) {
		Minecraft mc = Minecraft.getInstance();
		if (mc.level == null || mc.player == null) {
			ENGINES.clear();
			tubes = List.of();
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
			refreshTubes(player);
		} else if (!inSpace) {
			tubes = List.of();
		}

		tubeFlow -= tubeWay * 0.01F;
		if (tubeBoost > 0)
			tubeBoost--;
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

		Vec3 motion = ship.position().subtract(ship.xo, ship.yo, ship.zo);
		if (inSpace) {
			if (crashCooldown == 0 && (ship.horizontalCollision || ship.verticalCollision) && lastMotion.length() > CRASH_SPEED) {
				float speed = (float) lastMotion.length();
				ship.bounce(lastMotion);
				PacketHandler.sendToServer(new CSGummiCrashPacket(ship.getId(), speed));
				crashCooldown = 15;
			}
			followTube(player, ship, motion);
		}
		lastMotion = motion;
	}

	/** Whether the player's own ship is being propelled, by the boost key or by a tube */
	public static boolean isBoosting() {
		return ClientEvents.gummiBoostTicks > 0 || tubeBoost > 0;
	}

	// Entity.playSound does nothing on the client, so it goes through the sound manager
	private static void playBoost() {
		Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(ModSounds.gummiBoost.get(), 1F, 0.9F));
	}

	private static void refreshTubes(LocalPlayer player) {
		PlayerData data = PlayerData.get(player);
		if (data == null) {
			return;
		}
		Collection<GummiWorld> worlds = GummiWorldLoader.all().values();
		tubes = GummiRoutes.tubes(worlds, worlds.stream().filter(data::knowsWorld).collect(Collectors.toSet()));
	}

	private static void followTube(LocalPlayer player, GummiShipEntity ship, Vec3 motion) {
		// Going backwards is the way to stop, and a crash lets go of the ship for a moment
		if (ship.inputBackward || crashCooldown > 0) {
			return;
		}
		Vec3 pos = ship.getBoundingBox().getCenter();
		for (GummiRoutes.Tube tube : tubes) {
			if (tube.contains(pos, 0)) {
				double along = tube.nearest(pos);
				Vec3 way = tube.way(along);
				// Whichever way the ship is looking along the tube
				tubeWay = ship.getLookAngle().dot(way) < 0 ? -1 : 1;
				double speed = Math.max(0, motion.dot(way) * tubeWay);
				// Getting ahead of the chunks would throw the player off the ship
				boolean loaded = ship.level().isLoaded(BlockPos.containing(pos.add(way.scale(tubeWay * 24))));
				speed = loaded ? Math.min(TUBE_SPEED, speed + TUBE_ACCELERATION) : speed * 0.7;
				// Moving sideways is the way out
				boolean leaving = ship.inputLeft || ship.inputRight || ship.inputUp || ship.inputDown;
				ship.carry(way.scale(tubeWay), speed, leaving ? Vec3.ZERO : tube.centre(along).subtract(pos).scale(TUBE_PULL));
				// The view turns with the bends, and the ship follows it
				Vec3 next = tube.way(along + speed * tubeWay);
				player.setYRot(player.getYRot() + (float) Math.asin(way.z * next.x - way.x * next.z) * -Mth.RAD_TO_DEG);
				if (tubeBoost == 0) {
					playBoost();
				}
				tubeBoost = 10;
				return;
			}
		}
	}

	@SubscribeEvent
	public static void renderTubes(RenderLevelStageEvent event) {
		if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_PARTICLES || tubes.isEmpty()) {
			return;
		}
		Vec3 camera = event.getCamera().getPosition();
		Matrix4f m = event.getPoseStack().last().pose();
		float flow = tubeFlow - tubeWay * 0.01F * event.getPartialTick().getGameTimeDeltaPartialTick(false);
		BufferBuilder buffer = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);

		for (GummiRoutes.Tube tube : tubes) {
			double nearest = tube.nearest(camera);
			// Not as bright from inside, to see where it goes
			float glow = tube.contains(camera, 0) ? 0.5F : 1F;
			int last = Mth.ceil(Math.min(tube.length() + TUBE_MOUTH, nearest + TUBE_VIEW) / TUBE_STEP);
			Vec3[] before = null;
			float[] lightBefore = null;
			for (int step = Mth.floor(Math.max(-TUBE_MOUTH, nearest - TUBE_VIEW) / TUBE_STEP); step <= last; step++) {
				double along = step * TUBE_STEP;
				Vec3 centre = tube.centre(along).subtract(camera), way = tube.way(along);
				Vec3 side = way.cross(Math.abs(way.y) < 0.99 ? new Vec3(0, 1, 0) : new Vec3(1, 0, 0)).normalize(), up = side.cross(way);
				// Both ends open up like a trumpet, fading out
				double mouth = Mth.clamp((TUBE_MOUTH - Math.min(along, tube.length() - along)) / (TUBE_MOUTH * 2.0), 0, 1);
				double radius = GummiRoutes.RADIUS * (1 + 1.5 * mouth * mouth);
				double strength = glow * (1 - mouth * mouth * mouth) * Math.max(0, 1 - centre.length() / TUBE_VIEW);
				Vec3[] points = new Vec3[TUBE_SIDES + 1];
				float[] light = new float[TUBE_SIDES + 1];
				for (int i = 0; i <= TUBE_SIDES; i++) {
					float angle = Mth.TWO_PI * i / TUBE_SIDES;
					Vec3 out = side.scale(Mth.cos(angle)).add(up.scale(Mth.sin(angle)));
					points[i] = centre.add(out.scale(radius));
					// Brighter at its edges, where there is more of it to look through
					light[i] = (float) (strength * (1 - 0.6 * Math.abs(out.dot(points[i].normalize()))));
				}
				if (before != null) {
					// Two layers at different speeds, the second one mirrored
					for (int layer = 0; layer < 2; layer++) {
						for (int i = 0; i < TUBE_SIDES; i++) {
							for (int[] corner : new int[][]{{0, 0}, {0, 1}, {1, 1}, {1, 0}}) {
								int around = i + corner[1];
								Vec3 v = corner[0] == 0 ? before[around] : points[around];
								float u = (float) around / TUBE_SIDES, length = (step - 1 + corner[0]) * TUBE_STEP / 80F;
								buffer.addVertex(m, (float) v.x, (float) v.y, (float) v.z).setUv(layer == 0 ? u : 0.4F - u, layer == 0 ? length + flow : length * 0.7F + flow * 1.8F)
										.setColor(1F, 1F, 1F, corner[0] == 0 ? lightBefore[around] : light[around]);
							}
						}
					}
				}
				before = points;
				lightBefore = light;
			}
		}
		MeshData mesh = buffer.build();
		if (mesh == null) {
			return;
		}
		RenderSystem.disableCull();
		RenderSystem.depthMask(false);
		RenderSystem.enableBlend();
		RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
		RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
		RenderSystem.setShaderTexture(0, TUBE);
		BufferUploader.drawWithShader(mesh);
		RenderSystem.defaultBlendFunc();
		RenderSystem.disableBlend();
		RenderSystem.depthMask(true);
		RenderSystem.enableCull();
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
