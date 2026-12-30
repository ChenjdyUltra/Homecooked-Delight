package com.chenjdy.homecooked_delight.event;

import com.chenjdy.homecooked_delight.HomecookedDelight;
import com.chenjdy.homecooked_delight.init.ModItems;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.event.village.WandererTradesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = HomecookedDelight.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class VillagerTradeEvents {

    @SubscribeEvent
    public static void addVillagerTrades(VillagerTradesEvent event) {
        if (event.getType() == VillagerProfession.FARMER) {
            event.getTrades().get(1).add((trader, random) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 1),
                    new ItemStack(ModItems.SUNFLOWER_OIL.get(), 3),
                    16, 2, 0.05F));
        }
        if (event.getType() == VillagerProfession.BUTCHER) {
            event.getTrades().get(1).add((trader, random) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 1),
                    new ItemStack(ModItems.LARD.get(), 3),
                    16, 2, 0.05F));
        }
    }

    @SubscribeEvent
    public static void addWandererTrades(WandererTradesEvent event) {
        event.getGenericTrades().add((trader, random) -> new MerchantOffer(
                new ItemStack(Items.WHEAT, 64),
                new ItemStack(Items.OBSIDIAN, 1),
                new ItemStack(ModItems.MOONCAKE.get()),
                12, 1, 0.05F));
    }
}