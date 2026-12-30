package com.chenjdy.homecooked_delight.event;

import com.chenjdy.homecooked_delight.HomecookedDelight;
import com.chenjdy.homecooked_delight.init.ModEffects;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.food.FoodData;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = HomecookedDelight.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class LuweiEffectEvents {

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        if (!(event.getSource().getEntity() instanceof ServerPlayer player)) {
            return;
        }
        if (!player.hasEffect(ModEffects.LUWEI.get())) {
            return;
        }

        FoodData foodData = player.getFoodData();
        foodData.setFoodLevel(Math.min(foodData.getFoodLevel() + 3, 20));
        foodData.setSaturation(Math.min(foodData.getSaturationLevel() + 3.0F, foodData.getFoodLevel()));
    }
}