package online.kingdomkeys.kingdomkeys.world.worldmap;

import net.minecraft.world.phys.Vec3;

import java.util.*;

/** Currents of speed between the worlds of the star map, joining them all with as little track as possible */
public final class GummiRoutes {

	public static final double RADIUS = 12;

	/** Winds around the straight line between both ends. Everything along it is measured on that line */
	public record Tube(Vec3 from, Vec3 direction, double length) {
		public Vec3 centre(double along) {
			int bends = Math.max(1, (int) Math.round(length / 300));
			double turn = Math.PI * along / length, width = length / bends * 0.075;
			Vec3 side = direction.cross(Math.abs(direction.y) < 0.99 ? new Vec3(0, 1, 0) : new Vec3(1, 0, 0)).normalize();
			return from.add(direction.scale(along)).add(side.scale(width * Math.sin(turn * bends * 2))).add(side.cross(direction).scale(width * 0.6 * Math.sin(turn * (bends * 2 + 1))));
		}

		public Vec3 way(double along) {
			return centre(along + 0.5).subtract(centre(along - 0.5)).normalize();
		}

		/** How far along is the closest point of the tube */
		public double nearest(Vec3 pos) {
			double along = pos.subtract(from).dot(direction);
			for (int i = 0; i < 4; i++) {
				Vec3 way = way(along);
				along += pos.subtract(centre(along)).dot(way) * way.dot(direction);
			}
			return along;
		}

		public boolean contains(Vec3 pos, double margin) {
			double along = nearest(pos);
			return along >= -margin && along <= length + margin && pos.distanceTo(centre(along)) <= RADIUS + margin;
		}
	}

	private GummiRoutes() {}

	public static List<Tube> tubes(Collection<GummiWorld> all, Set<GummiWorld> known) {
		List<GummiWorld> pending = new ArrayList<>(all);
		pending.sort(Comparator.comparing(w -> w.dimension().location().toString()));
		List<Tube> tubes = new ArrayList<>();
		if (pending.size() < 2) {
			return tubes;
		}
		List<GummiWorld> joined = new ArrayList<>();
		joined.add(pending.removeFirst());
		while (!pending.isEmpty()) {
			GummiWorld from = null, to = null;
			double best = Double.MAX_VALUE;
			for (GummiWorld a : joined) {
				for (GummiWorld b : pending) {
					double distance = a.worldmapPosition().distanceToSqr(b.worldmapPosition());
					if (distance < best) {
						best = distance;
						from = a;
						to = b;
					}
				}
			}
			pending.remove(to);
			joined.add(to);
			// A route shows once the player knows both worlds
			if (known.contains(from) && known.contains(to)) {
				Vec3 line = to.worldmapPosition().subtract(from.worldmapPosition());
				double start = from.scale() + from.approachRange() + 16;
				double length = line.length() - start - to.scale() - to.approachRange() - 16;
				if (length > 0) {
					tubes.add(new Tube(from.worldmapPosition().add(line.normalize().scale(start)), line.normalize(), length));
				}
			}
		}
		return tubes;
	}
}
