package com.wdiscute.starcatcher_delight.registry;

import com.wdiscute.starcatcher_delight.StarcatcherDelight;
import com.wdiscute.starcatcher_delight.effects.BlossomingEffect;
import com.wdiscute.starcatcher_delight.effects.MycelialEffect;
import com.wdiscute.starcatcher_delight.effects.SDMobEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraftforge.registries.ForgeRegistries;
import net.nikdo53.neobackports.registry.DeferredHolder;
import net.nikdo53.neobackports.registry.DeferredRegisterTyped;

public interface SDEffects
{
    DeferredRegisterTyped<MobEffect> EFFECTS = DeferredRegisterTyped.create(ForgeRegistries.MOB_EFFECTS, StarcatcherDelight.MOD_ID);

    DeferredHolder<MobEffect, MobEffect> BLOSSOMING = EFFECTS.register("blossoming", BlossomingEffect::new);
    DeferredHolder<MobEffect, MobEffect> PRICKLY = EFFECTS.register("prickly", () -> new SDMobEffect(MobEffectCategory.BENEFICIAL, 0x5b8c3a));
    DeferredHolder<MobEffect, MobEffect> IRON_GUT = EFFECTS.register("iron_gut", () -> new SDMobEffect(MobEffectCategory.BENEFICIAL, 0x6b7a3a));
    DeferredHolder<MobEffect, MobEffect> MYCELIAL = EFFECTS.register("mycelial", MycelialEffect::new);
}
