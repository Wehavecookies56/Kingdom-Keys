package online.kingdomkeys.kingdomkeys.block.gummi;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import online.kingdomkeys.kingdomkeys.entity.GummiShotEntity;
import online.kingdomkeys.kingdomkeys.lib.Quarter;

import javax.annotation.Nullable;
import java.util.List;

/** A 2x2 weapon whose cannons point away from the surface it is placed on */
public class GummiDomeWeaponBlock extends GummiWeaponBlock {
    /** From the centre to each cannon of those with several, in blocks */
    private static final double CANNON_DISTANCE = 0.3;

    public GummiDomeWeaponBlock(GummiBlockProperties gummiProperties, ShotType shotType) {
        super(gummiProperties, shotType);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction face = context.getClickedFace();

        if (face.getAxis().isVertical()) {
            return super.getStateForPlacement(context);
        }

        // It spreads along the wall instead of the way the player looks, which would be into it
        BlockState down = defaultBlockState().setValue(HORIZONTAL_FACING, face.getCounterClockWise()).setValue(QUARTER, Quarter.RIGHT);
        BlockState up = defaultBlockState().setValue(HORIZONTAL_FACING, face.getClockWise()).setValue(QUARTER, Quarter.LEFT);
        return fits(context, up) ? up : fits(context, down) ? down : null;
    }

    private boolean fits(BlockPlaceContext context, BlockState state) {
        return getMultiBlockPositions(context.getClickedPos(), state).stream().skip(1).allMatch(pos -> context.getLevel().getBlockState(pos).isAir());
    }

    private static Direction cannonDirection(BlockState state) {
        Direction facing = state.getValue(HORIZONTAL_FACING);
        return switch (state.getValue(QUARTER)) {
            case BOTTOM -> Direction.UP;
            case TOP -> Direction.DOWN;
            case RIGHT -> facing.getClockWise();
            case LEFT -> facing.getCounterClockWise();
        };
    }

    /** From the centre of the main block to just outside the cannon */
    private Vec3 toMuzzle(BlockState state) {
        BlockPos opposite = getMultiBlockPositions(BlockPos.ZERO, state).get(3);
        return Vec3.atLowerCornerOf(opposite).scale(0.5).add(Vec3.atLowerCornerOf(cannonDirection(state).getNormal()).scale(0.75));
    }

    @Override
    public Vec3 getMuzzleOffset(BlockState state) {
        return toMuzzle(state).multiply(-1, 1, -1);
    }

    @Override
    public void castShotFromRedstone(Level level, float xRot, float yRot, float dmg, Vec3 pos, float speed) {
        BlockPos blockPos = BlockPos.containing(pos);
        BlockState state = level.getBlockState(blockPos);
        List<BlockPos> parts = getMultiBlockPositions(BlockPos.ZERO, state);

        // Shots that open out leave from the cannon on their side
        Vec3 spread = Vec3.atLowerCornerOf(parts.get(1)).scale(Math.tan(Math.toRadians(yRot)))
                .add(Vec3.atLowerCornerOf(parts.get(2)).scale(Math.tan(Math.toRadians(xRot))));
        Vec3 direction = Vec3.atLowerCornerOf(cannonDirection(state).getNormal()).add(spread);

        GummiShotEntity shot = new GummiShotEntity(level, shotType.name().toLowerCase(), dmg);
        shot.setPos(blockPos.getCenter().add(toMuzzle(state)).add(spread.normalize().scale(CANNON_DISTANCE)));
        shot.shoot(direction.x, direction.y, direction.z, speed, 0);
        level.addFreshEntity(shot);
    }
}
