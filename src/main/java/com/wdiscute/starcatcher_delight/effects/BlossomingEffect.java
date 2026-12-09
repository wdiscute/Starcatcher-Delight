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
    public void applyEffectTick(LivingEntity entity, int amplifier)
    {
        if (!(entity.level() instanceof ServerLevel level)) return;

        //petals
        if (entity.tickCount % 20 == 0)
            level.sendParticles(ParticleTypes.CHERRY_LEAVES, entity.getX(), entity.getY() + 2.5, entity.getZ(), 1, 1.6, 0.4, 1.6, 0);

        if (entity.tickCount % 20 != 0) return;

        //regen to nearby animals
        for (Animal animal : level.getEntitiesOfClass(Animal.class, entity.getBoundingBox().inflate(8)))
            animal.heal(1f);
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier)
    {
        return true;
    }
}
