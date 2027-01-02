package online.kingdomkeys.kingdomkeys.block.gummi;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;
import java.util.Map;

/** Each one gives the ship that carries it a boost to store */
public class GummiHasteBlock extends GummiBlockBase {
    public static final int MAX_BOOSTS = 3;

    private final Map<BlockState, VoxelShape> shapes = getShapeForEachState(GummiHasteBlock::shapeOf);

    public GummiHasteBlock(GummiBlockProperties gummiProperties) {
        super(gummiProperties);
    }

    /** A slab against the surface it is placed on */
    private static VoxelShape shapeOf(BlockState state) {
        double[] box = state.getValue(VERTICAL) ? new double[]{0.5, 0, 0, 1, 1, 1} : new double[]{0, 0, 0, 1, 0.5, 1};
        return buildRotated(List.of(box), xRotation(state.getValue(QUARTER)), yRotation(state.getValue(HORIZONTAL_FACING)));
    }

    @Override
    protected VoxelShape customShape(BlockState state) {
        return shapes.get(state);
    }

    @Override
    protected void appendStats(List<Component> tooltip) {
        tooltip.add(Component.translatable("kingdomkeys.gummi.block.haste", MAX_BOOSTS).withStyle(ChatFormatting.GRAY));
    }
}
