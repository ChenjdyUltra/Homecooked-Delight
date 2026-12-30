package com.chenjdy.homecooked_delight.init;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoods {
    // 馒头
    public static final FoodProperties STEAMED_BUN = new FoodProperties.Builder()
            .nutrition(6).saturationModifier(0.5f).build();
    // 五花肉
    public static final FoodProperties PORK_BELLY = new FoodProperties.Builder()
            .nutrition(2).saturationModifier(0.3f).build();
    // 熟五花肉
    public static final FoodProperties COOK_PORK_BELLY = new FoodProperties.Builder()
            .nutrition(4).saturationModifier(0.8f).build();
    // 卤鸡丁
    public static final FoodProperties BRAISED_CHICKEN_CUTS = new FoodProperties.Builder()
            .nutrition(5).saturationModifier(0.3f).fast()
            .effect(() -> new MobEffectInstance(ModEffects.LUWEI, 30 * 20), 1.0F)
            .build();
    // 卤海带
    public static final FoodProperties BRAISED_KELP = new FoodProperties.Builder()
            .nutrition(2).saturationModifier(0.3f).fast()
            .effect(() -> new MobEffectInstance(ModEffects.LUWEI, 20 * 20), 1.0F)
            .build();
    // 卤蛋
    public static final FoodProperties BRAISED_EGG = new FoodProperties.Builder()
            .nutrition(4).saturationModifier(0.4f)
            .effect(() -> new MobEffectInstance(ModEffects.LUWEI, 30 * 20), 1.0F)
            .build();
    // 卤五花肉
    public static final FoodProperties BRAISED_PORK_BELLY = new FoodProperties.Builder()
            .nutrition(5).saturationModifier(0.3f)
            .effect(() -> new MobEffectInstance(ModEffects.LUWEI, 90 * 20), 1.0F)
            .build();
    // 薄脆
    public static final FoodProperties FRIED_CRISP_WRAPPER = new FoodProperties.Builder()
            .nutrition(3).saturationModifier(0.6f).build();
    // 月饼
    public static final FoodProperties MOONCAKE = new FoodProperties.Builder()
            .nutrition(20).saturationModifier(3f).build();
    // 肉夹馍
    public static final FoodProperties ROUGAMO = new FoodProperties.Builder()
            .nutrition(10).saturationModifier(0.8f)
            .effect(() -> new MobEffectInstance(ModEffects.LUWEI, 90 * 20), 1.0F)
            .build();
    // 豪华肉夹馍
    public static final FoodProperties HAOHUA_ROUGAMO = new FoodProperties.Builder()
            .nutrition(12).saturationModifier(2f)
            .effect(() -> new MobEffectInstance(ModEffects.LUWEI, 5 * 60 * 20), 1.0F)
            .effect(() -> new MobEffectInstance(vectorwing.farmersdelight.common.registry.ModEffects.NOURISHMENT, 5 * 60 * 20), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 3 * 60 * 20, 1), 1.0F)
            .build();
    // 碗装卤汁
    public static final FoodProperties BOWL_BRAISING_SAUCE = new FoodProperties.Builder()
            .nutrition(4).saturationModifier(0.4f)
            .effect(() -> new MobEffectInstance(ModEffects.LUWEI, 60 * 20), 1.0F)
            .effect(() -> new MobEffectInstance(vectorwing.farmersdelight.common.registry.ModEffects.NOURISHMENT, 60 * 20), 1.0F)
            .build();
    // 碗装土豆炖鸡块
    public static final FoodProperties BOWL_OF_POTATO_CHICKEN = new FoodProperties.Builder()
            .nutrition(12).saturationModifier(0.8f)
            .effect(() -> new MobEffectInstance(vectorwing.farmersdelight.common.registry.ModEffects.NOURISHMENT, 5 * 60 * 20), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 5 * 60 * 20), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.HEALTH_BOOST, 5 * 60 * 20), 1.0F)
            .build();
    // 碗装大锅菜
    public static final FoodProperties BOWL_DAGUOCAI = new FoodProperties.Builder()
            .nutrition(12).saturationModifier(0.8f)
            .effect(() -> new MobEffectInstance(vectorwing.farmersdelight.common.registry.ModEffects.NOURISHMENT, 5 * 60 * 20), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 5 * 60 * 20, 1), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 5 * 60 * 20), 1.0F)
            .build();
}