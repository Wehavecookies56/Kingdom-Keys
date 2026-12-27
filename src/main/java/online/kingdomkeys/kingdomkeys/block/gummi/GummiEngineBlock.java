package online.kingdomkeys.kingdomkeys.block.gummi;

import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class GummiEngineBlock extends GummiBlockBase {

    /** The hotter it burns, the closer to violet: small engines stay at a reddish orange */
    public enum FlameColours {
        WARM(0xFFF0D2, 0xFF6440, 0xFF2814),
        HOT(0xFFEBFF, 0xEB5AFF, 0x5A50FF);

        public final int core, body, halo;

        FlameColours(int core, int body, int halo) {
            this.core = core;
            this.body = body;
            this.halo = halo;
        }
    }

    /**
     * How its flame looks
     * @param depth Where it starts, from the centre of the block at the nozzle towards the opening: the lower, the deeper inside
     * @param radius How wide it gets, in blocks
     */
    public record Flame(double depth, float radius, FlameColours colours) {}

    private final Flame flame;

    public GummiEngineBlock(GummiBlockProperties gummiProperties, Flame flame) {
        super(gummiProperties);
        this.flame = flame;
    }

    public Flame getFlame() {
        return flame;
    }

    /** Where its flame comes out, which pushes the ship the other way */
    public Direction getFlameDirection(BlockState state) {
        return getPlacementType() == GummiPlacementType.MULTIBLOCK2x2x2 ? state.getValue(HORIZONTAL_FACING).getOpposite() : state.getValue(FACING);
    }

    @Override
    protected void appendStats(List<Component> tooltip) {
        tooltip.add(stat("top_speed", getTopSpeed()));
        tooltip.add(stat("low_speed", getLowSpeed()));
        tooltip.add(stat("horsepower", getHorsepower()));
    }

    public int getTopSpeed() {
        GummiStats stats = stats();
        return stats != null ? stats.topSpeed() : 0;
    }

    public int getLowSpeed() {
        GummiStats stats = stats();
        return stats != null ? stats.lowSpeed() : 0;
    }

    public int getHorsepower() {
        GummiStats stats = stats();
        return stats != null ? stats.horsepower() : 0;
    }
}
