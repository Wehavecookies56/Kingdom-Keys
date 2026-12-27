package online.kingdomkeys.kingdomkeys.fluid;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.registries.DeferredRegister;
import online.kingdomkeys.kingdomkeys.KingdomKeys;

import java.util.function.Supplier;

public class ModFluids {

	public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, KingdomKeys.MODID);

	public static final Supplier<RisingWaterFluid>
			risingWater = FLUIDS.register("rising_water", () -> new RisingWaterFluid(true)),
			flowingRisingWater = FLUIDS.register("flowing_rising_water", () -> new RisingWaterFluid(false));
}
