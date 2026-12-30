package com.chenjdy.homecooked_delight.event;

import com.chenjdy.homecooked_delight.HomecookedDelight;
import com.chenjdy.homecooked_delight.init.ModEffects;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.food.FoodData;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;

@EventBusSubscriber(modid = HomecookedDelight.MODID)
public class LuweiEffectEvents {

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        if (!(event.getSource().getEntity() instanceof ServerPlayer player)) {
            return;
        }
        if (!player.hasEffect(ModEffects.LUWEI)) {
            return;
        }

        FoodData foodData = player.getFoodData();
        foodData.setFoodLevel(Math.min(foodData.getFoodLevel() + 3, 20));
        foodData.setSaturation(Math.min(foodData.getSaturationLevel() + 3.0F, foodData.getFoodLevel()));
    }
}