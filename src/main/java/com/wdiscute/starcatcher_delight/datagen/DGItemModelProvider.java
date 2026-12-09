package com.wdiscute.starcatcher_delight.datagen;

import com.wdiscute.starcatcher_delight.StarcatcherDelight;
import com.wdiscute.starcatcher_delight.registry.SDItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;

public class DGItemModelProvider extends ModelProvider
{
    public DGItemModelProvider(PackOutput output)
    {
        super(output, StarcatcherDelight.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels)
    {
        SDItems.SPECIAL_FOODS.getEntries().forEach(o -> itemModels.generateFlatItem(o.get(), ModelTemplates.FLAT_ITEM));
        SDItems.GENERIC_FOODS.getEntries().forEach(o -> itemModels.generateFlatItem(o.get(), ModelTemplates.FLAT_ITEM));

        SDItems.COMMON_FOODS.getEntries().forEach(o -> itemModels.generateFlatItem(o.get(), ModelTemplates.FLAT_ITEM));
        SDItems.UNCOMMON_FOODS.getEntries().forEach(o -> itemModels.generateFlatItem(o.get(), ModelTemplates.FLAT_ITEM));
        SDItems.RARE_FOODS.getEntries().forEach(o -> itemModels.generateFlatItem(o.get(), ModelTemplates.FLAT_ITEM));
        SDItems.EPIC_FOODS.getEntries().forEach(o -> itemModels.generateFlatItem(o.get(), ModelTemplates.FLAT_ITEM));
        SDItems.LEGENDARY_FOODS.getEntries().forEach(o -> itemModels.generateFlatItem(o.get(), ModelTemplates.FLAT_ITEM));
    }
}
