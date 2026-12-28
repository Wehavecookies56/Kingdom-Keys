package online.kingdomkeys.kingdomkeys.client.render.magic;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.FastColor;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Untextured shapes the spells are made of, drawn around the origin of the pose */
public class MagicShapes {

	// They don't write depth, so whatever is inside or behind them still shows
	public static final RenderType TRANSLUCENT = create("magic_translucent", RenderStateShard.TRANSLUCENT_TRANSPARENCY);
	public static final RenderType GLOW = create("magic_glow", RenderStateShard.LIGHTNING_TRANSPARENCY);

	private static final int RING_SEGMENTS = 32;
	private static final List<Cell> CELLS = buildCells();

	private record Cell(Vector3f centre, List<Vector3f> corners) {}

	/** Colour of a point of the sphere. Rim goes from 0 where it faces the camera to 1 on its outline */
	public interface Shade {
		int color(Vector3f point, float rim, boolean border);
	}

	private static RenderType create(String name, RenderStateShard.TransparencyStateShard transparency) {
		return RenderType.create(KingdomKeys.MODID + ":" + name, DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.TRIANGLES, 1536, false, true,
				RenderType.CompositeState.builder().setShaderState(RenderStateShard.POSITION_COLOR_SHADER).setTransparencyState(transparency)
						.setCullState(RenderStateShard.NO_CULL).setWriteMaskState(RenderStateShard.COLOR_WRITE).createCompositeState(false));
	}

	/** View is where the centre is from the camera. The cells are split into hexagons when their size is under 1 */
	public static void sphere(PoseStack poseStack, VertexConsumer consumer, Vec3 view, float radius, float height, float cellSize, Shade shade) {
		poseStack.pushPose();
		poseStack.scale(radius, radius * height, radius);
		PoseStack.Pose pose = poseStack.last();
		Vector3f from = view.toVector3f().div(Math.max(radius, 0.001F));

		boolean hexagons = cellSize < 1;
		float inner = hexagons ? cellSize * 0.8F : 1;

		for (Cell cell : CELLS) {
			Vector3f last = cell.corners.getLast();
			for (Vector3f next : cell.corners) {
				vertex(consumer, pose, from, cell.centre, cell.centre, 0, shade, false);
				vertex(consumer, pose, from, cell.centre, last, inner, shade, false);
				vertex(consumer, pose, from, cell.centre, next, inner, shade, false);
				if (hexagons) {
					vertex(consumer, pose, from, cell.centre, last, inner, shade, true);
					vertex(consumer, pose, from, cell.centre, last, cellSize, shade, true);
					vertex(consumer, pose, from, cell.centre, next, cellSize, shade, true);
					vertex(consumer, pose, from, cell.centre, last, inner, shade, true);
					vertex(consumer, pose, from, cell.centre, next, cellSize, shade, true);
					vertex(consumer, pose, from, cell.centre, next, inner, shade, true);
				}
				last = next;
			}
		}
		poseStack.popPose();
	}

	private static void vertex(VertexConsumer consumer, PoseStack.Pose pose, Vector3f from, Vector3f centre, Vector3f corner, float size, Shade shade, boolean border) {
		Vector3f point = centre.lerp(corner, size, new Vector3f());
		float rim = 1 - Math.abs(from.add(point, new Vector3f()).normalize().dot(point));
		consumer.addVertex(pose, point).setColor(shade.color(point, rim, border));
	}

	/** Dark sphere with a bright outline and streaks turning around it */
	public static void darkSphere(PoseStack poseStack, VertexConsumer consumer, Vec3 view, float radius, float height, float age, int rgb, float alpha) {
		sphere(poseStack, consumer, view, radius, height, 1, (point, rim, border) -> {
			float streak = 0.5F + 0.5F * Mth.sin((float) Mth.atan2(point.z, point.x) * 3 + point.y * 5 - age * 0.6F);
			float glow = Math.min(1, rim * rim + 0.25F * streak);
			return color(FastColor.ARGB32.lerp(glow, 0xFF100018, 0xFF000000 | rgb), alpha * (0.5F + 0.4F * glow));
		});
	}

	public static void waterSphere(PoseStack poseStack, VertexConsumer consumer, Vec3 view, float radius, float age) {
		sphere(poseStack, consumer, view, radius, 1, 1, (point, rim, border) -> {
			float wave = 0.5F + 0.5F * Mth.sin((float) Mth.atan2(point.z, point.x) * 2 + point.y * 6 + age * 0.5F);
			return color(FastColor.ARGB32.lerp(Math.min(1, rim * rim + 0.35F * wave), 0xFF1E6FE0, 0xFFD8F4FF), 0.4F + 0.5F * rim);
		});
	}

	/** Horizontal band between two circles. The spikes leave every other point of the second one that much closer to the first */
	public static void ring(PoseStack.Pose pose, VertexConsumer consumer, float radius1, float y1, int color1, float radius2, float y2, int color2, float spikes) {
		Vector3f lastNear = null, lastFar = null;
		for (int i = 0; i <= RING_SEGMENTS; i++) {
			float angle = Mth.TWO_PI * i / RING_SEGMENTS, sin = Mth.sin(angle), cos = Mth.cos(angle);
			float reach = i % 2 == 0 ? 1 : 1 - spikes;
			float radius = Mth.lerp(reach, radius1, radius2);
			Vector3f near = new Vector3f(cos * radius1, y1, sin * radius1);
			Vector3f far = new Vector3f(cos * radius, Mth.lerp(reach, y1, y2), sin * radius);
			if (i > 0) {
				quad(pose, consumer, lastNear, near, color1, far, lastFar, color2);
			}
			lastNear = near;
			lastFar = far;
		}
	}

	/** The first two points share a colour, and the last two the other */
	public static void quad(PoseStack.Pose pose, VertexConsumer consumer, Vector3f a, Vector3f b, int color1, Vector3f c, Vector3f d, int color2) {
		consumer.addVertex(pose, a).setColor(color1);
		consumer.addVertex(pose, b).setColor(color1);
		consumer.addVertex(pose, c).setColor(color2);
		consumer.addVertex(pose, a).setColor(color1);
		consumer.addVertex(pose, c).setColor(color2);
		consumer.addVertex(pose, d).setColor(color2);
	}

	/** Soft round light facing the camera */
	public static void light(PoseStack poseStack, VertexConsumer consumer, Quaternionf camera, float radius, int rgb, float alpha) {
		poseStack.pushPose();
		poseStack.mulPose(camera);
		poseStack.mulPose(Axis.XP.rotationDegrees(90));
		ring(poseStack.last(), consumer, 0, 0, color(rgb, alpha), radius, 0, color(rgb, 0), 0);
		poseStack.popPose();
	}

	/** Column of fire that twists as it goes up and ends in uneven tongues */
	public static void flames(PoseStack.Pose pose, VertexConsumer consumer, float height, float radius, float age, int bottom, int top, float alpha) {
		int sides = 16, levels = 8;
		Vector3f[][] points = new Vector3f[levels + 1][sides + 1];
		int[][] colors = new int[levels + 1][sides + 1];
		for (int i = 0; i <= levels; i++) {
			float up = i / (float) levels;
			for (int j = 0; j <= sides; j++) {
				float side = Mth.TWO_PI * j / sides, angle = side + up * 2.5F + age * 0.35F;
				float tongue = 0.8F + 0.2F * Mth.sin(side * 3 + age * 0.9F) * Mth.sin(side * 2 - age * 0.5F);
				float reach = radius * (0.75F + 0.6F * up) * (1 - 0.75F * up * up * up) * (1 + 0.15F * Mth.sin(side * 4 + up * 9 - age));
				float streak = 0.6F + 0.4F * Mth.sin(side * 4 - up * 7 + age * 0.8F);
				points[i][j] = new Vector3f(Mth.cos(angle) * reach, up * height * tongue, Mth.sin(angle) * reach);
				colors[i][j] = color(FastColor.ARGB32.lerp(up, 0xFF000000 | bottom, 0xFF000000 | top), alpha * streak * (1 - up * up));
			}
		}
		for (int i = 0; i < levels; i++) {
			for (int j = 0; j < sides; j++) {
				consumer.addVertex(pose, points[i][j]).setColor(colors[i][j]);
				consumer.addVertex(pose, points[i][j + 1]).setColor(colors[i][j + 1]);
				consumer.addVertex(pose, points[i + 1][j + 1]).setColor(colors[i + 1][j + 1]);
				consumer.addVertex(pose, points[i][j]).setColor(colors[i][j]);
				consumer.addVertex(pose, points[i + 1][j + 1]).setColor(colors[i + 1][j + 1]);
				consumer.addVertex(pose, points[i + 1][j]).setColor(colors[i + 1][j]);
			}
		}
	}

	/** Four pointed star. Right and up are the directions of the camera, so it always faces it */
	public static void star(PoseStack.Pose pose, VertexConsumer consumer, Vector3f centre, Vector3f right, Vector3f up, float size, int rgb, float alpha) {
		for (int i = 0; i < 8; i++) {
			consumer.addVertex(pose, centre).setColor(color(0xFFFFFF, alpha));
			for (int j = i; j <= i + 1; j++) {
				float angle = j * Mth.HALF_PI / 2, reach = j % 2 == 0 ? size : size * 0.25F;
				Vector3f point = new Vector3f(right).mul(Mth.cos(angle) * reach).add(new Vector3f(up).mul(Mth.sin(angle) * reach)).add(centre);
				consumer.addVertex(pose, point).setColor(color(rgb, j % 2 == 0 ? 0 : alpha * 0.6F));
			}
		}
	}

	/** Ice crystal pointing forwards */
	public static void crystal(PoseStack.Pose pose, VertexConsumer consumer, float length, float radius) {
		Vector3f front = new Vector3f(0, 0, length * 0.6F), back = new Vector3f(0, 0, -length * 0.4F);
		for (int i = 0; i < 6; i++) {
			float a = Mth.TWO_PI * i / 6, b = Mth.TWO_PI * (i + 1) / 6;
			Vector3f from = new Vector3f(Mth.cos(a) * radius, Mth.sin(a) * radius, 0), to = new Vector3f(Mth.cos(b) * radius, Mth.sin(b) * radius, 0);
			int side = color(i % 2 == 0 ? 0xA8E4FF : 0x6CBCF0, 0.75F);
			for (Vector3f tip : new Vector3f[]{front, back}) {
				consumer.addVertex(pose, from).setColor(side);
				consumer.addVertex(pose, to).setColor(side);
				consumer.addVertex(pose, tip).setColor(color(0xF4FDFF, 0.9F));
			}
		}
	}

	/** Icicle growing from the centre of the shapes, white where it starts. Only the sides that face the camera are drawn */
	public static void icicle(PoseStack.Pose pose, VertexConsumer consumer, Vec3 view, Vector3f tip, float radius, float alpha) {
		int sides = 5;
		Vector3f right = new Vector3f(tip).cross(Math.abs(tip.y) > Math.abs(tip.x) ? new Vector3f(1, 0, 0) : new Vector3f(0, 1, 0)).normalize();
		Vector3f up = new Vector3f(tip).cross(right).normalize();
		float[] along = {0, 0.35F, 0.8F, 1}, widths = {0.5F, 1, 0.55F, 0};
		int[] tones = {0xC8F4F8, 0x8CD0E4, 0xA8E0EE, 0x68B0D0, 0x9CD8E8};

		for (int i = 0; i < sides; i++) {
			for (int j = 0; j < along.length - 1; j++) {
				Vector3f[] corners = new Vector3f[4];
				for (int k = 0; k < 4; k++) {
					int level = k < 2 ? j : j + 1, side = (k == 0 || k == 3 ? i : i + 1) % sides;
					// Uneven sides, so it looks broken off rather than turned on a lathe
					float angle = Mth.TWO_PI * side / sides, reach = radius * widths[level] * (side % 2 == 0 ? 1 : 0.7F);
					corners[k] = new Vector3f(tip).mul(along[level]).add(new Vector3f(right).mul(Mth.cos(angle) * reach)).add(new Vector3f(up).mul(Mth.sin(angle) * reach));
				}
				Vector3f outwards = new Vector3f(corners[1]).sub(corners[0]).cross(new Vector3f(corners[3]).sub(corners[0]));
				if (outwards.dot(new Vector3f(corners[0]).sub(new Vector3f(tip).mul(along[j]))) < 0) {
					outwards.negate();
				}
				if (outwards.dot(new Vector3f(corners[0]).add(view.toVector3f())) < 0) {
					int low = color(j == 0 ? 0xFFFFFF : tones[i], alpha * 0.95F), high = color(j == 2 ? 0xF0FDFF : tones[(i + j) % sides], alpha * (j == 2 ? 0.75F : 0.9F));
					quad(pose, consumer, corners[0], corners[1], low, corners[2], corners[3], high);
				}
			}
		}
	}

	public static float easeOut(float progress) {
		float left = 1 - Mth.clamp(progress, 0, 1);
		return 1 - left * left;
	}

	public static int color(int rgb, float alpha) {
		return FastColor.ARGB32.color(Mth.floor(Mth.clamp(alpha, 0, 1) * 255), rgb);
	}

	// Splits the faces of an icosahedron in four twice. The hexagons join the middle of the faces around each vertex, and only 12 are pentagons
	private static List<Cell> buildCells() {
		float phi = (1 + Mth.sqrt(5)) / 2;
		List<Vector3f> vertices = new ArrayList<>();
		for (int a : new int[]{-1, 1}) {
			for (float b : new float[]{-phi, phi}) {
				vertices.add(new Vector3f(0, a, b).normalize());
				vertices.add(new Vector3f(a, b, 0).normalize());
				vertices.add(new Vector3f(b, 0, a).normalize());
			}
		}

		List<Vector3f[]> faces = new ArrayList<>();
		for (int i = 0; i < 12; i++) {
			for (int j = i + 1; j < 12; j++) {
				for (int k = j + 1; k < 12; k++) {
					Vector3f a = vertices.get(i), b = vertices.get(j), c = vertices.get(k);
					// Neighbours are 1.05 apart, and the rest 1.7 or more
					if (a.distance(b) < 1.2F && b.distance(c) < 1.2F && c.distance(a) < 1.2F) {
						faces.add(new Vector3f[]{a, b, c});
					}
				}
			}
		}

		for (int split = 0; split < 2; split++) {
			List<Vector3f[]> smaller = new ArrayList<>();
			for (Vector3f[] face : faces) {
				Vector3f ab = middle(face[0], face[1]), bc = middle(face[1], face[2]), ca = middle(face[2], face[0]);
				smaller.add(new Vector3f[]{face[0], ab, ca});
				smaller.add(new Vector3f[]{face[1], bc, ab});
				smaller.add(new Vector3f[]{face[2], ca, bc});
				smaller.add(new Vector3f[]{ab, bc, ca});
			}
			faces = smaller;
		}

		Map<Vector3f, List<Vector3f>> corners = new LinkedHashMap<>();
		for (Vector3f[] face : faces) {
			Vector3f corner = new Vector3f(face[0]).add(face[1]).add(face[2]).normalize();
			for (Vector3f vertex : face) {
				corners.computeIfAbsent(vertex, v -> new ArrayList<>()).add(corner);
			}
		}

		List<Cell> cells = new ArrayList<>();
		corners.forEach((centre, around) -> {
			Vector3f side = centre.cross(Math.abs(centre.y) < 0.9F ? new Vector3f(0, 1, 0) : new Vector3f(1, 0, 0), new Vector3f()).normalize();
			Vector3f up = centre.cross(side, new Vector3f());
			around.sort(Comparator.comparingDouble(corner -> Mth.atan2(corner.dot(up), corner.dot(side))));
			cells.add(new Cell(centre, around));
		});
		return cells;
	}

	// Adding zero turns -0 into 0, as they are different keys in the map
	private static Vector3f middle(Vector3f a, Vector3f b) {
		return new Vector3f(a).add(b).normalize().add(0, 0, 0);
	}
}
