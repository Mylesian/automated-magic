package io.github.mylesian.automatedmagic.common.util;

import io.github.mylesian.automatedmagic.common.AutomatedMagic;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModTags {
    public static final TagKey<Item> MACHINA_FOCUS = ItemTags.create(ResourceLocation.fromNamespaceAndPath(AutomatedMagic.MOD_ID, "machina_focus"));
}
