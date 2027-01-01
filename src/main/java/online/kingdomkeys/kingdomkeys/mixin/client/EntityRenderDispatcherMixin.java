package online.kingdomkeys.kingdomkeys.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import online.kingdomkeys.kingdomkeys.entity.GummiHull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcherMixin {

	@Inject(method = "renderHitbox", at = @At("HEAD"), cancellable = true)
	private static void kingdom_Keys$renderShipBlocks(PoseStack pose, VertexConsumer buffer, Entity entity, float partialTick, float red, float green, float blue, CallbackInfo ci) {
		GummiHull hull = GummiHull.of(entity, partialTick);
		if (hull == null) {
			return;
		}
		pose.pushPose();
		pose.mulPose(Axis.YP.rotationDegrees(180 - hull.yaw()));
		pose.mulPose(Axis.XP.rotationDegrees(-hull.pitch()));
		pose.translate(hull.pivot().x, hull.pivot().y, hull.pivot().z);
		pose.mulPose(Axis.ZP.rotationDegrees(-hull.roll()));
		pose.translate(-hull.pivot().x, -hull.pivot().y, -hull.pivot().z);
		hull.shape().boxes().forEach(box -> LevelRenderer.renderLineBox(pose, buffer, box, red, green, blue, 1F));
		pose.popPose();
		ci.cancel();
	}
}
