package online.kingdomkeys.kingdomkeys.client.render.magic;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.entity.magic.WaterEntity;

import org.joml.Vector3f;

import javax.annotation.Nullable;

@OnlyIn(Dist.CLIENT)
public class WaterEntityRenderer extends EntityRenderer<WaterEntity> {

	public WaterEntityRenderer(EntityRendererProvider.Context context) {
		super(context);
		this.shadowRadius = 0F;
	}

	@Override
	public void render(WaterEntity entity, float entityYaw, float partialTicks, PoseStack matrixStackIn, MultiBufferSource bufferIn, int packedLightIn) {
		float age = entity.tickCount + partialTicks;
		Vec3 position = entity.getPosition(partialTicks);
		VertexConsumer consumer = bufferIn.getBuffer(MagicShapes.TRANSLUCENT);
		matrixStackIn.pushPose();
		if (entity.tickCount < entity.tier.shieldTicks) {
			if (entity.getOwner() != null) {
				Vec3 owner = entity.getOwner().getPosition(partialTicks).subtract(position);
				matrixStackIn.translate(owner.x, owner.y, owner.z);
				ribbon(matrixStackIn.last(), consumer, entity.tier, age, 0);
				ribbon(matrixStackIn.last(), consumer, entity.tier, age, Mth.PI);
			}
		} else if (entity.tickCount > entity.tier.shieldTicks + 1) { // Prevent entity rendering in your face
			float middle = entity.getBbHeight() / 2;
			matrixStackIn.translate(0, middle, 0);
			MagicShapes.waterSphere(matrixStackIn, consumer, position.add(0, middle, 0).subtract(entityRenderDispatcher.camera.getPosition()), entity.tier.ballRadius + 0.1F, age);
		}
		matrixStackIn.popPose();
		super.render(entity, entityYaw, partialTicks, matrixStackIn, bufferIn, packedLightIn);
	}

	// Ribbon of water around the caster, that closes in on them right before it is thrown
	private static void ribbon(PoseStack.Pose pose, VertexConsumer consumer, WaterEntity.Tier tier, float age, float start) {
		float radius = tier.shieldRadius * MagicShapes.easeOut(age / 5F) * (0.3F + 0.7F * MagicShapes.easeOut((tier.shieldTicks - age) / 5F));
		float head = start + age * tier.spin * 0.35F * Mth.DEG_TO_RAD;
		Vector3f lastTop = null, lastBottom = null;
		int lastColor = 0;
		for (int i = 0; i <= 24; i++) {
			float tail = i / 24F, angle = head - tail * 4;
			float x = Mth.cos(angle) * radius, z = Mth.sin(angle) * radius;
			float y = 1 + 0.35F * Mth.sin(angle + start), width = 0.02F + 0.16F * Mth.sin(tail * Mth.PI);
			Vector3f top = new Vector3f(x, y + width, z), bottom = new Vector3f(x, y - width, z);
			int color = MagicShapes.color(FastColor.ARGB32.lerp(tail, 0xFFD8F4FF, 0xFF1E6FE0), 0.8F * (1 - tail));
			if (i > 0) {
				MagicShapes.quad(pose, consumer, lastTop, lastBottom, lastColor, bottom, top, color);
			}
			lastTop = top;
			lastBottom = bottom;
			lastColor = color;
		}
	}

	// The ribbons reach further than the entity
	@Override
	public boolean shouldRender(WaterEntity entity, Frustum camera, double camX, double camY, double camZ) {
		return true;
	}

	@Nullable
	@Override
	public ResourceLocation getTextureLocation(WaterEntity entity) {
		return KingdomKeys.rl("textures/entity/models/cube.png");
	}

}
