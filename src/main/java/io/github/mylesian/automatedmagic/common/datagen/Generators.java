package io.github.mylesian.automatedmagic.common.datagen;

import io.github.mylesian.automatedmagic.common.AutomatedMagic;
import io.github.mylesian.automatedmagic.common.datagen.providers.ModItemModelProvider;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = AutomatedMagic.MOD_ID)
@SuppressWarnings("unused")
public class Generators {
    @SubscribeEvent
    @SuppressWarnings("unused")
    public static void gatherData(GatherDataEvent event){
        PackOutput packOutput = event.getGenerator().getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();

        event.addProvider(new ModItemModelProvider(packOutput, existingFileHelper));
    }
}
