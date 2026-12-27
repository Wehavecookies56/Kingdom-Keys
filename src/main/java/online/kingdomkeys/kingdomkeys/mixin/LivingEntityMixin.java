package online.kingdomkeys.kingdomkeys.mixin;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForgeMod;
import online.kingdomkeys.kingdomkeys.block.ModBlocks;
import online.kingdomkeys.kingdomkeys.data.GlobalData;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {

    @SuppressWarnings("UnreachableCode")
    @Redirect(method = "die", at = @At(value = "INVOKE", target = "Lorg/slf4j/Logger;info(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", remap = false))
    public void stopDeathLogSpam(Logger instance, String s, Object o, Object o1) {
        GlobalData globalData = (GlobalData.get((LivingEntity)(Object)this));
        if (globalData != null) {
            if (globalData.getLevel() > 0) {
                return;
            }
        }
        instance.info(s, o, o1);
    }

    // Same speed water sinks at, upwards. Near the surface it sinks as usual, so the entity floats instead of bouncing out
    @Inject(method = "getFluidFallingAdjustedMovement", at = @At("HEAD"), cancellable = true)
    private void riseInRisingWater(double gravity, boolean isFalling, Vec3 movement, CallbackInfoReturnable<Vec3> cir) {
        LivingEntity entity = (LivingEntity) (Object) this;
        if (!entity.isSprinting() && entity.getFluidTypeHeight(NeoForgeMod.WATER_TYPE.value()) > entity.getFluidJumpThreshold()
                && entity.level().getBlockStates(entity.getBoundingBox().deflate(0.001)).anyMatch(state -> state.is(ModBlocks.risingWater.get()))) {
            cir.setReturnValue(movement.add(0, gravity / 16, 0));
        }
    }

}
