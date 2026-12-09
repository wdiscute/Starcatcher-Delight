package com.wdiscute.starcatcher_delight.registry;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Pair;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

public class SDNutrition
{
    //generics
    public static final SDNutrition STARCAUGHT_FILLET = new SDNutrition().nutrition(1).saturation(0.2f);
    public static final SDNutrition HOSOMAKI = new SDNutrition().nutrition(4).saturation(0.7f);
    public static final SDNutrition TEMAKI = new SDNutrition().nutrition(4).saturation(0.7f);
    public static final SDNutrition URAMAKI = new SDNutrition().nutrition(4).saturation(0.7f);
    public static final SDNutrition NIGIRI = new SDNutrition().nutrition(4).saturation(0.7f);
    public static final SDNutrition HEALTH_FISH_OMELETTE = new SDNutrition().nutrition(8).saturation(0.7f);
    public static final SDNutrition FISH_SALAD = new SDNutrition().nutrition(5).saturation(0.7f);
    public static final SDNutrition FISH_AND_CHIPS = new SDNutrition().nutrition(6).saturation(0.7f);

    //specifics
    public static final SDNutrition CACTIFISH_STEW = new SDNutrition()
            .nutrition(7)
            .saturation(1)
            .onEat(
                    (s, l, e) ->
                    {
                        e.hurt(e.damageSources().thorns(e), 1.0F);
                        return null;
                    }
            )
            .effect(() -> new MobEffectInstance(SDEffects.PRICKLY.value(), 6000, 0), 1F);

    public static final SDNutrition MAGMA_FISH_BALLS = new SDNutrition()
            .nutrition(12)
            .saturation(1f)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 6000, 0), 1F);

    public static final SDNutrition BLOSSOM_TOAST = new SDNutrition()
            .nutrition(10)
            .saturation(1f)
            .effect(() -> new MobEffectInstance(SDEffects.BLOSSOMING.value(), 6000, 0), 1F);

    public static final SDNutrition SLUDGE_STEW = new SDNutrition()
            .nutrition(12)
            .saturation(1f)
            .effect(() -> new MobEffectInstance(SDEffects.IRON_GUT.value(), 6000, 0), 1F);

    public static final SDNutrition STEAMED_REDSCALED_TUNA = new SDNutrition()
            .nutrition(10)
            .saturation(1f);

    public static final SDNutrition GRILLED_SHROOMFISH = new SDNutrition()
            .nutrition(16)
            .saturation(1f)
            .effect(() -> new MobEffectInstance(SDEffects.MYCELIAL.value(), 6000, 0), 1F);

    public static final SDNutrition SPORE_NIGIRI = new SDNutrition()
            .nutrition(6)
            .saturation(1f)
            .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 300, 0), 1F)
            .effect(() -> new MobEffectInstance(SDEffects.MYCELIAL.value(), 1200, 0), 1F);

    public static final SDNutrition SWEET_BERRY_TAIYAKI = new SDNutrition()
            .nutrition(6)
            .saturation(0.5f);

    public static final SDNutrition GLOW_BERRY_TAIYAKI = new SDNutrition()
            .nutrition(6)
            .saturation(0.5f)
            .effect(() -> new MobEffectInstance(MobEffects.GLOWING, 6000, 0), 1F);

    public static final SDNutrition CHOCOLATE_TAIYAKI = new SDNutrition()
            .nutrition(6)
            .saturation(0.5f);

    public static final SDNutrition HONEY_TAIYAKI = new SDNutrition()
            .nutrition(6)
            .saturation(0.5f);

    public static final SDNutrition PUMPKIN_TAIYAKI = new SDNutrition()
            .nutrition(6)
            .saturation(0.5f);

    public static final SDNutrition WATERMELON_TAIYAKI = new SDNutrition()
            .nutrition(6)
            .saturation(0.5f);

    public static final SDNutrition SUSPICIOUS_TAIYAKI = new SDNutrition()
            .nutrition(6)
            .saturation(0.5f)
            .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 200, 0), 1F);

    public static final SDNutrition WEATHER_SOUP = new SDNutrition()
            .nutrition(14)
            .saturation(1f)
            .onEat((s, l, e) ->
            {
                //thunderstorm for 5 minutes
                if (l instanceof ServerLevel server)
                    server.setWeatherParameters(0, 6000, true, true);
                return null;
            });

    public FoodItem.OnEat onEat = null;

    public int nutrition = 1;
    public float saturation = 1;
    private final List<Pair<Supplier<MobEffectInstance>, Float>> effects = new ArrayList<>();

    public SDNutrition nutrition(int nutrition)
    {
        this.nutrition = nutrition;
        return this;
    }

    public SDNutrition onEat(FoodItem.OnEat onEat)
    {
        this.onEat = onEat;
        return this;
    }

    public SDNutrition saturation(float saturation)
    {
        this.saturation = saturation;
        return this;
    }

    public SDNutrition effect(Supplier<MobEffectInstance> effectIn, float probability)
    {
        this.effects.add(Pair.of(effectIn, probability));
        return this;
    }

    public FoodProperties build()
    {
        FoodProperties.Builder builder = new FoodProperties.Builder()
                .nutrition(nutrition)
                .saturationMod(saturation);

        for (Pair<Supplier<MobEffectInstance>, Float> effect : effects)
            builder.effect(effect.getFirst(), effect.getSecond());

        return builder.build();
    }
}
