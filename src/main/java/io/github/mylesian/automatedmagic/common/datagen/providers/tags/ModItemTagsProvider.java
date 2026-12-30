package io.github.mylesian.automatedmagic.common.datagen.providers.tags;

import com.simibubi.create.AllBlocks;
import io.github.mylesian.automatedmagic.common.AutomatedMagic;
import io.github.mylesian.automatedmagic.common.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                               CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, AutomatedMagic.MOD_ID, existingFileHelper);
    }

    @Override @ParametersAreNonnullByDefault
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.MACHINA_FOCUS)
                .add(AllBlocks.COGWHEEL.asItem());
    }
}
