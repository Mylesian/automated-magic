package io.github.mylesian.automatedmagic.common.datagen.providers;

import com.simibubi.create.api.data.recipe.ProcessingRecipeGen;
import io.github.mylesian.automatedmagic.common.datagen.providers.processing.ModFillingRecipeGen;
import io.github.mylesian.automatedmagic.common.datagen.providers.processing.ModMixingRecipeGen;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import org.jetbrains.annotations.NotNull;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    static final List<ProcessingRecipeGen<?, ?, ?>> GENERATORS = new ArrayList<>();

    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override @ParametersAreNonnullByDefault
    protected void buildRecipes(RecipeOutput recipeOutput) {

    }

    public static void addProcessing(DataGenerator gen, PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries){
        GENERATORS.add(new ModMixingRecipeGen(packOutput, registries));
        GENERATORS.add(new ModFillingRecipeGen(packOutput, registries));

        gen.addProvider(true, new DataProvider() {
            @Override @NotNull @ParametersAreNonnullByDefault
            public CompletableFuture<?> run(CachedOutput output) {
                return CompletableFuture.allOf(GENERATORS.stream()
                        .map(gen -> gen.run(output))
                        .toArray(CompletableFuture[]::new));
            }

            @Override @NotNull
            public String getName() {
                return "Automated Magic Processing Recipes";
            }
        });
    }
}
