package online.kingdomkeys.kingdomkeys.client.render.magic;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.entity.magic.BlizzazaEntity;

import javax.annotation.Nullable;

@OnlyIn(Dist.CLIENT)
public class BlizzardEntityRenderer extends EntityRenderer<ThrowableProjectile> {

	public BlizzardEntityRenderer(EntityRendererProvider.Context context) {
		super(context);
		this.shadowRadius = 0F;
	}

	@Override
	public void render(ThrowableProjectile entity, float entityYaw, float partialTicks, PoseStack matrixStackIn, MultiBufferSource bufferIn, int packedLightIn) {
		if (entity.tickCount > 1) { // Prevent entity rendering in your face
			boolean blizzaza = entity instanceof BlizzazaEntity;
			float age = entity.tickCount + partialTicks;
			float size = blizzaza ? 2.2F : 1;
			VertexConsumer consumer = bufferIn.getBuffer(MagicShapes.TRANSLUCENT);
			matrixStackIn.pushPose();
			matrixStackIn.translate(0, entity.getBbHeight() / 2, 0);
			matrixStackIn.mulPose(Axis.YP.rotationDegrees(Mth.rotLerp(partialTicks, entity.yRotO, entity.getYRot())));
			matrixStackIn.mulPose(Axis.XN.rotationDegrees(Mth.lerp(partialTicks, entity.xRotO, entity.getXRot())));
			matrixStackIn.mulPose(Axis.ZP.rotationDegrees(age * 18));
			MagicShapes.crystal(matrixStackIn.last(), consumer, 0.9F * size, 0.16F * size);
			for (int i = 0; blizzaza && i < 4; i++) {
				matrixStackIn.pushPose();
				matrixStackIn.mulPose(Axis.ZP.rotationDegrees(90 * i));
				matrixStackIn.translate(0, 0.7F, -0.4F);
				MagicShapes.crystal(matrixStackIn.last(), consumer, 0.7F, 0.12F);
				matrixStackIn.popPose();
			}
			matrixStackIn.popPose();
		}
		super.render(entity, entityYaw, partialTicks, matrixStackIn, bufferIn, packedLightIn);
	}

	@Nullable
	@Override
	public ResourceLocation getTextureLocation(ThrowableProjectile entity) {
		return KingdomKeys.rl("textures/entity/models/cube.png");
	}
}
