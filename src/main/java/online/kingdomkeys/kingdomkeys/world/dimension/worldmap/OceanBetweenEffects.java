package online.kingdomkeys.kingdomkeys.world.dimension.worldmap;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterDimensionSpecialEffectsEvent;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import org.joml.Matrix4f;
import org.joml.Vector3f;

import java.util.Random;
import java.util.function.Consumer;

/** Sky of the Ocean Between: gradient, nebulae, twinkling stars and shooting stars, all drawn from code */
@EventBusSubscriber(value = Dist.CLIENT)
public class OceanBetweenEffects extends DimensionSpecialEffects {

	private static final int STARS = 1800, NEBULA_PUFFS = 90;
	private static final Star[] STAR = new Star[STARS];
	private static final float[][] PUFF = new float[NEBULA_PUFFS][7]; // x, y, z, size, r, g, b

	// Uploaded once, as they never change
	private static VertexBuffer gradient, nebulae;

	/** A small diamond, its corners worked out beforehand as there are so many */
	private record Star(Vector3f centre, Vector3f[] corners, float phase) {}

	static {
		Random random = new Random(20021226L);
		for (int i = 0; i < STARS; i++) {
			Vector3f dir = direction(random);
			float size = 0.16F + (float) Math.pow(random.nextFloat(), 4) * 0.7F;
			STAR[i] = new Star(new Vector3f(dir).mul(100F), rim(dir, size, 4), random.nextFloat() * Mth.TWO_PI);
		}
		float[][] colours = {{0.45F, 0.15F, 0.75F}, {0.10F, 0.35F, 0.85F}, {0.05F, 0.60F, 0.65F}};
		Vector3f[] centres = {direction(random), direction(random), direction(random)};
		for (int i = 0; i < NEBULA_PUFFS; i++) {
			int cloud = i % 3;
			Vector3f dir = new Vector3f(centres[cloud]).add(direction(random).mul(0.55F)).normalize();
			PUFF[i] = new float[]{dir.x, dir.y, dir.z, 12F + random.nextFloat() * 22F, colours[cloud][0], colours[cloud][1], colours[cloud][2]};
		}
	}

	private static Vector3f direction(Random random) {
		Vector3f v = new Vector3f((float) random.nextGaussian(), (float) random.nextGaussian(), (float) random.nextGaussian());
		return v.normalize();
	}

	public OceanBetweenEffects() {
		super(Float.NaN, false, SkyType.NONE, false, false);
	}

	@SubscribeEvent
	public static void register(RegisterDimensionSpecialEffectsEvent event) {
		event.register(KingdomKeys.rl("ocean_between"), new OceanBetweenEffects());
	}

	@Override
	public Vec3 getBrightnessDependentFogColor(Vec3 fogColor, float brightness) {
		return new Vec3(0.03, 0.03, 0.10);
	}

	@Override
	public boolean isFoggyAt(int x, int y) {
		return false;
	}

	@Override
	public boolean renderSky(ClientLevel level, int ticks, float partialTick, Matrix4f modelViewMatrix, Camera camera, Matrix4f projectionMatrix, boolean isFoggy, Runnable setupFog) {
		float time = ticks + partialTick;
		if (gradient == null) {
			gradient = bake(OceanBetweenEffects::buildGradient);
			nebulae = bake(OceanBetweenEffects::buildNebulae);
		}

		RenderSystem.depthMask(false);
		RenderSystem.enableBlend();
		RenderSystem.disableCull();
		RenderSystem.setShader(GameRenderer::getPositionColorShader);

		RenderSystem.defaultBlendFunc();
		draw(gradient, modelViewMatrix, projectionMatrix);

		// Additive, so overlapping puffs and stars add their light
		RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
		Matrix4f slow = new Matrix4f(modelViewMatrix).rotateY(time * 0.00012F).rotateZ(0.35F);

		draw(nebulae, slow, projectionMatrix);

		BufferBuilder stars = Tesselator.getInstance().begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);
		for (Star star : STAR) {
			disc(stars, slow, star.centre(), star.corners(), 0.85F, 0.9F, 1F, 0.7F + 0.3F * Mth.sin(time * 0.05F + star.phase()));
		}
		shootingStar(stars, modelViewMatrix, time, 0);
		shootingStar(stars, modelViewMatrix, time + 97F, 1);
		BufferUploader.drawWithShader(stars.buildOrThrow());

		RenderSystem.defaultBlendFunc();
		RenderSystem.enableCull();
		RenderSystem.disableBlend();
		RenderSystem.depthMask(true);
		return true;
	}

	private static VertexBuffer bake(Consumer<BufferBuilder> shape) {
		BufferBuilder builder = Tesselator.getInstance().begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);
		shape.accept(builder);
		VertexBuffer buffer = new VertexBuffer(VertexBuffer.Usage.STATIC);
		buffer.bind();
		buffer.upload(builder.buildOrThrow());
		VertexBuffer.unbind();
		return buffer;
	}

	private static void draw(VertexBuffer buffer, Matrix4f modelView, Matrix4f projection) {
		buffer.bind();
		buffer.drawWithShader(modelView, projection, GameRenderer.getPositionColorShader());
		VertexBuffer.unbind();
	}

	/** The outline of a blob facing the camera from that direction */
	private static Vector3f[] rim(Vector3f dir, float size, int sides) {
		Vector3f side = new Vector3f(dir).cross(Math.abs(dir.y) < 0.99F ? new Vector3f(0, 1, 0) : new Vector3f(1, 0, 0)).normalize();
		Vector3f up = new Vector3f(dir).cross(side).normalize();
		Vector3f[] rim = new Vector3f[sides];
		for (int i = 0; i < sides; i++) {
			float angle = Mth.TWO_PI * i / sides;
			rim[i] = new Vector3f(dir).mul(100F).fma(Mth.cos(angle) * size, side).fma(Mth.sin(angle) * size, up);
		}
		return rim;
	}

	/** Solid in the middle and fading to nothing at the rim */
	private static void disc(BufferBuilder buffer, Matrix4f m, Vector3f centre, Vector3f[] rim, float r, float g, float b, float alpha) {
		for (int i = 0; i < rim.length; i++) {
			Vector3f from = rim[i], to = rim[(i + 1) % rim.length];
			buffer.addVertex(m, centre.x, centre.y, centre.z).setColor(r, g, b, alpha);
			buffer.addVertex(m, from.x, from.y, from.z).setColor(r, g, b, 0F);
			buffer.addVertex(m, to.x, to.y, to.z).setColor(r, g, b, 0F);
		}
	}

	private static void buildNebulae(BufferBuilder buffer) {
		Matrix4f identity = new Matrix4f();
		for (float[] p : PUFF) {
			Vector3f dir = new Vector3f(p[0], p[1], p[2]);
			disc(buffer, identity, new Vector3f(dir).mul(100F), rim(dir, p[3], 12), p[4], p[5], p[6], 0.055F);
		}
	}

	private static void shootingStar(BufferBuilder buffer, Matrix4f m, float time, int lane) {
		int period = 200;
		float age = time % period;
		if (age > 24) {
			return;
		}
		Random random = new Random((long) (time / period) * 31L + lane);
		Vector3f from = direction(random);
		Vector3f travel = new Vector3f(from).cross(direction(random)).normalize();
		float fade = Mth.sin(age / 24F * Mth.PI);
		for (int i = 0; i < 14; i++) {
			Vector3f at = new Vector3f(from).add(new Vector3f(travel).mul((age - i * 0.6F) * 0.012F)).normalize();
			disc(buffer, m, new Vector3f(at).mul(100F), rim(at, 0.45F * (1F - i / 16F), 4), 0.7F, 0.85F, 1F, fade * (1F - i / 14F));
		}
	}

	private static void buildGradient(BufferBuilder buffer) {
		int rings = 8, segments = 16;
		for (int i = 0; i < rings; i++) {
			for (int j = 0; j < segments; j++) {
				int[][] corners = {{i, j}, {i + 1, j}, {i + 1, j + 1}, {i, j}, {i + 1, j + 1}, {i, j + 1}};
				for (int[] c : corners) {
					float pitch = Mth.PI * c[0] / rings - Mth.HALF_PI;
					float yaw = Mth.TWO_PI * c[1] / segments;
					float y = Mth.sin(pitch);
					float horizon = 1F - Math.abs(y);
					buffer.addVertex(Mth.cos(pitch) * Mth.cos(yaw) * 110F, y * 110F, Mth.cos(pitch) * Mth.sin(yaw) * 110F)
							.setColor(0.008F + 0.035F * horizon, 0.008F + 0.025F * horizon, 0.035F + 0.11F * horizon, 1F);
				}
			}
		}
	}
}
