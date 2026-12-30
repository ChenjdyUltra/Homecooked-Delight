package com.chenjdy.homecooked_delight.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.common.item.KnifeItem;
import java.util.List;

public class ToothKnifeItem extends KnifeItem {

    public ToothKnifeItem(Properties properties) {
        super(Tiers.DIAMOND, properties.attributes(createAttributes(Tiers.DIAMOND, 7.0F, -2.0F)));
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.@NotNull TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        tooltip.add(Component.translatable("item.homecooked_delight.teeth_blade.tooltip").withStyle(ChatFormatting.GRAY));
    }
}