package io.github.mylesian.automatedmagic.common.registries;

import io.github.mylesian.automatedmagic.common.AutomatedMagic;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BlockRegistries {
    public static final DeferredRegister.Blocks FLUID_BLOCKS = DeferredRegister.createBlocks(AutomatedMagic.MOD_ID);

    public static final DeferredHolder<Block, LiquidBlock> ARCANE_FLUID_BLOCK = FLUID_BLOCKS.register(
            "arcane_fluid_block",
            () -> new LiquidBlock(
                    FluidRegistries.ARCANE_FLUID.get(),
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.NONE)
                            .replaceable()
                            .noCollission()
                            .strength(100f)
                            .lightLevel(state -> 3)
                            .pushReaction(PushReaction.DESTROY)
                            .noLootTable()
                            .liquid()
            )
    );

    public static final DeferredRegister.Blocks SOLID_BLOCKS = DeferredRegister.createBlocks(AutomatedMagic.MOD_ID);

    public static void register(IEventBus bus){
        SOLID_BLOCKS.register(bus);
        FLUID_BLOCKS.register(bus);
    }
}
