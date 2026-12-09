package com.wdiscute.starcatcher_delight.datagen;

import com.wdiscute.starcatcher_delight.StarcatcherDelight;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = StarcatcherDelight.MOD_ID)
public class DataGenerator
{
    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event)
    {
        event.createProvider(DGItemModelProvider::new);
        event.createProvider(DGBlockTagsProvider::new);
        event.createProvider(DGItemTagsProvider::new);
    }
}
