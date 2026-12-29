package online.kingdomkeys.kingdomkeys.client.render.block;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.model.data.ModelData;
import online.kingdomkeys.kingdomkeys.block.ModBlocks;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiBlockBase;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiCostLevel;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiHangarBlock;
import online.kingdomkeys.kingdomkeys.client.ClientUtils;
import online.kingdomkeys.kingdomkeys.client.TrailRenderer;
import online.kingdomkeys.kingdomkeys.config.ModConfigs;
import online.kingdomkeys.kingdomkeys.entity.GummiShipEntity;
import online.kingdomkeys.kingdomkeys.entity.block.GummiCoreTileEntity;
import online.kingdomkeys.kingdomkeys.entity.block.GummiHangarTileEntity;
import online.kingdomkeys.kingdomkeys.item.GummiShipBlueprintItem;
import online.kingdomkeys.kingdomkeys.item.ModComponents;
import online.kingdomkeys.kingdomkeys.lib.GummiStructure;
import online.kingdomkeys.kingdomkeys.lib.LineDisplay;
import online.kingdomkeys.kingdomkeys.util.Utils;
import org.joml.Matrix4f;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import static net.minecraft.Util.NIL_UUID;

public class GummiHangarRenderer implements BlockEntityRenderer<GummiHangarTileEntity> {

	private record GhostBlock(int x, int y, int z, BlockState state) {}

	//Cooldown between updates
	private static final int REFRESH_TIME = 5;

	public GummiHangarRenderer(BlockEntityRendererProvider.Context context) {

    }

	//Missing pieces that still draw as hologram (ghost) blocks
	@SuppressWarnings("unchecked")
	private List<GhostBlock> ghosts(GummiHangarTileEntity hangar, GummiStructure struct, Direction facing, int size, int[] offsets) {
		long now = hangar.getLevel().getGameTime();

		if (struct == hangar.ghostsSource && size == hangar.ghostsSize && facing == hangar.ghostsFacing && now - hangar.ghostsAt < REFRESH_TIME) {
			return (List<GhostBlock>) hangar.ghosts;
		}

		hangar.ghostsSource = struct;
		hangar.ghostsSize = size;
		hangar.ghostsFacing = facing;
		hangar.ghostsAt = now;

		Rotation rotation = switch (facing) {
			case NORTH -> Rotation.CLOCKWISE_180;
			case WEST -> Rotation.CLOCKWISE_90;
			case EAST -> Rotation.COUNTERCLOCKWISE_90;
			default -> Rotation.NONE;
		};

		List<GhostBlock> found = new ArrayList<>();
		int max = size - 1;

		for (int x = 0; x < size; x++) {
			for (int y = 0; y < size; y++) {
				for (int z = 0; z < size; z++) {
					BlockState expected = struct.getBlocks()[x][y][z];

					if (expected == null || expected.isAir() || !Utils.isGummiOrigin(expected)) {
						continue;
					}

					expected = Utils.rotateBlock(expected, rotation);

					int rx = x, rz = z;
					switch (facing) {
						case NORTH -> { rx = max - x; rz = max - z; }
						case EAST -> { rx = z; rz = max - x; }
						case WEST -> { rx = max - z; rz = x; }
					}

					BlockPos worldPos = hangar.getBlockPos().offset(offsets[0] + rx, y, offsets[1] + rz);
					BlockState current = hangar.getLevel().getBlockState(worldPos);

					// Not equals: several orientations of the same piece are indistinguishable once placed
					if (GummiBlockBase.sameAppearance(current, expected)) {
						continue;
					}

					found.add(new GhostBlock(offsets[0] + rx, y, offsets[1] + rz, expected));
				}
			}
		}

		hangar.ghosts = found;
		return found;
	}

    private static final float HOLOGRAM_RANGE = 20;
    private static final int HOLOGRAM_REFRESH = 10;
    private static final int HOLOGRAM_COLOR = 0x55FFFF, HOLOGRAM_OVER = 0xFF5555;

    private void renderCostHologram(GummiHangarTileEntity hangar, PoseStack poseStack, MultiBufferSource buffer, Direction facing, int size) {
        Minecraft mc = Minecraft.getInstance();
        long now = mc.level.getGameTime();

        if (hangar.hologramTime == Long.MIN_VALUE || now - hangar.hologramTime >= HOLOGRAM_REFRESH) {
            hangar.hologramTime = now;
            GummiStructure onPlate = Utils.getGummiStructureWithFacing(NIL_UUID, "", mc.level, hangar.getBlockPos(), facing, size);
            GummiShipEntity.ShipStats stats = onPlate == null ? null : Utils.getShipStats(onPlate);
            hangar.hologramCost = stats == null || stats.weight() <= 0 ? -1 : stats.cost();
            hangar.hologramArmour = stats == null ? 0 : stats.armour();
            hangar.hologramShip = Utils.getGummiShipInBuildPlate(mc.level, hangar.getBlockPos(), facing, size);
            hangar.hologramShipCount = Utils.getAmountOfGummiShipsInBuildPlate(mc.level, hangar.getBlockPos(), facing, size) + (hangar.hologramCost >= 0 ? 1 : 0);

            // A finished ship standing on the plate is an entity, so its cost comes from the ship itself
            if (hangar.hologramCost < 0 && hangar.hologramShip != null && hangar.hologramShip.structure != null) {
                hangar.hologramCost = hangar.hologramShip.getShipStats().cost();
            }
        }

        // With several ships on the plate there is no telling whose cost or tank to show, so it says so instead
        if (hangar.hologramShipCount > 1) {
            renderHologramLine(mc, poseStack, buffer, Component.translatable("kingdomkeys.gummi.hangar.several_ships", hangar.hologramShipCount), HOLOGRAM_OVER);
            return;
        }

        if (hangar.hologramCost < 0) {
            return;
        }

        GummiShipEntity ship = hangar.hologramShip != null && hangar.hologramShip.isAlive() ? hangar.hologramShip : null;

        int max = GummiCostLevel.maxCost(hangar.getCostLimitLevel());
        Component text = Component.literal(Utils.translateToLocal("container.gummi_hangar.cost") + ": " + hangar.hologramCost + "/" + max);
        int colour = hangar.hologramCost > max ? HOLOGRAM_OVER : HOLOGRAM_COLOR;

        poseStack.pushPose();
        {
            poseStack.translate(0.5, 1.6, 0.5);
            poseStack.mulPose(mc.getEntityRenderDispatcher().cameraOrientation());
            poseStack.scale(0.025F, -0.025F, 0.025F);

            Font font = mc.font;
            float x = -font.width(text) / 2F;
            font.drawInBatch(text, x, -20, colour, false, poseStack.last().pose(), buffer, Font.DisplayMode.SEE_THROUGH, 0x40000000, LightTexture.FULL_BRIGHT);
            font.drawInBatch(text, x, -20, colour, false, poseStack.last().pose(), buffer, Font.DisplayMode.NORMAL, 0, LightTexture.FULL_BRIGHT);

            float armour = -1F, damage = 0F;
            int fuel = 0, maxFuel = 0;

            if (ship != null && ship.structure != null) {
                armour = ship.getShipStats().armour();
                damage = ship.getDamage();
                fuel = ship.getFuel();
                maxFuel = ship.getMaxFuel();
            } else {
                GummiCoreTileEntity core = hangar.editedCore(mc.level, hangar.getBlockPos(), hangar.getBlockState(), size);
                if (core != null) {
                    armour = hangar.hologramArmour;
                    damage = core.getDamage();
                    fuel = core.getFuel();
                    maxFuel = GummiShipEntity.getMaxFuelForSize(size);
                }
            }

            if (armour >= 0F) {
                float hull = armour <= 0 ? 0F : Mth.clamp((armour - damage) / armour, 0F, 1F);
                hologramBar(font, poseStack, buffer, -10, "HP", hull, hull <= 0.25F ? HOLOGRAM_OVER : HOLOGRAM_HULL);

                if (ModConfigs.SERVER.gummiShipFuelSystem.get()) {
                    float tank = maxFuel <= 0 ? 0F : Mth.clamp((float) fuel / maxFuel, 0F, 1F);
                    hologramBar(font, poseStack, buffer, 0, Utils.translateToLocal("container.gummi_ship.fuel"), tank, tank <= 0.2F ? HOLOGRAM_OVER : HOLOGRAM_FUEL);
                }
            }
        }
        poseStack.popPose();
    }

    private static void renderHologramLine(Minecraft mc, PoseStack poseStack, MultiBufferSource buffer, Component text, int colour) {
        poseStack.pushPose();
        {
            poseStack.translate(0.5, 1.6, 0.5);
            poseStack.mulPose(mc.getEntityRenderDispatcher().cameraOrientation());
            poseStack.scale(0.025F, -0.025F, 0.025F);

            Font font = mc.font;
            float x = -font.width(text) / 2F;
            font.drawInBatch(text, x, 0, colour, false, poseStack.last().pose(), buffer, Font.DisplayMode.SEE_THROUGH, 0x40000000, LightTexture.FULL_BRIGHT);
            font.drawInBatch(text, x, 0, colour, false, poseStack.last().pose(), buffer, Font.DisplayMode.NORMAL, 0, LightTexture.FULL_BRIGHT);
        }
        poseStack.popPose();
    }

    private static final int HOLOGRAM_HULL = 0x55FF55, HOLOGRAM_FUEL = 0xFFAA00, BAR_EMPTY = 0x404040;
    private static final int BAR_SEGMENTS = 20;

    private static void hologramBar(Font font, PoseStack poseStack, MultiBufferSource buffer, float y, String label, float filled, int colour) {
        int lit = Math.round(Mth.clamp(filled, 0F, 1F) * BAR_SEGMENTS);
        Component line = Component.literal(label + " ").withColor(colour)
                .append(Component.literal("|".repeat(lit)).withColor(colour))
                .append(Component.literal("|".repeat(BAR_SEGMENTS - lit)).withColor(BAR_EMPTY));

        Matrix4f pose = poseStack.last().pose();
        float x = -font.width(line) / 2F;
        font.drawInBatch(line, x, y, 0xFFFFFF, false, pose, buffer, Font.DisplayMode.SEE_THROUGH, 0x40000000, LightTexture.FULL_BRIGHT);
        font.drawInBatch(line, x, y, 0xFFFFFF, false, pose, buffer, Font.DisplayMode.NORMAL, 0, LightTexture.FULL_BRIGHT);
    }

    @Override
    public int getViewDistance() {
        return 96;
    }

    @Override
    public void render(GummiHangarTileEntity TE, float partialTicks, PoseStack matrixStackIn, MultiBufferSource bufferIn, int combinedLightIn, int combinedOverlayIn) {
        matrixStackIn.pushPose();
        {
            BlockState state = Minecraft.getInstance().level.getBlockState(TE.getBlockPos());
            if(state.getBlock() != ModBlocks.gummiHangar.get()) {
                matrixStackIn.popPose();
                return;
            }

            Direction facing = state.getValue(GummiHangarBlock.FACING);
            int size = GummiHangarBlock.getSize(state.getValue(GummiHangarBlock.LEVEL));
            VertexConsumer vertexLines = bufferIn.getBuffer(RenderType.LINES);

            Vec3 origin = new Vec3(0,0,0);
            Vec3 dest = new Vec3(size,size,size);
            switch(facing){
                case NORTH -> {
                    origin = new Vec3(-size/2,0,1);
                    dest = new Vec3(size/2+1,size,size+1);
                }
                case SOUTH -> {
                    origin = new Vec3(-size/2,0,0);
                    dest = new Vec3(size/2+1,size,-size);
                }
                case WEST -> {
                    origin = new Vec3(1,0,-size/2);
                    dest = new Vec3(size+1,size,size/2+1);
                }
                case EAST -> {
                    origin = new Vec3(-size,0,-size/2);
                    dest = new Vec3(0,size,size/2+1);
                }
            }

            float dist = (float) Math.sqrt(Minecraft.getInstance().player.distanceToSqr(TE.getBlockPos().getX(), TE.getBlockPos().getY(), TE.getBlockPos().getZ()));
            if(dist < 80) {
                renderAreas(TE.getAreaWidth(), TE.getAreaDepth(), facing, origin, dest, matrixStackIn, vertexLines, (80-dist)/100F);
            }

            if (state.getValue(GummiHangarBlock.SHOW_COST) && dist < HOLOGRAM_RANGE) {
                renderCostHologram(TE, matrixStackIn, bufferIn, facing, size);
            }

            if (TE.servicing) {
                renderServiceTrails(TE, state, facing, size, partialTicks, matrixStackIn, bufferIn);
            }

            if(state.getValue(GummiHangarBlock.DISPLAY_BLUEPRINT)) {
                ItemStack stack = TE.inventory.get().getStackInSlot(0);
                if (GummiShipBlueprintItem.isBlueprint(stack)) {
                    GummiStructure blueprint = stack.get(ModComponents.GUMMI_STRUCTURE);
                    int[] offsets = Utils.getShipOffset(facing, size);

                    GummiStructure struct = blueprint == null ? null : TE.fitted(blueprint, size);

                    if (struct != null && offsets != null) {
                        for (GhostBlock ghost : ghosts(TE, struct, facing, size, offsets)) {
                            matrixStackIn.pushPose();
                            {
                                matrixStackIn.translate(ghost.x(), ghost.y(), ghost.z());
                                ClientUtils.renderSingleBlock(ghost.state(), matrixStackIn, bufferIn, 0xF000F0, OverlayTexture.NO_OVERLAY, ModelData.EMPTY, ClientUtils.shipHologramRenderType, 0.75F);
                            }
                            matrixStackIn.popPose();
                        }
                    }
                }
            }
        }
        matrixStackIn.popPose();
    }

    private static void renderAreas(LineDisplay width, LineDisplay depth, Direction facing, Vec3 origin, Vec3 dest, PoseStack poseStack, VertexConsumer lines, float a) {
        for (int area = 0; area < 4; area++) {
            boolean evenWidth = (area & 1) != 0, evenDepth = (area & 2) != 0;
            // With both options on both axes, the two mixed ones would only clutter the centre
            if (!width.shows(evenWidth) || !depth.shows(evenDepth) || evenWidth != evenDepth && width == LineDisplay.BOTH && depth == LineDisplay.BOTH) {
                continue;
            }

            boolean alongZ = facing.getAxis() == Direction.Axis.Z;
            int trimX = (alongZ ? evenWidth : evenDepth) ? 1 : 0, trimZ = (alongZ ? evenDepth : evenWidth) ? 1 : 0;
            double x1 = origin.x(), x2 = dest.x(), z1 = origin.z(), z2 = dest.z();
            switch (facing) {
                case NORTH -> { x1 += trimX; z2 -= trimZ; }
                case SOUTH -> { x2 -= trimX; z2 += trimZ; }
                case EAST -> { x1 += trimX; z1 += trimZ; }
                case WEST -> { x2 -= trimX; z2 -= trimZ; }
            }

            // Blue for odd, pink for even, yellow for an even width only and green for an even depth only
            float r = evenWidth ? 1F : evenDepth ? 0.4F : 0.3F;
            float g = evenWidth ? evenDepth ? 0.4F : 0.85F : evenDepth ? 1F : 0.8F;
            float b = evenWidth == evenDepth ? 1F : 0.3F;
            renderArea(poseStack, lines, x1, z1, x2, z2, (int) dest.y(), r, g, b, a);
        }
    }

    // The outline of the area, with an X on the floor that crosses at its centre
    private static void renderArea(PoseStack poseStack, VertexConsumer lines, double x1, double z1, double x2, double z2, int height, float r, float g, float b, float a) {
        LevelRenderer.renderLineBox(poseStack, lines, x1, 0, z1, x2, height, z2, r, g, b, a);
        ClientUtils.drawLine(lines, poseStack, x1, 0, z1, x2, 0, z2, r, g, b, a);
        ClientUtils.drawLine(lines, poseStack, x2, 0, z1, x1, 0, z2, r, g, b, a);
        // And a + along its axes
        double midX = (x1 + x2) / 2, midZ = (z1 + z2) / 2;
        ClientUtils.drawLine(lines, poseStack, midX, 0, z1, midX, 0, z2, r, g, b, a);
        ClientUtils.drawLine(lines, poseStack, x1, 0, midZ, x2, 0, midZ, r, g, b, a);
    }

    private static final float TRAIL_R = 0.35F, TRAIL_G = 1F, TRAIL_B = 0.45F;
    private static final float TRAIL_WIDTH = 0.025F;
    private static final int TRAIL_SAMPLES = 16;
    private static final double TRAIL_SPAN = 0.2D, TRAIL_ARC = 2.5D;

    // Green streams arcing from the hangar into the ship it is charging, each landing on a different block every trip
    private void renderServiceTrails(GummiHangarTileEntity TE, BlockState state, Direction facing, int size, float partialTicks, PoseStack poseStack, MultiBufferSource buffer) {
        Level level = TE.getLevel();
        if (level == null) {
            return;
        }

        BlockPos pos = TE.getBlockPos();
        int hangarLevel = state.getValue(GummiHangarBlock.LEVEL);
        int trails = GummiHangarTileEntity.trailCount(hangarLevel);
        int tripTicks = GummiHangarTileEntity.tripTicks(hangarLevel);

        List<GummiShipEntity> ships = Utils.getAllGummiShipsInBuildPlate(level, pos, facing, size);
        List<Long> seeds = new ArrayList<>();
        List<Function<RandomSource, Vec3>> landings = new ArrayList<>();

        for (GummiShipEntity ship : ships) {
            seeds.add((long) ship.getId());
            landings.add(random -> GummiHangarTileEntity.hullPoint(ship, random));
        }

        if (ships.isEmpty()) {
            GummiCoreTileEntity core = TE.editedCore(level, pos, state, size);
            if (core == null) {
                return;
            }

            AABB plate = GummiHangarTileEntity.buildPlate(pos, state, size);
            seeds.add(core.getBlockPos().asLong());
            landings.add(random -> GummiHangarTileEntity.platePoint(level, plate, core.getBlockPos(), random));
        }

        Vec3 origin = Vec3.atLowerCornerOf(pos);
        Vec3 from = Vec3.atCenterOf(pos).add(0D, 0.6D, 0D);
        VertexConsumer consumer = buffer.getBuffer(RenderType.debugQuads());
        Matrix4f pose = poseStack.last().pose();

        double now = Util.getMillis() / 50D;

        for (int target = 0; target < seeds.size(); target++) {
            for (int trail = 0; trail < trails; trail++) {
                double time = now + (double) trail * tripTicks / trails;
                long trip = (long) Math.floor(time / tripTicks);
                double head = (time - trip * tripTicks) / tripTicks;

                RandomSource landing = RandomSource.create(seeds.get(target) * 31L + trail * 7919L + trip);
                Vec3 end = landings.get(target).apply(landing);
                Vec3 peak = from.add(end).scale(0.5D).add(0D, TRAIL_ARC, 0D);

                List<Vec3> points = new ArrayList<>();
                for (int i = 0; i < TRAIL_SAMPLES; i++) {
                    double t = head - TRAIL_SPAN * i / (TRAIL_SAMPLES - 1);
                    if (t < 0D) {
                        break;
                    }
                    double u = 1D - t;
                    points.add(from.scale(u * u).add(peak.scale(2D * u * t)).add(end.scale(t * t)));
                }

                if (points.size() >= 4) {
                    TrailRenderer.render(points.toArray(Vec3[]::new), origin, pose, consumer, TRAIL_R, TRAIL_G, TRAIL_B, TRAIL_WIDTH);
                }
            }
        }
    }

    @Override
    public AABB getRenderBoundingBox(GummiHangarTileEntity blockEntity) {
        BlockState state = blockEntity.getBlockState();
        int size = state.hasProperty(GummiHangarBlock.LEVEL) ? GummiHangarBlock.getSize(state.getValue(GummiHangarBlock.LEVEL)) : GummiHangarBlock.getSize(10);

        return new AABB(blockEntity.getBlockPos()).inflate(size + 1, 0, size + 1).expandTowards(0, size + 1, 0);
    }
}
