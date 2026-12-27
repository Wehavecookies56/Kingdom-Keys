package online.kingdomkeys.kingdomkeys.world.worldmap;

import net.minecraft.world.phys.Vec3;

import java.util.*;

/** Rings of speed between the worlds of the star map, joining them all with as little track as possible */
public final class GummiRoutes {

	public static final double SPACING = 48, RADIUS = 7;

	public record Ring(Vec3 pos, Vec3 direction) {}

	private GummiRoutes() {}

	public static List<Ring> rings(Collection<GummiWorld> all, Set<GummiWorld> known) {
		List<GummiWorld> pending = new ArrayList<>(all);
		pending.sort(Comparator.comparing(w -> w.dimension().location().toString()));
		List<Ring> rings = new ArrayList<>();
		if (pending.size() < 2) {
			return rings;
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
				addRings(rings, from, to);
			}
		}
		return rings;
	}

	private static void addRings(List<Ring> rings, GummiWorld from, GummiWorld to) {
		Vec3 line = to.worldmapPosition().subtract(from.worldmapPosition());
		double length = line.length();
		Vec3 direction = line.normalize();
		double start = from.scale() + from.approachRange() + 16;
		double end = length - to.scale() - to.approachRange() - 16;
		for (double d = start; d <= end; d += SPACING) {
			rings.add(new Ring(from.worldmapPosition().add(direction.scale(d)), direction));
		}
	}
}
