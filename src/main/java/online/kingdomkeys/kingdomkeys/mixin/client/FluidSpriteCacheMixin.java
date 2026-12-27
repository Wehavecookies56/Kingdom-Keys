package online.kingdomkeys.kingdomkeys.mixin.client;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.neoforge.client.textures.FluidSpriteCache;
import online.kingdomkeys.kingdomkeys.client.render.MirroredSprite;
import online.kingdomkeys.kingdomkeys.fluid.RisingWaterFluid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FluidSpriteCache.class)
public class FluidSpriteCacheMixin {

	@Inject(method = "getFluidSprites", at = @At("RETURN"))
	private static void mirrorRisingWater(BlockAndTintGetter level, BlockPos pos, FluidState fluid, CallbackInfoReturnable<TextureAtlasSprite[]> cir) {
		if (fluid.getType() instanceof RisingWaterFluid) {
			TextureAtlasSprite[] sprites = cir.getReturnValue();
			sprites[1] = new MirroredSprite(sprites[1]);
		}
	}
}
