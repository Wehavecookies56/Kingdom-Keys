package online.kingdomkeys.kingdomkeys.entity;

import com.google.common.base.Suppliers;
import com.google.common.collect.MapMaker;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.BitSetDiscreteVoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import online.kingdomkeys.kingdomkeys.lib.GummiStructure;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.DoubleStream;

/** The blocks of a gummi ship where they are seen, for what has to hit them and not the empty space of its bounding box */
public record GummiHull(Shape shape, Vec3 pos, float yaw, float pitch, float roll, Vec3 pivot) {
	// How close a shot has to pass to hit, the same as with any other entity
	private static final double MARGIN = 0.3;
	// Width of the columns a turned ship is split into to walk on it, as the game only collides with straight boxes
	private static final double COLUMN = 0.125;
	// Further than any ship can stick out of its position
	private static final double REACH = 32;

	// By identity, as the client and the server have the same ids
	private static final Set<Entity> LOADED = Collections.newSetFromMap(new MapMaker().weakKeys().makeMap());

	/** The ship before turning it, with the targets being what shots have to hit. The core is the middle of its most central block, and the outline both ends of each line */
	public record Shape(List<AABB> boxes, List<AABB> targets, AABB bounds, Vec3 core, Supplier<List<Vec3>> outline) {

		/** Null without blocks. The corner is where the block 0 0 0 is drawn */
		@Nullable
		public static Shape of(GummiStructure structure, Vec3 corner) {
			List<AABB> boxes = new ArrayList<>();
			BlockState[][][] blocks = structure.getBlocks();
			for (int x = 0; x < blocks.length; x++) {
				for (int y = 0; y < blocks[x].length; y++) {
					for (int z = 0; z < blocks[x][y].length; z++) {
						if (blocks[x][y][z] != null) {
							Vec3 pos = corner.add(x, y, z);
							blocks[x][y][z].getShape(EmptyBlockGetter.INSTANCE, BlockPos.ZERO).toAabbs().forEach(box -> boxes.add(box.move(pos)));
						}
					}
				}
			}
			if (boxes.isEmpty()) {
				return null;
			}
			AABB bounds = boxes.stream().reduce(AABB::minmax).get().inflate(MARGIN);
			return new Shape(boxes, boxes.stream().map(box -> box.inflate(MARGIN)).toList(), bounds, boxes.stream().map(AABB::getCenter).min(Comparator.comparingDouble(bounds.getCenter()::distanceToSqr)).get(), Suppliers.memoize(() -> outline(boxes)));
		}

		/** The edges left after joining all the blocks, with a grid that has a line wherever a box starts or ends */
		private static List<Vec3> outline(List<AABB> boxes) {
			double[] x = lines(boxes, Direction.Axis.X), y = lines(boxes, Direction.Axis.Y), z = lines(boxes, Direction.Axis.Z);
			BitSetDiscreteVoxelShape grid = new BitSetDiscreteVoxelShape(x.length - 1, y.length - 1, z.length - 1);
			for (AABB box : boxes) {
				for (int i = line(x, box.minX); i < line(x, box.maxX); i++) {
					for (int j = line(y, box.minY); j < line(y, box.maxY); j++) {
						for (int k = line(z, box.minZ); k < line(z, box.maxZ); k++) {
							grid.fill(i, j, k);
						}
					}
				}
			}
			List<Vec3> outline = new ArrayList<>();
			grid.forAllEdges((x1, y1, z1, x2, y2, z2) -> Collections.addAll(outline, new Vec3(x[x1], y[y1], z[z1]), new Vec3(x[x2], y[y2], z[z2])), true);
			return outline;
		}

		private static double[] lines(List<AABB> boxes, Direction.Axis axis) {
			return boxes.stream().flatMapToDouble(box -> DoubleStream.of(round(box.min(axis)), round(box.max(axis)))).distinct().sorted().toArray();
		}

		private static int line(double[] lines, double at) {
			return Arrays.binarySearch(lines, round(at));
		}

		// Turned blocks are not exact, and would leave lines between them
		private static double round(double at) {
			return Math.round(at * 1024) / 1024.0;
		}
	}

	/** Null if it is not a ship */
	@Nullable
	public static GummiHull of(Entity entity, float partialTick) {
		return entity instanceof GummiShipEntity ship ? ship.getHull(partialTick) : entity instanceof GummiEnemyEntity enemy ? enemy.getHull(partialTick) : null;
	}

	public static void load(Entity ship) {
		LOADED.add(ship);
	}

	/** Ships that may have some block in the area, even if their bounding box is out of it */
	public static List<Entity> near(Level level, AABB area) {
		AABB reach = area.inflate(REACH);
		return LOADED.stream().filter(ship -> ship.level() == level && ship.isAddedToLevel() && reach.contains(ship.position()) && of(ship, 1F) != null).toList();
	}

	/** Same turns as the renderers */
	private Vec3 toWorld(Vec3 point) {
		return point.subtract(pivot).zRot(roll * Mth.DEG_TO_RAD).add(pivot).xRot(pitch * Mth.DEG_TO_RAD).yRot((180 - yaw) * Mth.DEG_TO_RAD).add(pos);
	}

	private Vec3 toShip(Vec3 point) {
		return point.subtract(pos).yRot((yaw - 180) * Mth.DEG_TO_RAD).xRot(-pitch * Mth.DEG_TO_RAD).subtract(pivot).zRot(-roll * Mth.DEG_TO_RAD).add(pivot);
	}

	public Vec3 core() {
		return toWorld(shape.core);
	}

	/** Where the line enters the ship, if it does */
	public Optional<Vec3> clip(Vec3 start, Vec3 end) {
		Vec3 from = toShip(start), to = toShip(end);
		if (!shape.bounds.intersects(from, to)) {
			return Optional.empty();
		}
		return Optional.ofNullable(AABB.clip(shape.targets, from, to, BlockPos.ZERO)).map(hit -> toWorld(hit.getLocation()));
	}

	/** The blocks in the area, and right above it to know if there is room to step up */
	public List<VoxelShape> collisions(AABB area) {
		AABB column = area.expandTowards(0, 1, 0);
		double size = column.getCenter().distanceTo(column.getMinPosition()) * 2 + COLUMN;
		AABB around = AABB.ofSize(toShip(column.getCenter()), size, size, size);
		List<VoxelShape> shapes = new ArrayList<>();
		if (!shape.bounds.intersects(around)) {
			return shapes;
		}
		// Anything that gets into the column counts, without the blocks of a straight ship getting into the next one
		List<AABB> close = shape.boxes.stream().filter(around::intersects).map(box -> box.inflate(COLUMN * 0.499, 0, COLUMN * 0.499)).toList();
		for (double x = pos.x + Mth.floor((column.minX - pos.x) / COLUMN) * COLUMN; x < column.maxX; x += COLUMN) {
			for (double z = pos.z + Mth.floor((column.minZ - pos.z) / COLUMN) * COLUMN; z < column.maxZ; z += COLUMN) {
				Vec3 bottom = toShip(new Vec3(x + COLUMN / 2, column.minY, z + COLUMN / 2)), top = toShip(new Vec3(x + COLUMN / 2, column.maxY, z + COLUMN / 2));
				for (AABB box : close) {
					double from = 0, to = 1;
					for (Direction.Axis axis : Direction.Axis.VALUES) {
						double start = bottom.get(axis), length = top.get(axis) - start;
						double a = (box.min(axis) - start) / length, b = (box.max(axis) - start) / length;
						from = Math.max(from, Math.min(a, b));
						to = Math.min(to, Math.max(a, b));
					}
					if (from < to) {
						shapes.add(Shapes.create(x, column.minY + from * column.getYsize(), z, x + COLUMN, column.minY + to * column.getYsize(), z + COLUMN));
					}
				}
			}
		}
		return shapes;
	}
}
