package online.kingdomkeys.kingdomkeys.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.EntityGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.VoxelShape;
import online.kingdomkeys.kingdomkeys.entity.GummiHull;
import online.kingdomkeys.kingdomkeys.entity.KKVehicleEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.ArrayList;
import java.util.List;

/** Parked gummi ships are as solid as their blocks, except for other ships */
@Mixin(EntityGetter.class)
public interface EntityGetterMixin {

	@ModifyExpressionValue(method = "getEntityCollisions", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/EntityGetter;getEntities(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;"))
	private List<Entity> kingdom_Keys$ignoreShipBoxes(List<Entity> found, @Local(argsOnly = true) Entity asker) {
		return asker instanceof KKVehicleEntity ? found : found.stream().filter(entity -> GummiHull.of(entity, 1F) == null).toList();
	}

	@ModifyReturnValue(method = "getEntityCollisions", at = @At("RETURN"))
	private List<VoxelShape> kingdom_Keys$addShipBlocks(List<VoxelShape> original, @Local(argsOnly = true) Entity asker, @Local(argsOnly = true) AABB area) {
		if (!(this instanceof Level level) || asker instanceof KKVehicleEntity) {
			return original;
		}
		List<VoxelShape> shapes = new ArrayList<>(original);
		for (Entity ship : GummiHull.near(level, area)) {
			if (asker == null ? ship.canBeCollidedWith() : asker.canCollideWith(ship)) {
				shapes.addAll(GummiHull.of(ship, 1F).collisions(area));
			}
		}
		return shapes;
	}
}
