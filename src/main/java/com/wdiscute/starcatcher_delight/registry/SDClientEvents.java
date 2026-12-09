package com.wdiscute.starcatcher_delight.registry;

import com.wdiscute.starcatcher_delight.StarcatcherDelight;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.GatherEffectScreenTooltipsEvent;

@EventBusSubscriber(modid = StarcatcherDelight.MOD_ID, value = Dist.CLIENT)
public class SDClientEvents
{
    @SubscribeEvent
    public static void effectDescription(GatherEffectScreenTooltipsEvent event)
    {
        MobEffectInstance effect = event.getEffectInstance();
        if (!BuiltInRegistries.MOB_EFFECT.getKey(effect.getEffect().value()).getNamespace().equals(StarcatcherDelight.MOD_ID)) return;

        event.getTooltip().add(Component.translatable(effect.getDescriptionId() + ".description").withStyle(ChatFormatting.GRAY));
    }
}
