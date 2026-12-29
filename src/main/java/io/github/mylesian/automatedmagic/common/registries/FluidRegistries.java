package io.github.mylesian.automatedmagic.common.registries;

import io.github.mylesian.automatedmagic.common.AutomatedMagic;
import io.github.mylesian.automatedmagic.common.fluids.ArcaneFluid;
import io.github.mylesian.automatedmagic.common.fluids.ArcaneFluidType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class FluidRegistries {
    public static DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, AutomatedMagic.MOD_ID);
    public static DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(BuiltInRegistries.FLUID, AutomatedMagic.MOD_ID);

    public static DeferredHolder<FluidType, ArcaneFluidType> ARCANE_FLUID_TYPE =
            FLUID_TYPES.register("arcane_fluid", ArcaneFluidType::new);

    public static DeferredHolder<Fluid, BaseFlowingFluid.Source> ARCANE_FLUID =
            FLUIDS.register("arcane_fluid", () -> ArcaneFluid.SOURCE);
    public static DeferredHolder<Fluid, BaseFlowingFluid.Flowing> ARCANE_FLUID_FLOWING =
            FLUIDS.register("flowing_arcane_fluid", () -> ArcaneFluid.FLOWING);

    public static void register(IEventBus bus){
        FLUID_TYPES.register(bus);
        FLUIDS.register(bus);
    }
}
