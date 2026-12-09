package com.wdiscute.starcatcher_delight.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.wdiscute.starcatcher_delight.StarcatcherDelight;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraftforge.registries.ForgeRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Mixin(EffectRenderingInventoryScreen.class)
public class EffectDescriptionMixin
{
    //compact effect list, adds the description under the vanilla tooltip
    @ModifyArg(method = "renderEffects", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;renderTooltip(Lnet/minecraft/client/gui/Font;Ljava/util/List;Ljava/util/Optional;II)V"), index = 1)
    private List<Component> addCompactDescription(List<Component> lines, @Local(ordinal = 0) MobEffectInstance effect)
    {
        if (!ForgeRegistries.MOB_EFFECTS.getKey(effect.getEffect()).getNamespace().equals(StarcatcherDelight.MOD_ID)) return lines;

        List<Component> newLines = new ArrayList<>(lines);
        newLines.add(Component.translatable(effect.getDescriptionId() + ".description").withStyle(ChatFormatting.GRAY));
        return newLines;
    }

    //wide effect list, renders a tooltip with the description
    @WrapOperation(method = "renderEffects", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/EffectRenderingInventoryScreen;renderLabels(Lnet/minecraft/client/gui/GuiGraphics;IILjava/lang/Iterable;)V"))
    private void renderWideDescription(EffectRenderingInventoryScreen<?> screen, GuiGraphics guiGraphics, int x, int spacing, Iterable<MobEffectInstance> effects, Operation<Void> original,
                                       @Local(argsOnly = true, ordinal = 0) int mouseX, @Local(argsOnly = true, ordinal = 1) int mouseY)
    {
        original.call(screen, guiGraphics, x, spacing, effects);

        if (mouseX < x || mouseX > x + 120) return;

        //find hovered effect
        MobEffectInstance hovered = null;
        int y = screen.getGuiTop();
        for (MobEffectInstance effect : effects)
        {
            if (mouseY >= y && mouseY <= y + spacing)
                hovered = effect;
            y += spacing;
        }

        if (hovered == null) return;

        if (!ForgeRegistries.MOB_EFFECTS.getKey(hovered.getEffect()).getNamespace().equals(StarcatcherDelight.MOD_ID)) return;

        List<Component> lines = List.of(
                Component.translatable(hovered.getDescriptionId()),
                Component.translatable(hovered.getDescriptionId() + ".description").withStyle(ChatFormatting.GRAY));

        guiGraphics.renderTooltip(Minecraft.getInstance().font, lines, Optional.empty(), mouseX, mouseY);
    }
}
