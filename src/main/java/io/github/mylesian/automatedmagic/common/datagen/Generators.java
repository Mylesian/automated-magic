package io.github.mylesian.automatedmagic.common.datagen;

import io.github.mylesian.automatedmagic.common.AutomatedMagic;
import io.github.mylesian.automatedmagic.common.datagen.providers.ModItemModelProvider;
import io.github.mylesian.automatedmagic.common.datagen.providers.tags.ModBlockTagsProvider;
import io.github.mylesian.automatedmagic.common.datagen.providers.tags.ModItemTagsProvider;
import io.github.mylesian.automatedmagic.common.datagen.providers.ModRecipeProvider;
import io.github.mylesian.automatedmagic.common.datagen.providers.RegistryDataGenerator;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = AutomatedMagic.MOD_ID)
@SuppressWarnings("unused")
public class Generators {
    @SubscribeEvent
    @SuppressWarnings("unused")
    public static void gatherData(GatherDataEvent event){
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = event.getGenerator().getPackOutput();
        CompletableFuture<HolderLookup.Provider> provider = event.getLookupProvider();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();

        DatapackBuiltinEntriesProvider datapackProvider = new RegistryDataGenerator(packOutput, provider);
        CompletableFuture<HolderLookup.Provider> lookupProvider = datapackProvider.getRegistryProvider();

        BlockTagsProvider blockTagsProvider = new ModBlockTagsProvider(packOutput, lookupProvider, existingFileHelper);

        event.addProvider(datapackProvider);
        event.addProvider(new ModItemModelProvider(packOutput, existingFileHelper));
        event.addProvider(blockTagsProvider);
        event.addProvider(new ModItemTagsProvider(packOutput, lookupProvider, blockTagsProvider.contentsGetter(), existingFileHelper));

        if (event.includeServer()){
            ModRecipeProvider.addProcessing(generator, packOutput, lookupProvider);
        }
    }
}
