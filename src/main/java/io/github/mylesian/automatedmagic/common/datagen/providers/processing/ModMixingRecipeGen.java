package io.github.mylesian.automatedmagic.common.datagen.providers.processing;

import com.simibubi.create.api.data.recipe.MixingRecipeGen;
import com.simibubi.create.content.processing.recipe.HeatCondition;
import io.github.mylesian.automatedmagic.common.AutomatedMagic;
import io.github.mylesian.automatedmagic.common.registries.FluidRegistries;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;

import java.util.concurrent.CompletableFuture;

public class ModMixingRecipeGen extends MixingRecipeGen {
@SuppressWarnings("unused")
    GeneratedRecipe

    ARCANE_FLUID = create("arcane_fluid", b -> b.require(ItemRegistry.ARCANE_ESSENCE.get())
            .output(FluidRegistries.ARCANE_FLUID.get(), 50)
            .requiresHeat(HeatCondition.HEATED));

    public ModMixingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, AutomatedMagic.MOD_ID);
    }
}
