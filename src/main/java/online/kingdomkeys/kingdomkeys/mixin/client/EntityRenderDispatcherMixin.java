package online.kingdomkeys.kingdomkeys.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import online.kingdomkeys.kingdomkeys.entity.GummiHull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcherMixin {

	@Inject(method = "renderHitbox", at = @At("HEAD"), cancellable = true)
	private static void kingdom_Keys$renderShipOutline(PoseStack pose, VertexConsumer buffer, Entity entity, float partialTick, float red, float green, float blue, CallbackInfo ci) {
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
		List<Vec3> outline = hull.shape().outline().get();
		for (int i = 0; i < outline.size(); i++) {
			Vec3 point = outline.get(i), way = outline.get(i | 1).subtract(outline.get(i & ~1)).normalize();
			buffer.addVertex(pose.last(), point.toVector3f()).setColor(red, green, blue, 1F).setNormal(pose.last(), (float) way.x, (float) way.y, (float) way.z);
		}
		pose.popPose();
		ci.cancel();
	}
}
