package io.github.mylesian.automatedmagic.common.datagen;

import io.github.mylesian.automatedmagic.common.AutomatedMagic;
import io.github.mylesian.automatedmagic.common.datagen.providers.ModItemModelProvider;
import io.github.mylesian.automatedmagic.common.datagen.providers.ModRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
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
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();

        event.addProvider(new ModItemModelProvider(packOutput, existingFileHelper));

        if (event.includeServer()){
            ModRecipeProvider.addProcessing(generator, packOutput, lookupProvider);
        }
    }
}
