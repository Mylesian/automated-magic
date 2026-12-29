package io.github.mylesian.automatedmagic.common.registries;

import io.github.mylesian.automatedmagic.common.AutomatedMagic;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ItemRegistries {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.createItems(AutomatedMagic.MOD_ID);

    DeferredHolder<Item, BucketItem> ARCANE_FLUID_BUCKET = ITEMS.register("arcane_fluid_bucket",
            () -> new BucketItem(FluidRegistries.ARCANE_FLUID.get(), new Item.Properties()));
}
