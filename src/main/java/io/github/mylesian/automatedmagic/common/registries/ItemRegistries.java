package io.github.mylesian.automatedmagic.common.registries;

import io.github.mylesian.automatedmagic.common.AutomatedMagic;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ItemRegistries {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.createItems(AutomatedMagic.MOD_ID);

    public static DeferredHolder<Item, BucketItem> ARCANE_FLUID_BUCKET = ITEMS.register("arcane_fluid_bucket",
            () -> new BucketItem(FluidRegistries.ARCANE_FLUID.get(), new Item.Properties()));
    public static DeferredHolder<Item, Item> MACHINA_COMPONENT = ITEMS.register("machina_component",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus bus){
        ITEMS.register(bus);
    }
}
