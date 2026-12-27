package online.kingdomkeys.kingdomkeys.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.model.data.ModelData;
import online.kingdomkeys.kingdomkeys.entity.GummiEnemyEntity;
import online.kingdomkeys.kingdomkeys.lib.GummiStructure;

/** Draws the enemy's blocks, centred on what was actually built rather than on the hangar's size */
public class GummiEnemyRenderer extends EntityRenderer<GummiEnemyEntity> {

	public GummiEnemyRenderer(EntityRendererProvider.Context context) {
		super(context);
	}

	@Override
	public void render(GummiEnemyEntity entity, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light) {
		GummiStructure structure = entity.getStructure();
		if (structure != null) {
			BlockRenderDispatcher blocks = Minecraft.getInstance().getBlockRenderer();
			int overlay = OverlayTexture.pack(0F, entity.hurtTime > 0);
			pose.pushPose();
			// The nose is the low Z end, as on the players' ships
			pose.mulPose(Axis.YP.rotationDegrees(180F - yaw));
			pose.translate(-entity.getCentre().x, -entity.getCentre().y, -entity.getCentre().z);
			BlockState[][][] states = structure.getBlocks();
			for (int x = 0; x < states.length; x++) {
				for (int y = 0; y < states[x].length; y++) {
					for (int z = 0; z < states[x][y].length; z++) {
						BlockState state = states[x][y][z];
						if (state == null || state.isAir()) {
							continue;
						}
						pose.pushPose();
						pose.translate(x, y, z);
						// Blocks that give light, like the eyes, stay bright
						blocks.renderSingleBlock(state, pose, buffers, state.getLightEmission() > 0 ? 0xF000F0 : light, overlay, ModelData.EMPTY, null);
						pose.popPose();
					}
				}
			}
			pose.popPose();
		}
		super.render(entity, yaw, partialTick, pose, buffers, light);
	}

	@Override
	public ResourceLocation getTextureLocation(GummiEnemyEntity entity) {
		return InventoryMenu.BLOCK_ATLAS;
	}
}
