package io.github.mylesian.automatedmagic.common.datagen.providers.processing;

import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.FillingRecipeGen;
import io.github.mylesian.automatedmagic.common.AutomatedMagic;
import io.github.mylesian.automatedmagic.common.registries.FluidRegistries;
import io.github.mylesian.automatedmagic.common.registries.ItemRegistries;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;

import java.util.concurrent.CompletableFuture;

public class ModFillingRecipeGen extends FillingRecipeGen {
    @SuppressWarnings("unused")
    GeneratedRecipe

    MACHINA_COMPONENT = create("machina_component", b -> b.require(AllItems.PRECISION_MECHANISM)
            .require(FluidRegistries.ARCANE_FLUID.get(), 250)
            .output(ItemRegistries.MACHINA_COMPONENT.get()));

    public ModFillingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, AutomatedMagic.MOD_ID);
    }
}
