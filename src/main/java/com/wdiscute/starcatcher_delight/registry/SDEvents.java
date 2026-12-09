package com.wdiscute.starcatcher_delight.registry;

import com.wdiscute.starcatcher_delight.StarcatcherDelight;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = StarcatcherDelight.MOD_ID)
public class SDEvents
{
    @SubscribeEvent
    public static void prickly(LivingHurtEvent event)
    {
        LivingEntity target = event.getEntity();
        if (!target.hasEffect(SDEffects.PRICKLY.value())) return;
        if (event.getSource().is(DamageTypes.THORNS)) return;
        if (!(event.getSource().getEntity() instanceof LivingEntity attacker)) return;

        attacker.hurt(target.damageSources().thorns(target), 2.0F);
    }

    @SubscribeEvent
    public static void ironGut(MobEffectEvent.Applicable event)
    {
        if (!event.getEntity().hasEffect(SDEffects.IRON_GUT.value())) return;

        //blocks poison and hunger
        if (event.getEffectInstance().getEffect() == MobEffects.POISON || event.getEffectInstance().getEffect() == MobEffects.HUNGER)
            event.setResult(Event.Result.DENY);
    }
}
