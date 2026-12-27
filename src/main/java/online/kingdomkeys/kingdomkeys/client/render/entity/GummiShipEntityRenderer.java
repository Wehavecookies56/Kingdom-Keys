package online.kingdomkeys.kingdomkeys.client.render.entity;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.model.data.ModelData;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiBlockBase;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiEngineBlock;
import online.kingdomkeys.kingdomkeys.client.GummiShipClientEffects;
import online.kingdomkeys.kingdomkeys.config.ModConfigs;
import online.kingdomkeys.kingdomkeys.entity.GummiShipEntity;
import online.kingdomkeys.kingdomkeys.lib.GummiStructure;
import online.kingdomkeys.kingdomkeys.util.Utils;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.*;

public class GummiShipEntityRenderer extends EntityRenderer<GummiShipEntity> {
	public GummiShipEntityRenderer(EntityRendererProvider.Context context) {
		super(context);
	}

	private static final Map<Integer, CachedShipMesh> MESH_CACHE = new HashMap<>();

	/** Where the flame starts, inside the nozzle, and which way it comes out */
	private record Exhaust(Vec3 pos, Direction out, GummiEngineBlock.Flame flame) {}

	private static final class CachedShipMesh {
		final Map<RenderType, VertexBuffer> buffers;
		final List<Exhaust> engineLocalPositions;
		/** One for each way an engine can point, by its ordinal */
		final float[] flameLengths = new float[6];
		float flameTime;
		final GummiStructure builtFrom;
		final boolean xEven;
		final boolean zEven;

		CachedShipMesh(Map<RenderType, VertexBuffer> buffers, List<Exhaust> engineLocalPositions, GummiStructure builtFrom, boolean xEven, boolean zEven) {
			this.buffers = buffers;
			this.engineLocalPositions = engineLocalPositions;
			this.builtFrom = builtFrom;
			this.xEven = xEven;
			this.zEven = zEven;
		}

		void close() {
			for (VertexBuffer vb : buffers.values()) vb.close();
		}
	}

	/** Routes BlockRenderDispatcher's output into our own per-RenderType BufferBuilders instead of the
	 * live screen buffer, so the exact same block-model rendering call can be reused to bake a cached
	 * mesh instead of drawing straight to the frame. */
	private static final class CapturingBufferSource implements MultiBufferSource {
		private final Map<RenderType, BufferBuilder> builders = new LinkedHashMap<>();
		private final List<ByteBufferBuilder> backing = new ArrayList<>();

		@Override
		public VertexConsumer getBuffer(RenderType renderType) {
			return builders.computeIfAbsent(renderType, rt -> {
				ByteBufferBuilder buf = new ByteBufferBuilder(rt.bufferSize());
				backing.add(buf);
				return new BufferBuilder(buf, rt.mode(), rt.format());
			});
		}

		Map<RenderType, VertexBuffer> upload() {
			Map<RenderType, VertexBuffer> result = new LinkedHashMap<>();
			for (Map.Entry<RenderType, BufferBuilder> entry : builders.entrySet()) {
				MeshData mesh = entry.getValue().build();
				if (mesh == null) continue;
				VertexBuffer vb = new VertexBuffer(VertexBuffer.Usage.STATIC);
				vb.bind();
				vb.upload(mesh);
				VertexBuffer.unbind();
				result.put(entry.getKey(), vb);
			}
			for (ByteBufferBuilder buf : backing) buf.close();
			return result;
		}
	}

	@Override
	public void render(GummiShipEntity entityIn, float entityYaw, float partialTicks, PoseStack matrixStackIn, MultiBufferSource bufferIn, int packedLightIn) {
		CompoundTag data = entityIn.getDataManager();
		if (data == null || data.isEmpty()) return;

		CachedShipMesh cached = MESH_CACHE.get(entityIn.getId());
		if (cached == null || cached.builtFrom != entityIn.structure) {
			if (cached != null)
				cached.close();
			cached = buildCache(entityIn, packedLightIn);
			MESH_CACHE.put(entityIn.getId(), cached);
		}

		matrixStackIn.pushPose();
		{
			int w = entityIn.structure.getWidth();
			int d = entityIn.structure.getDepth();
			float xRot = Mth.lerp(partialTicks, entityIn.xRotO, entityIn.getXRot());
			matrixStackIn.mulPose(Axis.YP.rotationDegrees(180.0F - entityYaw));
			matrixStackIn.mulPose(Axis.XP.rotationDegrees(-xRot));
			float roll = entityIn.getRoll(partialTicks);
			if (roll != 0F) {
				Vec3 pivot = entityIn.getRollPivot();
				matrixStackIn.translate(pivot.x, pivot.y, 0);
				matrixStackIn.mulPose(Axis.ZP.rotationDegrees(-roll));
				matrixStackIn.translate(-pivot.x, -pivot.y, 0);
			}
			matrixStackIn.translate(-w / 2.0, 0, -d / 2.0);

			Matrix4f pose = new Matrix4f(RenderSystem.getModelViewMatrix()).mul(matrixStackIn.last().pose());
			Matrix4f projectionMatrix = RenderSystem.getProjectionMatrix();
			for (Map.Entry<RenderType, VertexBuffer> entry : cached.buffers.entrySet()) {
				RenderType renderType = entry.getKey();
				renderType.setupRenderState();
				VertexBuffer vb = entry.getValue();
				vb.bind();
				vb.drawWithShader(pose, projectionMatrix, RenderSystem.getShader());
				VertexBuffer.unbind();
				renderType.clearRenderState();
			}

			drawFlames(entityIn, cached, partialTicks, matrixStackIn);
		}
		matrixStackIn.popPose();
	}

	// How long the flame is with the engine idle, at full power and boosting
	private static final float IDLE_LENGTH = 0.5F, FULL_LENGTH = 2.5F, BOOST_LENGTH = 7F;
	private static final int FLAME_SIDES = 12;

	private void drawFlames(GummiShipEntity ship, CachedShipMesh cached, float partialTicks, PoseStack poseStack) {
		float time = ship.tickCount + partialTicks;
		boolean running = ship.isRunning();
		boolean ownBoost = Minecraft.getInstance().player.getVehicle() == ship && GummiShipClientEffects.isBoosting();
		boolean boosting = ownBoost || ship.isBoosting();
		boolean directional = ModConfigs.SERVER.gummiDirectionalEngines.get();
		Vec3 thrust = ship.getThrust();
		// Eased by the time passed, so it grows the same at any frame rate
		float ease = Mth.clamp((time - cached.flameTime) * 0.3F, 0F, 1F);
		cached.flameTime = time;
		for (Direction out : Direction.values()) {
			// An engine pushes the ship away from its flame
			float power = directional ? (float) -thrust.dot(step(out)) : ship.getEnginePower();
			float wanted = 0F;
			if (running && boosting && (!directional || out == Direction.SOUTH)) {
				wanted = BOOST_LENGTH;
			} else if (running) {
				wanted = Mth.lerp(Mth.clamp(power, 0F, 1F), IDLE_LENGTH, FULL_LENGTH);
			}
			cached.flameLengths[out.ordinal()] = Mth.lerp(ease, cached.flameLengths[out.ordinal()], wanted);
		}
		if (cached.engineLocalPositions.stream().noneMatch(exhaust -> cached.flameLengths[exhaust.out().ordinal()] >= 0.05F)) {
			return;
		}

		// Drawn here and not through a RenderType, as those write depth: each layer would then cut off the ones behind it
		BufferBuilder consumer = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
		for (int e = 0; e < cached.engineLocalPositions.size(); e++) {
			Exhaust exhaust = cached.engineLocalPositions.get(e);
			float flameLength = cached.flameLengths[exhaust.out().ordinal()];
			if (flameLength < 0.05F) {
				continue;
			}
			GummiEngineBlock.FlameColours colours = exhaust.flame().colours();
			float radius = exhaust.flame().radius();
			float length = flameLength * (0.6F + radius) * (1F + 0.08F * Mth.sin(time * 2.3F + e * 1.7F));

			poseStack.pushPose();
			{
				poseStack.translate(exhaust.pos().x, exhaust.pos().y, exhaust.pos().z);
				// Flames are drawn along Z
				poseStack.mulPose(new Quaternionf().rotationTo(Direction.SOUTH.step(), exhaust.out().step()));
				Matrix4f m = poseStack.last().pose();
				// Inside out, or the outer layers would hide the inner ones
				cone(consumer, m, radius * 0.35F, length * 0.55F, colours.core, 220);
				cone(consumer, m, radius * 0.65F, length * 0.8F, colours.body, 120);
				cone(consumer, m, radius, length, colours.halo, 70);

				// Round glow over the nozzle, turned to the camera, which sits at the origin before the model's transforms
				Vector3f towards = new Matrix4f(m).invert().transformPosition(new Vector3f()).sub(0F, 0F, radius * 0.5F).normalize();
				Vector3f side = new Vector3f(towards).cross(0F, 1F, 0F).normalize();
				Vector3f up = new Vector3f(side).cross(towards).normalize();
				glow(consumer, m, side, up, radius * 0.8F, radius * 0.5F, colours.core, 170);
				glow(consumer, m, side, up, radius * 1.4F, radius * 0.8F, colours.body, 90);
			}
			poseStack.popPose();
		}

		RenderSystem.enableBlend();
		// Additive
		RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
		RenderSystem.depthMask(false);
		RenderSystem.enableDepthTest();
		RenderSystem.setShader(GameRenderer::getPositionColorShader);
		BufferUploader.drawWithShader(consumer.buildOrThrow());
		RenderSystem.depthMask(true);
		RenderSystem.defaultBlendFunc();
		RenderSystem.disableBlend();
	}

	/** A flame along Z: swells just past the nozzle and fades to a point */
	private static void cone(VertexConsumer consumer, Matrix4f m, float radius, float length, int colour, int alpha) {
		ring(consumer, m, 0F, radius * 0.75F, alpha, length * 0.22F, radius, alpha * 0.75F, colour);
		ring(consumer, m, length * 0.22F, radius, alpha * 0.75F, length, 0F, 0F, colour);
	}

	private static void ring(VertexConsumer consumer, Matrix4f m, float fromZ, float fromRadius, float fromAlpha, float toZ, float toRadius, float toAlpha, int colour) {
		int from = FastColor.ARGB32.color((int) fromAlpha, colour), to = FastColor.ARGB32.color((int) toAlpha, colour);
		for (int i = 0; i < FLAME_SIDES; i++) {
			float a = Mth.TWO_PI * i / FLAME_SIDES, b = Mth.TWO_PI * (i + 1) / FLAME_SIDES;
			consumer.addVertex(m, Mth.cos(a) * fromRadius, Mth.sin(a) * fromRadius, fromZ).setColor(from);
			consumer.addVertex(m, Mth.cos(b) * fromRadius, Mth.sin(b) * fromRadius, fromZ).setColor(from);
			consumer.addVertex(m, Mth.cos(b) * toRadius, Mth.sin(b) * toRadius, toZ).setColor(to);
			consumer.addVertex(m, Mth.cos(a) * toRadius, Mth.sin(a) * toRadius, toZ).setColor(to);
		}
	}

	private static void glow(VertexConsumer consumer, Matrix4f m, Vector3f side, Vector3f up, float radius, float back, int colour, int alpha) {
		int middle = FastColor.ARGB32.color(alpha, colour), rim = FastColor.ARGB32.color(0, colour);
		Vector3f centre = new Vector3f(0F, 0F, back);
		for (int i = 0; i < FLAME_SIDES; i++) {
			Vector3f a = rimPoint(centre, side, up, radius, i), b = rimPoint(centre, side, up, radius, i + 1);
			// A wedge of the disc as a quad, its two middle corners together. Both windings, one of them is culled
			for (Vector3f v : new Vector3f[]{centre, centre, a, b, b, a, centre, centre}) {
				consumer.addVertex(m, v.x, v.y, v.z).setColor(v == centre ? middle : rim);
			}
		}
	}

	private static Vector3f rimPoint(Vector3f centre, Vector3f side, Vector3f up, float radius, int i) {
		float angle = Mth.TWO_PI * i / FLAME_SIDES;
		return new Vector3f(centre).fma(Mth.cos(angle) * radius, side).fma(Mth.sin(angle) * radius, up);
	}

	// Multiblock engines burn from one nozzle, not from every block they are made of. Null for the parts that do not
	@Nullable
	private static Exhaust getExhaust(GummiEngineBlock engine, BlockState state, Vec3 center) {
		GummiEngineBlock.Flame flame = engine.getFlame();
		Direction out = engine.getFlameDirection(state);
		switch (engine.getPlacementType()) {
			case MULTIBLOCK2x2x2 -> {
				if (state.getValue(GummiBlockBase.X) != 0 || state.getValue(GummiBlockBase.Y) != 0 || state.getValue(GummiBlockBase.Z) != 0) {
					return null;
				}
				Vec3 corner = step(Direction.UP).add(step(out.getCounterClockWise())).scale(0.5D);
				return new Exhaust(center.add(step(out).scale(flame.depth())).add(corner), out, flame);
			}
			case MULTIBLOCK1x1x3 -> {
				// Only the block at the nozzle end, the one furthest along facing
				if (state.getValue(GummiBlockBase.LENGTH) != 2) {
					return null;
				}
				return new Exhaust(center.add(step(out).scale(flame.depth())), out, flame);
			}
			default -> {
				return new Exhaust(center.add(step(out).scale(flame.depth())), out, flame);
			}
		}
	}

	private static Vec3 step(Direction direction) {
		return new Vec3(direction.getStepX(), direction.getStepY(), direction.getStepZ());
	}

	/** Walks the block grid exactly once (instead of every frame) to bake the ship's geometry into
	 * per-RenderType VertexBuffers, plus the local-space positions of every engine block (for the
	 * flames) so those don't need a full grid walk each frame either. */
	private CachedShipMesh buildCache(GummiShipEntity entityIn, int packedLight) {
		//KingdomKeys.LOGGER.info("Gummi ship mesh cache (re)built for entity {}", entityIn.getId());
		int w = entityIn.structure.getWidth();
		int h = entityIn.structure.getHeight();
		int d = entityIn.structure.getDepth();

		boolean[] even = Utils.isStructureEven(entityIn.structure);
		boolean xEven = even[0];
		boolean zEven = even[1];

		BlockRenderDispatcher blockRenderer = Minecraft.getInstance().getBlockRenderer();
		CapturingBufferSource capture = new CapturingBufferSource();
		List<Exhaust> engineLocalPositions = new ArrayList<>();

		PoseStack bakePose = new PoseStack();
		for (int x = 0; x < w; x++) {
			for (int y = 0; y < h; y++) {
				for (int z = 0; z < d; z++) {
					BlockState state = entityIn.structure.getBlocks()[x][y][z];
					if (state == null || state.isAir())
						continue;

					bakePose.pushPose();
					{
						float bx = xEven ? x + 0.5F : x;
						float by = y;
						float bz = zEven ? z - 0.5F : z;
						bakePose.translate(bx, by, bz);

						if (state.getBlock() instanceof GummiEngineBlock engine) {
							Exhaust exhaust = getExhaust(engine, state, new Vec3(bx + 0.5D, by + 0.5D, bz + 0.5D));
							if (exhaust != null) {
								engineLocalPositions.add(exhaust);
							}
						}

						RenderType renderType = ItemBlockRenderTypes.getRenderType(state, false);
						blockRenderer.renderSingleBlock(state, bakePose, capture, packedLight, OverlayTexture.NO_OVERLAY, ModelData.EMPTY, renderType);
					}
					bakePose.popPose();
				}
			}
		}

		Map<RenderType, VertexBuffer> buffers = capture.upload();
		return new CachedShipMesh(buffers, engineLocalPositions, entityIn.structure, xEven, zEven);
	}

	@Override
	public ResourceLocation getTextureLocation(GummiShipEntity entity) {
		return KingdomKeys.rl("textures/entity/models/gummi.png");
	}

}