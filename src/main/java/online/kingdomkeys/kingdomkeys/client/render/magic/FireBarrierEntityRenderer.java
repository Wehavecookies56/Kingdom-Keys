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
import online.kingdomkeys.kingdomkeys.entity.magic.FireBarrierEntity;

/** The fireballs of the barriers and the pillars of Raging Storm, turning around the caster */
@OnlyIn(Dist.CLIENT)
public class FireBarrierEntityRenderer extends EntityRenderer<FireBarrierEntity> {

	private static final int TAIL = 12;

	public FireBarrierEntityRenderer(EntityRendererProvider.Context context) {
		super(context);
		this.shadowRadius = 0F;
	}

	@Override
	public void render(FireBarrierEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
		if (entity.getOwner() == null) {
			return;
		}
		float age = entity.tickCount + partialTicks;
		float power = MagicShapes.easeOut(age / 6F) * Mth.clamp((entity.tier.duration - age) / 6F, 0, 1);
		Vec3 owner = entity.getOwner().getPosition(partialTicks).subtract(entity.getPosition(partialTicks));

		poseStack.pushPose();
		poseStack.translate(owner.x, owner.y, owner.z);
		for (MagicPass pass : MagicPass.values()) {
			VertexConsumer consumer = buffer.getBuffer(pass == MagicPass.BODY ? MagicShapes.TRANSLUCENT : MagicShapes.GLOW);
			for (int i = 0; i < entity.tier.orbits.length; i++) {
				if (entity.tier.column > 0) {
					pillar(entity, poseStack, consumer, pass, i, age, power);
				} else {
					fireball(entity, poseStack, consumer, pass, i, age, power);
				}
			}
		}
		poseStack.popPose();
		super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
	}

	// All the bodies go before all the glows, so the buffer changes only once
	private enum MagicPass {BODY, GLOW}

	private void pillar(FireBarrierEntity entity, PoseStack poseStack, VertexConsumer consumer, MagicPass pass, int index, float age, float power) {
		Vec3 at = entity.flameAt(index, age);
		float height = entity.tier.column * 1.25F * power, radius = entity.tier.hitRadius;
		// So the pillars don't all flicker the same
		float time = age + index * 17;
		poseStack.pushPose();
		poseStack.translate(at.x, at.y, at.z);
		if (pass == MagicPass.BODY) {
			MagicShapes.ring(poseStack.last(), consumer, 0, 0.04F, MagicShapes.color(0xFFA030, 0.7F * power), radius * 1.8F, 0.04F, MagicShapes.color(0xFF3000, 0), 0);
			MagicShapes.flames(poseStack.last(), consumer, height, radius, time, 0xFF8A18, 0xD81800, 0.8F);
		} else {
			MagicShapes.flames(poseStack.last(), consumer, height * 0.8F, radius * 0.65F, time * 1.3F + 5, 0xFFB030, 0xFF4000, 0.7F);
			MagicShapes.flames(poseStack.last(), consumer, height * 0.55F, radius * 0.35F, time * 1.6F + 9, 0xFFF0B0, 0xFF9020, 0.8F);
		}
		poseStack.popPose();
	}

	// The lights shrink and redden along the way it came from
	private void fireball(FireBarrierEntity entity, PoseStack poseStack, VertexConsumer consumer, MagicPass pass, int index, float age, float power) {
		for (int i = pass == MagicPass.BODY ? TAIL : TAIL / 3; i >= 0; i--) {
			float tail = i / (float) TAIL;
			Vec3 at = entity.flameAt(index, Math.max(0, age - tail * 4));
			poseStack.pushPose();
			poseStack.translate(at.x, at.y, at.z);
			if (pass == MagicPass.BODY) {
				MagicShapes.light(poseStack, consumer, entityRenderDispatcher.cameraOrientation(), 0.6F * (1 - 0.7F * tail) * power, FastColor.ARGB32.lerp(tail, 0xFFFF9020, 0xFFD82000), 0.85F * (1 - tail));
			} else {
				MagicShapes.light(poseStack, consumer, entityRenderDispatcher.cameraOrientation(), 0.35F * (1 - 1.5F * tail) * power, 0xFFE090, 0.9F * (1 - tail));
			}
			poseStack.popPose();
		}
	}

	// The flames turn further away than the entity reaches
	@Override
	public boolean shouldRender(FireBarrierEntity entity, Frustum camera, double camX, double camY, double camZ) {
		return true;
	}

	@Override
	public ResourceLocation getTextureLocation(FireBarrierEntity entity) {
		return KingdomKeys.rl("textures/entity/models/cube.png");
	}
}
