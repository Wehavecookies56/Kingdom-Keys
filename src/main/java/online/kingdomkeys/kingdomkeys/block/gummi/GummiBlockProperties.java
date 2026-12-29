package online.kingdomkeys.kingdomkeys.block.gummi;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;

import java.util.List;
import java.util.function.Supplier;

public class GummiBlockProperties {

    BlockBehaviour.Properties properties = BlockBehaviour.Properties.of().noOcclusion().strength(0.1F, 10.0F);
    boolean tinted;
    DyeColor colour;
    GummiPlacementType placementType = GummiPlacementType.STANDARD;
    Shape shape = Shape.CUBE;
    boolean isMultiBlock;
    List<Supplier<Block>> blocks;

    /**
     * What the block actually looks like, which is not the same question as how it is placed: wedges, pies
     * and weapons all place on an EDGE but occupy very different space. Only shapes with a hitbox of their
     * own are listed; everything else fills its block.
     */
    public enum Shape {
        CUBE,
        WEDGE,
        PIE,
        SLAB,
        PYRAMID,
        ROUND_CORNER,
        INNER_CORNER,
        SQUARE_PYRAMID,
        SQUARE_PYRAMID_BASE,
        SQUARE_PYRAMID_TIP,
        TRIANGULAR_PYRAMID,
        TRIANGULAR_PYRAMID_BASE,
        TRIANGULAR_PYRAMID_TIP,
        STEEP_WEDGE_BASE,
        STEEP_WEDGE_TIP,
        AERO_WEDGE,
        AERO_PLATE;

        /** Not the same shape once laid on its back, so an edge placement needs to tell both ways apart */
        public boolean canLie() {
            return this == STEEP_WEDGE_BASE || this == STEEP_WEDGE_TIP;
        }

        /** Not the same seen from its four sides, so a face placement needs to know which way it is turned */
        public boolean isTriangular() {
            return this == TRIANGULAR_PYRAMID || this == TRIANGULAR_PYRAMID_BASE || this == TRIANGULAR_PYRAMID_TIP;
        }
    }

    private GummiBlockProperties() {
    }

    public static GummiBlockProperties of() {
        return new GummiBlockProperties();
    }

    public GummiBlockProperties setProperties(BlockBehaviour.Properties properties) {
        this.properties = properties;
        return this;
    }

    public GummiBlockProperties withColour(DyeColor colour, List<Supplier<Block>> blocks) {
        this.colour = colour;
        this.tinted = true;
        this.blocks = blocks;
        return this;
    }

    public GummiBlockProperties withShape(Shape shape) {
        this.shape = shape;
        return this;
    }

    public GummiBlockProperties withPlacement(GummiPlacementType placementType) {
        this.placementType = placementType;
        if (placementType == GummiPlacementType.MULTIBLOCK2x2x2 || placementType == GummiPlacementType.MULTIBLOCK2x1x2 || placementType == GummiPlacementType.MULTIBLOCK1x1x2 || placementType == GummiPlacementType.MULTIBLOCK1x1x3) {
            this.properties = properties.pushReaction(PushReaction.IGNORE);
            this.isMultiBlock = true;
        }
        return this;
    }
}
