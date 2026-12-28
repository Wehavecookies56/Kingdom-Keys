package online.kingdomkeys.kingdomkeys.client.render.magic;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLivingEvent;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.effects.ModMobEffects;
import online.kingdomkeys.kingdomkeys.entity.magic.WarpEntity;

import javax.annotation.Nullable;

@OnlyIn(Dist.CLIENT)
public class GravityEntityRenderer extends EntityRenderer<ThrowableProjectile> {

	public GravityEntityRenderer(EntityRendererProvider.Context context) {
		super(context);
		this.shadowRadius = 0F;
	}

	@Override
	public void render(ThrowableProjectile entity, float entityYaw, float partialTicks, PoseStack matrixStackIn, MultiBufferSource bufferIn, int packedLightIn) {
		if (entity.tickCount > 1) { // Prevent entity rendering in your face
			float age = entity.tickCount + partialTicks;
			float middle = entity.getBbHeight() / 2;
			Vec3 view = entity.getPosition(partialTicks).add(0, middle, 0).subtract(entityRenderDispatcher.camera.getPosition());
			matrixStackIn.pushPose();
			matrixStackIn.translate(0, middle, 0);
			MagicShapes.darkSphere(matrixStackIn, bufferIn.getBuffer(MagicShapes.TRANSLUCENT), view, 0.4F, 1, age, entity instanceof WarpEntity ? MagicEffectRenderer.WARP_COLOR : MagicEffectRenderer.GRAVITY_COLOR, 1);
			matrixStackIn.popPose();
		}
		super.render(entity, entityYaw, partialTicks, matrixStackIn, bufferIn, packedLightIn);
	}

	@Nullable
	@Override
	public ResourceLocation getTextureLocation(ThrowableProjectile entity) {
		return KingdomKeys.rl("textures/entity/models/cube.png");
	}

	@EventBusSubscriber(value = Dist.CLIENT)
	public static class Events {
		@SubscribeEvent
		public static void RenderEntity(RenderLivingEvent.Pre<? extends LivingEntity, ? extends EntityModel<?>> event) {
			if (event.getEntity().hasEffect(ModMobEffects.GRAVITY)) { //|| event.getEntity().getDisplayName().getString().equals(new String(Base64.getDecoder().decode("c3RlbDEwMzQ=")))) {
				PoseStack mat = event.getPoseStack();
				mat.scale(1.5F, 0.01F, 1.5F);
			}
		}
	}
}
