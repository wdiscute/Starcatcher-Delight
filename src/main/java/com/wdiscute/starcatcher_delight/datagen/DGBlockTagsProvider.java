package com.wdiscute.starcatcher_delight.datagen;

import com.wdiscute.starcatcher_delight.StarcatcherDelight;
import com.wdiscute.starcatcher_delight.registry.SDTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class DGBlockTagsProvider extends BlockTagsProvider {
    public DGBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, StarcatcherDelight.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        //tag(SDTags.Blocks.PLACEABLE_FISH_DISHES);
    }
}
