package com.chenjdy.homecooked_delight.init;

import net.minecraft.world.food.FoodProperties;

public class ModFoods {
    // 月饼
    public static final FoodProperties MOONCAKE = new FoodProperties.Builder()
            .nutrition(20).saturationModifier(3f).build();
    // 豪华肉夹馍
    public static final FoodProperties HAOHUA_ROUGAMO = new FoodProperties.Builder()
            .nutrition(12).saturationModifier(2f).build();
}