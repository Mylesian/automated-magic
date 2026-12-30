package io.github.mylesian.automatedmagic.common.registries;

import io.github.mylesian.automatedmagic.common.AutomatedMagic;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AutomatedMagic.MOD_ID);

    @SuppressWarnings("unused")
    public static final Supplier<CreativeModeTab> AUTOMATED_MAGIC_TAB = CREATIVE_TABS.register("automated_magic_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(Items.MACHINA_COMPONENT))
                    .title(Component.translatable("creativetab.automatedmagic.base"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(Items.MACHINA_COMPONENT.get());
                        output.accept(Items.ARCANE_FLUID_BUCKET.get());
                    })
                    .build());

    public static void register(IEventBus bus){
        CREATIVE_TABS.register(bus);
    }
}
