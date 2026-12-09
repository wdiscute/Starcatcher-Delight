package com.wdiscute.starcatcher_delight.effects;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Blocks;

public class MycelialEffect extends MobEffect
{
    public MycelialEffect()
    {
        super(MobEffectCategory.BENEFICIAL, 0x8a6e8e);
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier)
    {
        if (!(entity.level() instanceof ServerLevel level)) return true;

        //random block around the entity
        RandomSource random = level.getRandom();
        BlockPos pos = entity.blockPosition().offset(random.nextInt(9) - 4, random.nextInt(4) - 2, random.nextInt(9) - 4);

        if (!level.getBlockState(pos).is(Blocks.MYCELIUM)) return true;
        if (!level.isEmptyBlock(pos.above())) return true;

        //grow a mushroom on top
        if (random.nextBoolean())
            level.setBlockAndUpdate(pos.above(), Blocks.RED_MUSHROOM.defaultBlockState());
        else
            level.setBlockAndUpdate(pos.above(), Blocks.BROWN_MUSHROOM.defaultBlockState());

        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier)
    {
        return duration % 10 == 0;
    }
}
