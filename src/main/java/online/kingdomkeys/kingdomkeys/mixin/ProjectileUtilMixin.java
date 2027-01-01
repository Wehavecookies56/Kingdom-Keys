package online.kingdomkeys.kingdomkeys.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import online.kingdomkeys.kingdomkeys.entity.GummiHull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

/** Shots and clicks hit the blocks of the gummi ships instead of their bounding box */
@Mixin(ProjectileUtil.class)
public class ProjectileUtilMixin {

	// A turned ship sticks out of its bounding box, so it may not be among the found ones
	@WrapOperation(method = "getEntityHitResult*", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;getEntities(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;"))
	private static List<Entity> kingdom_Keys$findShips(Level level, Entity asker, AABB area, Predicate<Entity> filter, Operation<List<Entity>> original) {
		List<Entity> found = new ArrayList<>(original.call(level, asker, area, filter));
		for (Entity ship : GummiHull.near(level, area)) {
			if (ship != asker && !found.contains(ship) && filter.test(ship)) {
				found.add(ship);
			}
		}
		return found;
	}

	@WrapOperation(method = "getEntityHitResult*", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/AABB;clip(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Ljava/util/Optional;"))
	private static Optional<Vec3> kingdom_Keys$clipHull(AABB box, Vec3 start, Vec3 end, Operation<Optional<Vec3>> original, @Local(argsOnly = true) Entity asker, @Local(ordinal = 2) Entity target) {
		return kingdom_Keys$hitsBox(asker, target) ? original.call(box, start, end) : GummiHull.of(target, 1F).clip(start, end);
	}

	@WrapOperation(method = "getEntityHitResult*", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/AABB;contains(Lnet/minecraft/world/phys/Vec3;)Z"))
	private static boolean kingdom_Keys$insideBox(AABB box, Vec3 start, Operation<Boolean> original, @Local(argsOnly = true) Entity asker, @Local(ordinal = 2) Entity target) {
		return original.call(box, start) && kingdom_Keys$hitsBox(asker, target);
	}

	// Riders can not click through their own ship
	@Unique
	private static boolean kingdom_Keys$hitsBox(Entity asker, Entity target) {
		return GummiHull.of(target, 1F) == null || asker.getRootVehicle() == target;
	}
}
