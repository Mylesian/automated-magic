package io.github.mylesian.automatedmagic.common.datagen.providers.tags;

import io.github.mylesian.automatedmagic.common.AutomatedMagic;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {

    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, AutomatedMagic.MOD_ID, existingFileHelper);
    }

    @Override @ParametersAreNonnullByDefault
    protected void addTags(HolderLookup.Provider provider) {

    }
}
