package io.github.mylesian.automatedmagic.common.datagen.providers;

import io.github.mylesian.automatedmagic.common.AutomatedMagic;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, AutomatedMagic.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {

    }
}
