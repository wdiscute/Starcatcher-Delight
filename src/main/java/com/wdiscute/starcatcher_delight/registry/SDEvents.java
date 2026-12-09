package com.wdiscute.starcatcher_delight.registry;

import com.wdiscute.starcatcher_delight.StarcatcherDelight;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;

@EventBusSubscriber(modid = StarcatcherDelight.MOD_ID)
public class SDEvents
{
    @SubscribeEvent
    public static void prickly(LivingDamageEvent.Post event)
    {
        LivingEntity target = event.getEntity();
        if (!target.hasEffect(SDEffects.PRICKLY)) return;
        if (event.getSource().is(DamageTypes.THORNS)) return;
        if (!(event.getSource().getEntity() instanceof LivingEntity attacker)) return;

        attacker.hurt(target.damageSources().thorns(target), 2.0F);
    }

    @SubscribeEvent
    public static void ironGut(MobEffectEvent.Applicable event)
    {
        if (!event.getEntity().hasEffect(SDEffects.IRON_GUT)) return;

        //blocks poison and hunger
        if (event.getEffectInstance().is(MobEffects.POISON) || event.getEffectInstance().is(MobEffects.HUNGER))
            event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
    }
}
