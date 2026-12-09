package com.wdiscute.starcatcher_delight.effects;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;

public class BlossomingEffect extends MobEffect
{
    public BlossomingEffect()
    {
        super(MobEffectCategory.BENEFICIAL, 0xf4a6c8);
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier)
    {
        if (!(entity.level() instanceof ServerLevel level)) return true;

        //petals
        if (entity.tickCount % 4 == 0)
            level.sendParticles(ParticleTypes.CHERRY_LEAVES, entity.getX(), entity.getY() + 1.5, entity.getZ(), 1, 0.6, 0.4, 0.6, 0);

        if (entity.tickCount % 20 != 0) return true;

        //regen to nearby animals
        for (Animal animal : level.getEntitiesOfClass(Animal.class, entity.getBoundingBox().inflate(8)))
        {
            if (!animal.hasEffect(MobEffects.REGENERATION))
                animal.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 0));
        }

        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier)
    {
        return true;
    }
}
