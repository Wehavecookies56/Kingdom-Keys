package online.kingdomkeys.kingdomkeys.fluid;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.WaterFluid;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.fluids.FluidType;
import online.kingdomkeys.kingdomkeys.block.ModBlocks;
import online.kingdomkeys.kingdomkeys.item.ModItems;

/** Spreads like water, but its current goes from the bottom to the source */
public class RisingWaterFluid extends WaterFluid {

	private final boolean source;

	public RisingWaterFluid(boolean source) {
		this.source = source;
	}

	// Sharing the type of vanilla water keeps its tint, fog, overlay, swimming and drowning
	@Override
	public FluidType getFluidType() {
		return NeoForgeMod.WATER_TYPE.value();
	}

	@Override
	public Fluid getFlowing() {
		return ModFluids.flowingRisingWater.get();
	}

	@Override
	public Fluid getSource() {
		return ModFluids.risingWater.get();
	}

	@Override
	public Item getBucket() {
		return ModItems.risingWaterBucket.get();
	}

	@Override
	public BlockState createLegacyBlock(FluidState state) {
		return ModBlocks.risingWater.get().defaultBlockState().setValue(LiquidBlock.LEVEL, getLegacyLevel(state));
	}

	@Override
	public boolean isSame(Fluid fluid) {
		return fluid instanceof RisingWaterFluid;
	}

	// Entities get here with the Level and are pushed backwards. Chunk rendering doesn't, and its texture is already mirrored
	@Override
	public Vec3 getFlow(BlockGetter level, BlockPos pos, FluidState state) {
		Vec3 flow = super.getFlow(level, pos, state);
		return level instanceof Level ? flow.reverse() : flow;
	}

	@Override
	protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
		super.createFluidStateDefinition(builder);
		builder.add(LEVEL);
	}

	@Override
	public int getAmount(FluidState state) {
		return source ? 8 : state.getValue(LEVEL);
	}

	@Override
	public boolean isSource(FluidState state) {
		return source;
	}
}
