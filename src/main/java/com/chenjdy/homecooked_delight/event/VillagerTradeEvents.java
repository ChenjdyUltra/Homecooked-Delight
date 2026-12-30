package com.chenjdy.homecooked_delight.event;

import com.chenjdy.homecooked_delight.HomecookedDelight;
import com.chenjdy.homecooked_delight.init.ModItems;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;
import net.neoforged.neoforge.event.village.WandererTradesEvent;
import java.util.Optional;

@EventBusSubscriber(modid = HomecookedDelight.MODID)
public class VillagerTradeEvents {

    @SubscribeEvent
    public static void addVillagerTrades(VillagerTradesEvent event) {
        if (event.getType() == VillagerProfession.FARMER) {
            event.getTrades().get(1).add((trader, random) -> new MerchantOffer(
                    new ItemCost(Items.EMERALD, 1),
                    new ItemStack(ModItems.SUNFLOWER_OIL.get(), 3),
                    16, 2, 0.05F));
        }
        if (event.getType() == VillagerProfession.BUTCHER) {
            event.getTrades().get(1).add((trader, random) -> new MerchantOffer(
                    new ItemCost(Items.EMERALD, 1),
                    new ItemStack(ModItems.LARD.get(), 3),
                    16, 2, 0.05F));
        }
    }

    @SubscribeEvent
    public static void addWandererTrades(WandererTradesEvent event) {
        event.getGenericTrades().add((trader, random) -> new MerchantOffer(
                new ItemCost(Items.WHEAT, 64),
                Optional.of(new ItemCost(Items.OBSIDIAN, 1)),
                new ItemStack(ModItems.MOONCAKE.get()),
                12, 1, 0.05F));
    }
}