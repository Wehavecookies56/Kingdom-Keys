package online.kingdomkeys.kingdomkeys.block.gummi;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import online.kingdomkeys.kingdomkeys.block.BaseBlock;
import online.kingdomkeys.kingdomkeys.client.sound.ModSounds;
import online.kingdomkeys.kingdomkeys.item.ICreativeTab;
import online.kingdomkeys.kingdomkeys.lib.Corner;
import online.kingdomkeys.kingdomkeys.lib.Quarter;

import javax.annotation.Nullable;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class GummiBlockBase extends BaseBlock implements ICreativeTab {

    DyeColor color;
    List<Supplier<Block>> blocks;
    GummiPlacementType placementType;
    GummiBlockProperties.Shape shape;
    boolean isMultiBlock;

    // Aero fins thickness
    private static final double AERO_MIN = 0.4, AERO_MAX = 0.6;
    // Built once per shape, facing and quarter rather than per query
    private static final Map<GummiBlockProperties.Shape, Map<Direction, Map<Quarter, VoxelShape>>> SHAPES = new EnumMap<>(GummiBlockProperties.Shape.class);
    // The same for shapes that can also be laid on their back
    private static final Map<GummiBlockProperties.Shape, Map<Direction, Map<Quarter, VoxelShape>>> LYING_SHAPES = new EnumMap<>(GummiBlockProperties.Shape.class);
    // Face placed shapes key off FACING alone, including up and down, so they need their own table
    private static final Map<GummiBlockProperties.Shape, Map<Direction, VoxelShape>> FACING_SHAPES = new EnumMap<>(GummiBlockProperties.Shape.class);
    // Corner placed shapes key off CORNER and HALF instead
    private static final Map<GummiBlockProperties.Shape, Map<Corner, Map<Half, VoxelShape>>> CORNER_SHAPES = new EnumMap<>(GummiBlockProperties.Shape.class);
    /** Facing, quarter and steepness folded onto one representative per group of orientations that look the same */
    private static final Map<GummiBlockProperties.Shape, int[]> EDGE_CANONICAL = new EnumMap<>(GummiBlockProperties.Shape.class);

    static {
        List<double[]> wedge = List.of(
                new double[]{0, 0, 0, 0.5, 1, 1},
                new double[]{0.5, 0, 0, 1, 0.5, 1}
        );

        register(SHAPES, GummiBlockProperties.Shape.WEDGE, wedge);

        register(SHAPES, GummiBlockProperties.Shape.PIE, wedge);

        register(SHAPES, GummiBlockProperties.Shape.AERO_WEDGE, List.of(
                new double[]{0, 0, AERO_MIN, 0.5, 1, AERO_MAX},
                new double[]{0.5, 0, AERO_MIN, 1, 0.5, AERO_MAX}
        ));

        register(SHAPES, GummiBlockProperties.Shape.AERO_PLATE, List.of(new double[]{0, 0, AERO_MIN, 1, 1, AERO_MAX}));

        register(SHAPES, GummiBlockProperties.Shape.STEEP_WEDGE_BASE, List.of(
                new double[]{0, 0, 0, 1, 0.5, 1},
                new double[]{0, 0.5, 0, 0.75, 1, 1}
        ));

        register(LYING_SHAPES, GummiBlockProperties.Shape.STEEP_WEDGE_BASE, List.of(
                new double[]{0, 0, 0, 0.5, 1, 1},
                new double[]{0.5, 0, 0, 1, 0.75, 1}
        ));

        register(SHAPES, GummiBlockProperties.Shape.STEEP_WEDGE_TIP, List.of(
                new double[]{0, 0, 0, 0.5, 0.5, 1},
                new double[]{0, 0.5, 0, 0.25, 1, 1}
        ));

        register(LYING_SHAPES, GummiBlockProperties.Shape.STEEP_WEDGE_TIP, List.of(
                new double[]{0, 0, 0, 0.5, 0.5, 1},
                new double[]{0.5, 0, 0, 1, 0.25, 1}
        ));

        registerFacing(GummiBlockProperties.Shape.SLAB, List.of(new double[]{0, 0, 0, 1, 0.5, 1}));

        List<double[]> centredPyramid = List.of(
                new double[]{0, 0, 0, 1, 0.5, 1},
                new double[]{0.25, 0.5, 0.25, 0.75, 1, 0.75}
        );

        registerFacing(GummiBlockProperties.Shape.SQUARE_PYRAMID, centredPyramid);

        registerFacing(GummiBlockProperties.Shape.TRIANGULAR_PYRAMID, centredPyramid);

        List<double[]> centredPyramidBase = List.of(
                new double[]{0, 0, 0, 1, 0.5, 1},
                new double[]{0.125, 0.5, 0.125, 0.875, 1, 0.875}
        );

        registerFacing(GummiBlockProperties.Shape.SQUARE_PYRAMID_BASE, centredPyramidBase);

        registerFacing(GummiBlockProperties.Shape.TRIANGULAR_PYRAMID_BASE, centredPyramidBase);

        List<double[]> centredPyramidTip = List.of(
                new double[]{0.25, 0, 0.25, 0.75, 0.5, 0.75},
                new double[]{0.375, 0.5, 0.375, 0.625, 1, 0.625}
        );

        registerFacing(GummiBlockProperties.Shape.SQUARE_PYRAMID_TIP, centredPyramidTip);

        registerFacing(GummiBlockProperties.Shape.TRIANGULAR_PYRAMID_TIP, centredPyramidTip);

        registerCorner(GummiBlockProperties.Shape.PYRAMID, List.of(
                new double[]{0, 0, 0.5, 0.5, 1, 1},
                new double[]{0, 0, 0, 0.5, 0.5, 0.5},
                new double[]{0.5, 0, 0.5, 1, 0.5, 1}
        ));

        registerCorner(GummiBlockProperties.Shape.ROUND_CORNER, List.of(
                new double[]{0, 0, 0, 1, 0.5, 1},
                new double[]{0, 0.5, 0.5, 0.5, 1, 1}
        ));

        registerCorner(GummiBlockProperties.Shape.INNER_CORNER, List.of(
                new double[]{0.5, 0, 0, 1, 1, 1},
                new double[]{0, 0, 0, 0.5, 0.5, 1},
                new double[]{0, 0.5, 0, 0.5, 1, 0.5}
        ));

        SHAPES.keySet().forEach(shape -> EDGE_CANONICAL.put(shape, foldEdge(shape)));
    }

    /**
     * Several facing and quarter pairs land the same shape in the same place: a wedge laid on its side is the
     * same wedge whichever of the two ways round you place it. The player cannot tell them apart, but the
     * blueprint comparison could, so each group of identical orientations is folded onto one representative.
     */
    private static int[] foldEdge(GummiBlockProperties.Shape shape) {
        int[] canonical = new int[shape.canLie() ? 32 : 16];
        VoxelShape[] shapes = new VoxelShape[canonical.length];

        for (Direction facing : Direction.Plane.HORIZONTAL) {
            for (Quarter quarter : Quarter.values()) {
                shapes[edgeIndex(facing, quarter)] = SHAPES.get(shape).get(facing).get(quarter);

                if (shape.canLie()) {
                    shapes[16 + edgeIndex(facing, quarter)] = LYING_SHAPES.get(shape).get(facing).get(quarter);
                }
            }
        }

        for (int i = 0; i < canonical.length; i++) {
            canonical[i] = i;

            for (int seen = 0; seen < i; seen++) {
                if (canonical[seen] == seen && !Shapes.joinIsNotEmpty(shapes[seen], shapes[i], BooleanOp.NOT_SAME)) {
                    canonical[i] = seen;
                    break;
                }
            }
        }

        return canonical;
    }

    private static int edgeIndex(Direction facing, Quarter quarter) {
        return facing.get2DDataValue() * 4 + quarter.ordinal();
    }

    /**
     * The orientation kept for a state that has visually identical alternatives, so that two blocks a player
     * would call the same are the same block state too.
     */
    public BlockState canonical(BlockState state) {
        int[] table = EDGE_CANONICAL.get(shape);

        if (table == null || !state.hasProperty(HORIZONTAL_FACING) || !state.hasProperty(QUARTER)) {
            return state;
        }

        int index = edgeIndex(state.getValue(HORIZONTAL_FACING), state.getValue(QUARTER));
        int folded = table[isLying(state) ? 16 + index : index];

        return state.setValue(HORIZONTAL_FACING, Direction.from2DDataValue(folded % 16 / 4))
                .setValue(QUARTER, Quarter.values()[folded % 4])
                .trySetValue(STEEP, folded < 16);
    }

    public static boolean isLying(BlockState state) {
        return state.hasProperty(STEEP) && !state.getValue(STEEP);
    }

    /** Whether two states would be indistinguishable once placed, which is what a blueprint should ask */
    public static boolean sameAppearance(BlockState placed, BlockState wanted) {
        if (placed.equals(wanted)) {
            return true;
        }

        if (placed.getBlock() != wanted.getBlock() || !(placed.getBlock() instanceof GummiBlockBase gummi)) {
            return false;
        }

        return gummi.canonical(placed).equals(gummi.canonical(wanted));
    }

    private static void registerFacing(GummiBlockProperties.Shape shape, List<double[]> base) {
        Map<Direction, VoxelShape> byFacing = new EnumMap<>(Direction.class);

        for (Direction facing : Direction.values()) {
            byFacing.put(facing, buildRotated(base, facingXRotation(facing), facingYRotation(facing)));
        }

        FACING_SHAPES.put(shape, byFacing);
    }

    private static void registerCorner(GummiBlockProperties.Shape shape, List<double[]> base) {
        Map<Corner, Map<Half, VoxelShape>> byCorner = new EnumMap<>(Corner.class);

        for (Corner corner : Corner.values()) {
            Map<Half, VoxelShape> byHalf = new EnumMap<>(Half.class);

            for (Half half : Half.values()) {
                byHalf.put(half, buildRotated(base, half == Half.TOP ? 180 : 0, cornerYRotation(corner, half)));
            }

            byCorner.put(corner, byHalf);
        }

        CORNER_SHAPES.put(shape, byCorner);
    }

    /**
     * Matches the y rotation the generated blockstate gives each corner. Flipping to the top half also
     * shifts the corner round by one quarter turn, which is why the two halves need separate tables.
     */
    private static int cornerYRotation(Corner corner, Half half) {
        int quarter = switch (corner) {
            case CORNER1 -> 1;
            case CORNER2 -> 2;
            case CORNER3 -> 3;
            case CORNER4 -> 0;
        };

        return ((half == Half.TOP ? quarter + 3 : quarter) % 4) * 90;
    }

    /** Matches the rotations the generated blockstate gives each facing for face placed blocks */
    private static int facingXRotation(Direction facing) {
        return switch (facing) {
            case UP -> 0;
            case DOWN -> 180;
            default -> 90;
        };
    }

    private static int facingYRotation(Direction facing) {
        return switch (facing) {
            case EAST -> 90;
            case SOUTH -> 180;
            case WEST -> 270;
            default -> 0;
        };
    }

    private static void register(Map<GummiBlockProperties.Shape, Map<Direction, Map<Quarter, VoxelShape>>> shapes, GummiBlockProperties.Shape shape, List<double[]> base) {
        Map<Direction, Map<Quarter, VoxelShape>> byFacing = new EnumMap<>(Direction.class);

        for (Direction facing : Direction.Plane.HORIZONTAL) {
            Map<Quarter, VoxelShape> byQuarter = new EnumMap<>(Quarter.class);

            for (Quarter quarter : Quarter.values()) {
                byQuarter.put(quarter, buildRotated(base, xRotation(quarter), yRotation(facing)));
            }

            byFacing.put(facing, byQuarter);
        }

        shapes.put(shape, byFacing);
    }

    //Outline shape, disable to restore back to full blocks
    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape custom = customShape(state);
        return custom != null ? custom : super.getShape(state, level, pos, context);
    }

    @Override
    protected VoxelShape getOcclusionShape(BlockState state, BlockGetter level, BlockPos pos) {
        return Shapes.empty();
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape custom = customShape(state);
        return custom != null ? custom : super.getCollisionShape(state, level, pos, context);
    }

    private static final Map<SoundType, SoundType> GUMMI_SOUNDS = new HashMap<>();

    public static SoundType gummiSound(SoundType base) {
        return GUMMI_SOUNDS.computeIfAbsent(base, from -> new SoundType(from.getVolume(), from.getPitch(), ModSounds.gummiRemove.get(), from.getStepSound(), ModSounds.gummiPlace.get(), from.getHitSound(), from.getFallSound()));
    }

    @Override
    protected SoundType getSoundType(BlockState state) {
        return gummiSound(super.getSoundType(state));
    }

    @Nullable
    protected VoxelShape customShape(BlockState state) {
        Map<Corner, Map<Half, VoxelShape>> byCorner = CORNER_SHAPES.get(shape);

        if (byCorner != null && state.hasProperty(CORNER) && state.hasProperty(HALF)) {
            return byCorner.get(state.getValue(CORNER)).get(state.getValue(HALF));
        }

        Map<Direction, VoxelShape> byFacing = FACING_SHAPES.get(shape);

        if (byFacing != null) {
            return byFacing.get(state.hasProperty(FACING) ? state.getValue(FACING) : Direction.UP);
        }

        Map<Direction, Map<Quarter, VoxelShape>> byEdge = (isLying(state) ? LYING_SHAPES : SHAPES).get(shape);

        if (byEdge != null && state.hasProperty(HORIZONTAL_FACING) && state.hasProperty(QUARTER)) {
            return byEdge.get(state.getValue(HORIZONTAL_FACING)).get(state.getValue(QUARTER));
        }

        return null;
    }

    @Nullable
    public VoxelShape debugCollisionShape(BlockState state) {
        return customShape(state);
    }

    /** Matches the x rotation the generated blockstate gives each quarter */
    protected static int xRotation(Quarter quarter) {
        return switch (quarter) {
            case BOTTOM -> 0;
            case RIGHT -> 90;
            case TOP -> 180;
            case LEFT -> 270;
        };
    }

    /** Matches the y rotation the generated blockstate gives each facing */
    protected static int yRotation(Direction facing) {
        return switch (facing) {
            case NORTH -> 90;
            case EAST -> 180;
            case SOUTH -> 270;
            default -> 0;
        };
    }

    protected static VoxelShape buildRotated(List<double[]> boxes, int xRot, int yRot) {
        VoxelShape shape = Shapes.empty();

        for (double[] box : boxes) {
            double[] rotated = box;

            // Same order the model rotation uses: about X first, then about Y
            for (int turn = 0; turn < xRot / 90; turn++) {
                rotated = new double[]{rotated[0], rotated[2], 1 - rotated[4], rotated[3], rotated[5], 1 - rotated[1]};
            }
            for (int turn = 0; turn < yRot / 90; turn++) {
                rotated = new double[]{1 - rotated[5], rotated[1], rotated[0], 1 - rotated[2], rotated[4], rotated[3]};
            }

            shape = Shapes.or(shape, Shapes.box(rotated[0], rotated[1], rotated[2], rotated[3], rotated[4], rotated[5]));
        }

        return shape;
    }

    public static final EnumProperty<Corner> CORNER = EnumProperty.create("corner", Corner.class);
    public static final EnumProperty<Half> HALF = BlockStateProperties.HALF;
    public static final EnumProperty<Quarter> QUARTER = EnumProperty.create("quarter", Quarter.class);
    public static final BooleanProperty STEEP = BooleanProperty.create("steep");
    public static final BooleanProperty VERTICAL = BooleanProperty.create("vertical");
    public static final EnumProperty<Direction.Axis> AXIS = BlockStateProperties.AXIS;
    public static final EnumProperty<Direction> FACING = BlockStateProperties.FACING;
    public static final DirectionProperty HORIZONTAL_FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final IntegerProperty X = IntegerProperty.create("x", 0, 1);
    public static final IntegerProperty Y = IntegerProperty.create("y", 0, 1);
    public static final IntegerProperty Z = IntegerProperty.create("z", 0, 1);
    public static final IntegerProperty LENGTH = IntegerProperty.create("z", 0, 2);

    final List<Property<?>> properties;

    public GummiBlockBase(GummiBlockProperties gummiProperties) {
        super(gummiProperties.properties);
        this.placementType = gummiProperties.placementType;
        this.shape = gummiProperties.shape;
        properties = switch (placementType) {
            case STANDARD -> List.of();
            case EDGE -> shape.canLie() ? List.of(HORIZONTAL_FACING, QUARTER, STEEP) : List.of(HORIZONTAL_FACING, QUARTER);
            case CORNER -> List.of(HALF, CORNER);
            case END -> shape.isTriangular() ? List.of(FACING, QUARTER) : List.of(FACING);
            case PILLAR -> List.of(AXIS);
            case MULTIBLOCK2x1x2 -> List.of(QUARTER, HORIZONTAL_FACING, X, Z);
            case MULTIBLOCK2x2x2 -> List.of(HORIZONTAL_FACING, X, Y, Z);
	        case MULTIBLOCK1x1x2 -> List.of(QUARTER, HORIZONTAL_FACING, VERTICAL, X);
	        case MULTIBLOCK1x1x3 -> List.of(FACING, LENGTH);
        };
        if (gummiProperties.tinted) {
            this.color = gummiProperties.colour;
            this.blocks = gummiProperties.blocks;
        }
        isMultiBlock = gummiProperties.isMultiBlock;

        StateDefinition.Builder<Block, BlockState> builder = new StateDefinition.Builder<>(this);
        this.createBlockStateDefinition(builder);
        this.stateDefinition = builder.create(Block::defaultBlockState, BlockState::new);
        this.registerDefaultState(this.stateDefinition.any().trySetValue(VERTICAL, false));
    }

    @Nullable
    private ResourceLocation statsKey;

    @Nullable
    protected GummiStats stats() {
        if (statsKey == null) {
            ResourceLocation id = BuiltInRegistries.BLOCK.getKey(this);
            String path = id.getPath();

            if (color != null && path.endsWith("_" + color.getName())) {
                path = path.substring(0, path.length() - color.getName().length() - 1);
            }

            statsKey = ResourceLocation.fromNamespaceAndPath(id.getNamespace(), path);
        }

        return GummiStatsLoader.get(statsKey);
    }

    public int getArmour() {
        GummiStats stats = stats();
        return stats != null ? stats.armour() : 0;
    }

    public int getWeight() {
        GummiStats stats = stats();
        return stats != null ? stats.weight() : 0;
    }

    public int getCost() {
        GummiStats stats = stats();
        return stats != null ? stats.cost() : 1;
    }

    public GummiPlacementType getPlacementType() {
        return placementType;
    }

    /** Whether the quarter of the wall aimed at decides how it is placed */
    public boolean isPlacedByQuarter() {
        return placementType == GummiPlacementType.EDGE || placementType == GummiPlacementType.MULTIBLOCK1x1x2 || shape.isTriangular();
    }

    public boolean isTinted() {
        return blocks != null && color != null;
    }

    @Nullable
    public DyeColor getColor() {
        return this.color;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (isTinted() && stack.getItem() instanceof DyeItem dyeItem) {
            DyeColor dyeColor = dyeItem.getDyeColor();
            Block b = blocks.get(dyeColor.getId()).get();
            BlockState newState = b.defaultBlockState();
            //TODO handle multiblocks (need to set all the blocks to change)
            newState = switch (placementType) {
                case STANDARD -> newState;
                case END, EDGE, CORNER -> b.withPropertiesOf(state);
                case PILLAR -> newState.setValue(AXIS, state.getValue(AXIS));
                case MULTIBLOCK2x1x2 -> state;
                case MULTIBLOCK2x2x2 -> state;
                case MULTIBLOCK1x1x2, MULTIBLOCK1x1x3 -> state;
            };
            level.setBlockAndUpdate(pos, newState);
            player.swing(hand);
            if (!player.isCreative()) {
                stack.shrink(1);
            }
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }

    @Override
    public Tab getTab() {
        return Tab.GUMMI;
    }

    public boolean isMultiBlock() {
        return isMultiBlock;
    }

    /** Returns every block position occupied by this multiblock */
    public List<BlockPos> getMultiBlockPositions(BlockPos pos, BlockState state) {
        return switch (placementType) {
            case MULTIBLOCK2x1x2 -> {
                Quarter quarter = state.getValue(QUARTER);
                Direction facing = state.getValue(HORIZONTAL_FACING);
                Direction xDir = state.getValue(X) == 0 ? facing : facing.getOpposite();
                Direction zDir = quarter == Quarter.BOTTOM || quarter == Quarter.TOP
                        ? (state.getValue(Z) == 0 ? facing.getClockWise() : facing.getCounterClockWise())
                        : (state.getValue(Z) == 0 ? Direction.UP : Direction.DOWN);

                if (quarter == Quarter.TOP || quarter == Quarter.RIGHT) {
                    zDir = zDir.getOpposite();
                }

                BlockPos pos1 = pos.relative(xDir);
                BlockPos pos2 = pos.relative(zDir);
                BlockPos pos3 = pos1.relative(zDir);
                yield List.of(pos, pos1, pos2, pos3);
            }
            case MULTIBLOCK2x2x2 -> {
                Direction facing = state.getValue(HORIZONTAL_FACING);
                Direction xDir = state.getValue(X) == 0 ? facing : facing.getOpposite();
                Direction yDir = state.getValue(Y) == 0 ? Direction.UP : Direction.DOWN;
                Direction zDir = state.getValue(Z) == 0 ? facing.getClockWise() : facing.getCounterClockWise();

                BlockPos pos1 = pos.relative(xDir);
                BlockPos pos2 = pos.relative(zDir);
                BlockPos pos3 = pos1.relative(zDir);
                BlockPos pos4 = pos.relative(yDir);
                BlockPos pos5 = pos1.relative(yDir);
                BlockPos pos6 = pos2.relative(yDir);
                BlockPos pos7 = pos3.relative(yDir);
                yield List.of(pos, pos1, pos2, pos3, pos4, pos5, pos6, pos7);
            }
            case MULTIBLOCK1x1x2 -> {
                Direction along = !state.getValue(VERTICAL) ? state.getValue(HORIZONTAL_FACING) : state.getValue(QUARTER) == Quarter.TOP ? Direction.DOWN : Direction.UP;
                Direction otherDirection = state.getValue(X) == 0 ? along : along.getOpposite();
                yield List.of(pos, pos.relative(otherDirection));
            }
            case MULTIBLOCK1x1x3 -> {
                Direction facing = state.getValue(FACING);
                BlockPos origin = pos.relative(facing, -state.getValue(LENGTH));
                yield List.of(origin, origin.relative(facing), origin.relative(facing, 2));
            }
            default -> List.of(pos);
        };
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Level level = context.getLevel();
        Direction direction = context.getClickedFace();
        BlockPos blockpos = context.getClickedPos();
        Direction facing = context.getHorizontalDirection();
        return switch (placementType) {
            case STANDARD -> super.getStateForPlacement(context);
            case EDGE -> {
                BlockState edge = this.defaultBlockState().setValue(HORIZONTAL_FACING, facing).trySetValue(STEEP, !context.isSecondaryUseActive());
                if (direction == Direction.DOWN || direction == Direction.UP) {
                    yield canonical(edge.setValue(QUARTER, direction == Direction.DOWN ? Quarter.TOP : Quarter.BOTTOM));
                } else {
                    Quarter quarter = getQuarter(context);
                    if ((quarter == Quarter.LEFT || quarter == Quarter.RIGHT) && (direction == Direction.WEST || direction == Direction.SOUTH)) {
                        quarter = quarter.opposite();
                    }
                    yield canonical(edge.setValue(QUARTER, quarter));
                }
            }
            case CORNER -> {
                double horizontalClickPos = direction != Direction.EAST && direction != Direction.WEST ? context.getClickLocation().x - (double) blockpos.getX() : context.getClickLocation().z - (double) blockpos.getZ();
                double verticalClickPos = direction == Direction.UP || direction == Direction.DOWN ? context.getClickLocation().z - (double) blockpos.getZ() : context.getClickLocation().y - (double) blockpos.getY();
                Corner corner = getCorner(direction, verticalClickPos, horizontalClickPos);
                Half half = direction == Direction.DOWN || (direction != Direction.UP && verticalClickPos > 0.5) ? Half.TOP : Half.BOTTOM;

                // Every other corner piece is a lump of material, so it wants to sit against whatever it was
                // placed on, and the click picks where that lump goes. The inner corner's feature is a hollow
                // instead: it has to open away from the block behind it, and land on the quarter aimed at
                // rather than the one opposite. Up and down already work out, their half is read off the face.
                if (shape == GummiBlockProperties.Shape.INNER_CORNER && direction.getAxis().isHorizontal()) {
                    corner = direction.getAxis() == Direction.Axis.X ? mirrorX(corner) : mirrorZ(corner);
                    half = half == Half.TOP ? Half.BOTTOM : Half.TOP;
                }

                yield this.defaultBlockState().setValue(CORNER, corner).setValue(HALF, half);
            }
            case END -> {
                Quarter quarter = direction.getAxis().isVertical() ? quarterOf(direction, facing.getOpposite()) : getQuarter(context);
                yield this.defaultBlockState().setValue(FACING, direction).trySetValue(QUARTER, quarter);
            }
            case PILLAR -> this.defaultBlockState().setValue(AXIS, direction.getAxis());
            case MULTIBLOCK2x1x2 -> {
                Direction zDir = direction == Direction.UP || direction == Direction.DOWN ? facing.getClockWise() : Direction.UP;
                if (direction == Direction.DOWN) {
                    zDir = zDir.getOpposite();
                }
                Quarter quarter = Quarter.BOTTOM;
                if (direction == Direction.DOWN) {
                    quarter = Quarter.TOP;
                } else if (direction == Direction.NORTH || direction == Direction.EAST) {
                    quarter = Quarter.RIGHT;
                } else if (direction == Direction.SOUTH || direction == Direction.WEST) {
                    quarter = Quarter.LEFT;
                }
                if ((quarter != Quarter.TOP && quarter != Quarter.BOTTOM) && (facing == Direction.EAST || facing == Direction.SOUTH)) {
                    quarter = quarter.opposite();
                }
                if (quarter == Quarter.RIGHT) {
                    zDir = zDir.getOpposite();
                }
                BlockPos pos1 = blockpos.relative(facing);
                BlockPos pos2 = blockpos.relative(zDir);
                BlockPos pos3 = blockpos.relative(facing).relative(zDir);
                if (level.getBlockState(pos1).getBlock() == Blocks.AIR && level.getBlockState(pos2).getBlock() == Blocks.AIR && level.getBlockState(pos3).getBlock() == Blocks.AIR) {
                    yield defaultBlockState().setValue(HORIZONTAL_FACING, facing).setValue(QUARTER, quarter);
                } else {
                    yield null;
                }
            }
            case MULTIBLOCK2x2x2 -> {
                BlockPos pos1 = blockpos.relative(facing);
                BlockPos pos2 = blockpos.relative(facing.getClockWise());
                BlockPos pos3 = blockpos.relative(facing).relative(facing.getClockWise());
                if (level.getBlockState(pos1).getBlock() == Blocks.AIR && level.getBlockState(pos2).getBlock() == Blocks.AIR && level.getBlockState(pos3).getBlock() == Blocks.AIR && level.getBlockState(pos1.relative(Direction.UP)).getBlock() == Blocks.AIR && level.getBlockState(pos2.relative(Direction.UP)).getBlock() == Blocks.AIR && level.getBlockState(pos3.relative(Direction.UP)).getBlock() == Blocks.AIR) {
                    yield defaultBlockState().setValue(HORIZONTAL_FACING, facing);
                } else {
                    yield null;
                }
            }
            case MULTIBLOCK1x1x2 -> {
                // It lies along the surface: the way the player looks, or towards the side of the wall aimed at
                boolean wall = direction.getAxis().isHorizontal();
                Direction side = wall ? flatSide(direction, getQuarter(context)) : facing;

                if (!level.getBlockState(blockpos.relative(side)).isAir()) {
                    side = side.getOpposite();
                }
                if (!level.getBlockState(blockpos.relative(side)).isAir()) {
                    yield null;
                }
                if (side.getAxis().isVertical()) {
                    yield defaultBlockState().setValue(HORIZONTAL_FACING, direction).setValue(VERTICAL, true).setValue(QUARTER, side == Direction.UP ? Quarter.BOTTOM : Quarter.TOP);
                }

                Quarter quarter = direction == Direction.UP ? Quarter.BOTTOM : direction == Direction.DOWN ? Quarter.TOP : side.getClockWise() == direction ? Quarter.RIGHT : Quarter.LEFT;
                yield defaultBlockState().setValue(HORIZONTAL_FACING, side).setValue(QUARTER, quarter);
            }
            case MULTIBLOCK1x1x3 -> {
                if (level.getBlockState(blockpos.relative(direction)).getBlock() == Blocks.AIR && level.getBlockState(blockpos.relative(direction, 2)).getBlock() == Blocks.AIR) {
                    yield this.defaultBlockState().setValue(FACING, direction);
                } else {
                    yield null;
                }
            }
        };
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        super.onRemove(state, level, pos, newState, movedByPiston);
        if (placementType == GummiPlacementType.MULTIBLOCK2x2x2) {
            if (newState.getBlock() == Blocks.AIR) {
                Direction facing = state.getValue(HORIZONTAL_FACING);
                Direction xDir = state.getValue(X) == 0 ? facing : facing.getOpposite();
                Direction yDir = state.getValue(Y) == 0 ? Direction.UP : Direction.DOWN;
                Direction zDir = state.getValue(Z) == 0 ? facing.getClockWise() : facing.getCounterClockWise();
                BlockPos pos1 = pos.relative(xDir);
                BlockPos pos2 = pos.relative(zDir);
                BlockPos pos3 = pos.relative(xDir).relative(zDir);
                if (level.getBlockState(pos1).getBlock() instanceof GummiBlockBase) {
                    level.setBlock(pos1, Blocks.AIR.defaultBlockState(), 3);
                }
                if (level.getBlockState(pos2).getBlock() instanceof GummiBlockBase) {
                    level.setBlock(pos2, Blocks.AIR.defaultBlockState(), 3);
                }
                if (level.getBlockState(pos3).getBlock() instanceof GummiBlockBase) {
                    level.setBlock(pos3, Blocks.AIR.defaultBlockState(), 3);
                }
                if (level.getBlockState(pos1.relative(yDir)).getBlock() instanceof GummiBlockBase) {
                    level.setBlock(pos1.relative(yDir), Blocks.AIR.defaultBlockState(), 3);
                }
                if (level.getBlockState(pos2.relative(yDir)).getBlock() instanceof GummiBlockBase) {
                    level.setBlock(pos2.relative(yDir), Blocks.AIR.defaultBlockState(), 3);
                }
                if (level.getBlockState(pos3.relative(yDir)).getBlock() instanceof GummiBlockBase) {
                    level.setBlock(pos3.relative(yDir), Blocks.AIR.defaultBlockState(), 3);
                }
            }
        } else if (placementType == GummiPlacementType.MULTIBLOCK2x1x2) {
            if (newState.getBlock() == Blocks.AIR) {
                Quarter quarter = state.getValue(QUARTER);
                Direction facing = state.getValue(HORIZONTAL_FACING);
                Direction xDir = state.getValue(X) == 0 ? facing : facing.getOpposite();
                Direction zDir = quarter == Quarter.BOTTOM || quarter == Quarter.TOP ? state.getValue(Z) == 0 ? facing.getClockWise() : facing.getCounterClockWise() : state.getValue(Z) == 0 ? Direction.UP : Direction.DOWN;
                if (quarter == Quarter.TOP || quarter == Quarter.RIGHT) {
                    zDir = zDir.getOpposite();
                }
                BlockPos pos1 = pos.relative(xDir);
                BlockPos pos2 = pos.relative(zDir);
                BlockPos pos3 = pos.relative(xDir).relative(zDir);
                if (level.getBlockState(pos1).getBlock() instanceof GummiBlockBase) {
                    level.setBlock(pos1, Blocks.AIR.defaultBlockState(), 3);
                }
                if (level.getBlockState(pos2).getBlock() instanceof GummiBlockBase) {
                    level.setBlock(pos2, Blocks.AIR.defaultBlockState(), 3);
                }
                if (level.getBlockState(pos3).getBlock() instanceof GummiBlockBase) {
                    level.setBlock(pos3, Blocks.AIR.defaultBlockState(), 3);
                }
            }
        } else if (placementType == GummiPlacementType.MULTIBLOCK1x1x2) {
            if (newState.getBlock() == Blocks.AIR) {
                BlockPos otherPos = getMultiBlockPositions(pos, state).get(1);

                if (level.getBlockState(otherPos) == state.cycle(X)) {
                    level.setBlock(otherPos, Blocks.AIR.defaultBlockState(), 3);
                }
            }
        } else if (placementType == GummiPlacementType.MULTIBLOCK1x1x3) {
            if (newState.getBlock() == Blocks.AIR) {
                Direction facing = state.getValue(FACING);

                for (BlockPos part : getMultiBlockPositions(pos, state)) {
                    BlockState other = level.getBlockState(part);

                    if (!part.equals(pos) && other.getBlock() == this && other.getValue(FACING) == facing) {
                        level.setBlock(part, Blocks.AIR.defaultBlockState(), 3);
                    }
                }
            }
        }
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        if (placementType == GummiPlacementType.MULTIBLOCK2x1x2) {
            Quarter quarter = state.getValue(QUARTER);
            Direction facing = state.getValue(HORIZONTAL_FACING);
            Direction zDir = quarter == Quarter.BOTTOM || quarter == Quarter.TOP ? facing.getClockWise() : quarter == Quarter.RIGHT ? Direction.DOWN : Direction.UP;
            if (quarter == Quarter.TOP) {
                zDir = zDir.getOpposite();
            }
            BlockPos pos1 = pos.relative(facing);
            BlockPos pos2 = pos.relative(zDir);
            BlockPos pos3 = pos.relative(facing).relative(zDir);
            if (level.getBlockState(pos1).getBlock() == Blocks.AIR && level.getBlockState(pos2).getBlock() == Blocks.AIR && level.getBlockState(pos3).getBlock() == Blocks.AIR) {
                super.setPlacedBy(level, pos, state, placer, stack);
                level.setBlock(pos1, state.setValue(X, 1), 3);
                level.setBlock(pos2, state.setValue(Z, 1), 3);
                level.setBlock(pos3, state.setValue(X, 1).setValue(Z, 1), 3);
            }
        } else if (placementType == GummiPlacementType.MULTIBLOCK2x2x2) {
            Direction facing = state.getValue(HORIZONTAL_FACING);
            BlockPos pos1 = pos.relative(facing);
            BlockPos pos2 = pos.relative(facing.getClockWise());
            BlockPos pos3 = pos.relative(facing).relative(facing.getClockWise());
            if (level.getBlockState(pos1).getBlock() == Blocks.AIR && level.getBlockState(pos2).getBlock() == Blocks.AIR && level.getBlockState(pos3).getBlock() == Blocks.AIR) {
                super.setPlacedBy(level, pos, state, placer, stack);
                level.setBlock(pos1, state.setValue(X, 1), 3);
                level.setBlock(pos2, state.setValue(Z, 1), 3);
                level.setBlock(pos3, state.setValue(X, 1).setValue(Z, 1), 3);
                level.setBlock(pos.relative(Direction.UP), state.setValue(Y, 1), 3);
                level.setBlock(pos1.relative(Direction.UP), state.setValue(X, 1).setValue(Y, 1), 3);
                level.setBlock(pos2.relative(Direction.UP), state.setValue(Z, 1).setValue(Y, 1), 3);
                level.setBlock(pos3.relative(Direction.UP), state.setValue(X, 1).setValue(Z, 1).setValue(Y, 1), 3);
            }
        } else if (placementType == GummiPlacementType.MULTIBLOCK1x1x2) {
            BlockPos pos1 = getMultiBlockPositions(pos, state).get(1);

            if (level.getBlockState(pos1).getBlock() == Blocks.AIR) {
                super.setPlacedBy(level, pos, state, placer, stack);
                level.setBlock(pos1, state.setValue(X, 1), 3);
            }
        } else if (placementType == GummiPlacementType.MULTIBLOCK1x1x3) {
            Direction facing = state.getValue(FACING);
            BlockPos pos1 = pos.relative(facing);
            BlockPos pos2 = pos.relative(facing, 2);

            if (level.getBlockState(pos1).getBlock() == Blocks.AIR && level.getBlockState(pos2).getBlock() == Blocks.AIR) {
                super.setPlacedBy(level, pos, state, placer, stack);
                level.setBlock(pos1, state.setValue(LENGTH, 1), 3);
                level.setBlock(pos2, state.setValue(LENGTH, 2), 3);
            }
        } else {
            super.setPlacedBy(level, pos, state, placer, stack);
        }
    }

    private Quarter getQuarter(BlockPlaceContext context) {
        Direction direction = context.getClickedFace();
        BlockPos blockpos = context.getClickedPos();
        double horizontalClickPos = direction != Direction.EAST && direction != Direction.WEST ? context.getClickLocation().x - (double) blockpos.getX() : context.getClickLocation().z - (double) blockpos.getZ();
        double verticalClickPos = context.getClickLocation().y - (double) blockpos.getY();
        if (verticalClickPos <= 0.5 && horizontalClickPos <= 0.5) {
            return verticalClickPos < horizontalClickPos ? Quarter.BOTTOM : Quarter.LEFT;
        } else if (verticalClickPos <= 0.5 && horizontalClickPos > 0.5) {
            return verticalClickPos < 1 - horizontalClickPos ? Quarter.BOTTOM : Quarter.RIGHT;
        } else if (verticalClickPos > 0.5 && horizontalClickPos <= 0.5) {
            return 1 - verticalClickPos < horizontalClickPos ? Quarter.TOP : Quarter.LEFT;
        } else {
            return verticalClickPos > horizontalClickPos ? Quarter.TOP : Quarter.RIGHT;
        }
    }

    /** Corners run anticlockwise from x0 z0, so mirroring one across an axis swaps it with its neighbour */
    private static Corner mirrorX(Corner corner) {
        return switch (corner) {
            case CORNER1 -> Corner.CORNER2;
            case CORNER2 -> Corner.CORNER1;
            case CORNER3 -> Corner.CORNER4;
            case CORNER4 -> Corner.CORNER3;
        };
    }

    private static Corner mirrorZ(Corner corner) {
        return switch (corner) {
            case CORNER1 -> Corner.CORNER4;
            case CORNER2 -> Corner.CORNER3;
            case CORNER3 -> Corner.CORNER2;
            case CORNER4 -> Corner.CORNER1;
        };
    }

    private static Corner getCorner(Direction direction, double verticalClickPos, double horizontalClickPos) {
        boolean bottom = verticalClickPos < 0.5;
        boolean left = horizontalClickPos < 0.5;
        if (direction == Direction.UP || direction == Direction.DOWN) {
            if (bottom) {
                return left ? Corner.CORNER1 : Corner.CORNER2;
            } else {
                return left ? Corner.CORNER4 : Corner.CORNER3;
            }
        } else {
            return switch (direction) {
                case NORTH -> left ? Corner.CORNER4 : Corner.CORNER3;
                case SOUTH -> left ? Corner.CORNER1 : Corner.CORNER2;
                case WEST -> left ? Corner.CORNER2 : Corner.CORNER3;
                case EAST -> left ? Corner.CORNER1 : Corner.CORNER4;
                default -> Corner.CORNER1;
            };
        }
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        if (placementType == GummiPlacementType.MULTIBLOCK2x1x2) {
            if (state.getValue(X) == 0 && state.getValue(Z) == 0) {
                return RenderShape.MODEL;
            } else {
                return RenderShape.INVISIBLE;
            }
        } else if (placementType == GummiPlacementType.MULTIBLOCK2x2x2) {
            if (state.getValue(X) == 0 && state.getValue(Y) == 0 && state.getValue(Z) == 0) {
                return RenderShape.MODEL;
            } else {
                return RenderShape.INVISIBLE;
            }
        } else if (placementType == GummiPlacementType.MULTIBLOCK1x1x2) {
            if (state.getValue(X) == 0) {
                return RenderShape.MODEL;
            } else {
                return RenderShape.INVISIBLE;
            }
        } else if (placementType == GummiPlacementType.MULTIBLOCK1x1x3) {
            return state.getValue(LENGTH) == 0 ? RenderShape.MODEL : RenderShape.INVISIBLE;
        }

        return super.getRenderShape(state);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        if (properties != null) {
            properties.forEach(builder::add);
        }
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        switch (placementType) {
            case CORNER -> {
                return switch (rotation) {
                    case NONE -> state;
                    case CLOCKWISE_90 -> state.setValue(CORNER, state.getValue(CORNER).next());
                    case CLOCKWISE_180 -> state.setValue(CORNER, state.getValue(CORNER).opposite());
                    case COUNTERCLOCKWISE_90 -> state.setValue(CORNER, state.getValue(CORNER).prev());
                };
            }
            case END -> {
                return turnEnd(state, rotation::rotate);
            }
            case PILLAR -> {
                return rotatePillar(state, rotation);
            }
            case MULTIBLOCK1x1x2 -> {
                return state.setValue(HORIZONTAL_FACING, rotation.rotate(state.getValue(HORIZONTAL_FACING)));
            }
            case MULTIBLOCK1x1x3 -> {
                return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
            }
        }
        return super.rotate(state, rotation);
    }

    private static BlockState turnEnd(BlockState state, UnaryOperator<Direction> turn) {
        Direction facing = turn.apply(state.getValue(FACING));

        if (!state.hasProperty(QUARTER)) {
            return state.setValue(FACING, facing);
        }

        Direction flatSide = turn.apply(flatSide(state.getValue(FACING), state.getValue(QUARTER)));
        return state.setValue(FACING, facing).setValue(QUARTER, quarterOf(facing, flatSide));
    }

    /** Where the flat side of a triangular pyramid is, the corner opposite to it points the other way */
    public static Direction flatSide(Direction facing, Quarter quarter) {
        return switch (quarter) {
            case TOP -> facing.getAxis().isVertical() ? Direction.NORTH : Direction.UP;
            case BOTTOM -> facing.getAxis().isVertical() ? Direction.SOUTH : Direction.DOWN;
            case LEFT -> facing.getAxis() == Direction.Axis.X ? Direction.NORTH : Direction.WEST;
            case RIGHT -> facing.getAxis() == Direction.Axis.X ? Direction.SOUTH : Direction.EAST;
        };
    }

    private static Quarter quarterOf(Direction facing, Direction flatSide) {
        return Arrays.stream(Quarter.values()).filter(quarter -> flatSide(facing, quarter) == flatSide).findFirst().orElseThrow();
    }

    private static BlockState rotatePillar(BlockState state, Rotation rotation) {
        switch (rotation) {
            case COUNTERCLOCKWISE_90:
            case CLOCKWISE_90:
                switch (state.getValue(AXIS)) {
                    case X -> {
                        return state.setValue(AXIS, Direction.Axis.Z);
                    }
                    case Z -> {
                        return state.setValue(AXIS, Direction.Axis.X);
                    }
                    default -> {
                        return state;
                    }
                }
            default:
                return state;
        }
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        if (placementType == GummiPlacementType.END) {
            return turnEnd(state, mirror::mirror);
        }
        if (placementType == GummiPlacementType.MULTIBLOCK1x1x2) {
            Quarter quarter = state.getValue(QUARTER);
            boolean wall = quarter == Quarter.LEFT || quarter == Quarter.RIGHT;
            return state.setValue(HORIZONTAL_FACING, mirror.mirror(state.getValue(HORIZONTAL_FACING))).setValue(QUARTER, wall && mirror != Mirror.NONE ? quarter.opposite() : quarter);
        }
        if (placementType == GummiPlacementType.MULTIBLOCK1x1x3) {
            return state.setValue(FACING, mirror.mirror(state.getValue(FACING)));
        }
        return super.mirror(state, mirror);
    }

    protected void appendStats(List<Component> tooltip) {
    }

    protected static Component stat(String name, Object value) {
        return Component.translatable("kingdomkeys.gummi.block.stat." + name, value).withStyle(ChatFormatting.GRAY);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.add(stat("cost", getCost()));
        tooltipComponents.add(stat("armor", getArmour()));
        appendStats(tooltipComponents);

        if (placementType == GummiPlacementType.MULTIBLOCK2x1x2 || placementType == GummiPlacementType.MULTIBLOCK2x2x2 || placementType == GummiPlacementType.MULTIBLOCK1x1x2 || placementType == GummiPlacementType.MULTIBLOCK1x1x3) {
            if (placementType == GummiPlacementType.MULTIBLOCK1x1x3) {
                tooltipComponents.add(Component.translatable("kingdomkeys.gummi.block.shape_size_1x1x3").withStyle(ChatFormatting.GRAY));
            } else if (placementType == GummiPlacementType.MULTIBLOCK2x1x2) {
                tooltipComponents.add(Component.translatable("kingdomkeys.gummi.block.shape_size_2x1x2").withStyle(ChatFormatting.GRAY));
            } else if(placementType == GummiPlacementType.MULTIBLOCK1x1x2){
                tooltipComponents.add(Component.translatable("kingdomkeys.gummi.block.shape_size_1x1x2").withStyle(ChatFormatting.GRAY));
            } else {
                tooltipComponents.add(Component.translatable("kingdomkeys.gummi.block.shape_size_2x2x2").withStyle(ChatFormatting.GRAY));
            }
            if (placementType != GummiPlacementType.MULTIBLOCK1x1x2) {
                tooltipComponents.add(Component.translatable("kingdomkeys.gummi.block.place_corner").withStyle(ChatFormatting.GRAY));
            }
        }
        if (shape.canLie()) {
            tooltipComponents.add(Component.translatable("kingdomkeys.gummi.block.sneak_lying").withStyle(ChatFormatting.GRAY));
        }
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
