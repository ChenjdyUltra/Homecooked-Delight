package com.chenjdy.homecooked_delight.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.item.KnifeItem;
import java.util.List;

public class ToothKnifeItem extends KnifeItem {

    public ToothKnifeItem(Properties properties) {
        super(Tiers.DIAMOND, 7.0F, -2.0F, properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, @NotNull TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(Component.translatable("item.homecooked_delight.teeth_blade.tooltip").withStyle(ChatFormatting.GRAY));
    }
}