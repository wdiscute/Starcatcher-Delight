package com.wdiscute.starcatcher_delight.datagen;

import com.wdiscute.starcatcher_delight.StarcatcherDelight;
import com.wdiscute.starcatcher_delight.registry.SDItems;
import com.wdiscute.starcatcher_delight.registry.SDTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class DGItemTagsProvider extends ItemTagsProvider
{
    public DGItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider)
    {
        super(output, lookupProvider, StarcatcherDelight.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider)
    {
        //fillets
        SDItems.STARCAUGHT_FILLET.stream().forEach(o -> tag(SDTags.Items.FILET_FISHES).add(o.getKey()));
        SDItems.STARCAUGHT_FILLET.stream().forEach(o -> tag(ItemTags.create(Identifier.fromNamespaceAndPath("c", "foods/safe_raw_fish"))).add(o.getKey()));

        //food rarity tags
        SDItems.COMMON_FOODS.getEntries().forEach(o -> tag(SDTags.Items.COMMON_DISHES).add(o.getKey()));
        SDItems.UNCOMMON_FOODS.getEntries().forEach(o -> tag(SDTags.Items.UNCOMMON_DISHES).add(o.getKey()));
        SDItems.RARE_FOODS.getEntries().forEach(o -> tag(SDTags.Items.RARE_DISHES).add(o.getKey()));
        SDItems.EPIC_FOODS.getEntries().forEach(o -> tag(SDTags.Items.EPIC_DISHES).add(o.getKey()));
        SDItems.LEGENDARY_FOODS.getEntries().forEach(o -> tag(SDTags.Items.LEGENDARY_DISHES).add(o.getKey()));
    }
}
