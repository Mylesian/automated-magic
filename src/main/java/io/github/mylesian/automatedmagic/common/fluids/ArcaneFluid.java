package io.github.mylesian.automatedmagic.common.fluids;

import io.github.mylesian.automatedmagic.common.registries.BlockRegistries;
import io.github.mylesian.automatedmagic.common.registries.FluidRegistries;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;

public class ArcaneFluid {
    public static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(
            FluidRegistries.ARCANE_FLUID_TYPE,
            FluidRegistries.ARCANE_FLUID,
            FluidRegistries.ARCANE_FLUID_FLOWING
    )
            .block(BlockRegistries.ARCANE_FLUID_BLOCK);

    public static BaseFlowingFluid.Flowing FLOWING = new BaseFlowingFluid.Flowing(PROPERTIES);
    public static BaseFlowingFluid.Source SOURCE= new BaseFlowingFluid.Source(PROPERTIES);
}
