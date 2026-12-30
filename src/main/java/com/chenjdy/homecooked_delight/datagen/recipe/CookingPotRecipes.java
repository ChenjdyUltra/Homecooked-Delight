package com.chenjdy.homecooked_delight.datagen.recipe;

import com.chenjdy.homecooked_delight.init.ModBlocks;
import com.chenjdy.homecooked_delight.init.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.Tags;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.data.builder.CookingPotRecipeBuilder;
import java.util.concurrent.CompletableFuture;

public class CookingPotRecipes extends RecipeProvider {

    private static final int COOKING_TIME = 200;
    private static final float EXPERIENCE = 1.0F;
    private static final TagKey<Item> C_OIL = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("c", "oil"));

    public CookingPotRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        // 卤鸡丁
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.BRAISED_CHICKEN_CUTS.get(), 4, COOKING_TIME, EXPERIENCE)
                .addIngredient(vectorwing.farmersdelight.common.registry.ModItems.CHICKEN_CUTS.get(), 4)
                .addIngredient(ModItems.BOWL_BRAISING_SAUCE.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);
        // 卤鸡翅
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.BRAISED_CHICKEN_WING.get(), 4, COOKING_TIME, EXPERIENCE)
                .addIngredient(ModItems.CHICKEN_WING.get(), 4)
                .addIngredient(ModItems.BOWL_BRAISING_SAUCE.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);
        // 卤蛋
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.BRAISED_EGG.get(), 4, COOKING_TIME, EXPERIENCE)
                .addIngredient(Ingredient.of(Tags.Items.EGGS), 4)
                .addIngredient(ModItems.BOWL_BRAISING_SAUCE.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);
        // 卤海带
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.BRAISED_KELP.get(), 4, COOKING_TIME, EXPERIENCE)
                .addIngredient(Items.KELP, 4)
                .addIngredient(ModItems.BOWL_BRAISING_SAUCE.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);
        // 卤肉汤
        CookingPotRecipeBuilder.cookingPotRecipe(ModBlocks.BRAISED_MEAT_BROTH.get().asItem(), 1, COOKING_TIME, EXPERIENCE, Items.BUCKET)
                .addIngredient(ModItems.PORK_BELLY.get())
                .addIngredient(ModItems.SPICE_POUCH.get())
                .addIngredient(Items.WATER_BUCKET)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);
        // 卤五花肉
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.BRAISED_PORK_BELLY.get(), 4, COOKING_TIME, EXPERIENCE)
                .addIngredient(ModItems.PORK_BELLY.get(), 4)
                .addIngredient(ModItems.BOWL_BRAISING_SAUCE.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);
        // 油渣
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.CRACKLINGS.get(), 3, COOKING_TIME, EXPERIENCE)
                .addIngredient(CommonTags.Items.FOODS_RAW_PORK)
                .addIngredient(C_OIL)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);
        // 大锅菜
        CookingPotRecipeBuilder.cookingPotRecipe(ModBlocks.DAGUOCAI.get().asItem(), 1, COOKING_TIME, EXPERIENCE, Items.CAULDRON)
                .addIngredient(Tags.Items.FOODS_VEGETABLE)
                .addIngredient(Items.POTATO)
                .addIngredient(C_OIL)
                .addIngredient(CommonTags.Items.CROPS_TOMATO)
                .addIngredient(Items.KELP)
                .addIngredient(ModItems.PORK_BELLY.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);
        // 疙瘩汤
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.DOUGH_DROP_SOUP.get(), 1, COOKING_TIME, EXPERIENCE, Items.BOWL)
                .addIngredient(CommonTags.Items.CROPS_TOMATO)
                .addIngredient(Tags.Items.FOODS_VEGETABLE)
                .addIngredient(Ingredient.of(CommonTags.Items.FOODS_DOUGH), 2)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);
        // 鸡蛋灌饼
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.EGG_FILLED_PANCAKE.get(), 1, COOKING_TIME, EXPERIENCE)
                .addIngredient(CommonTags.Items.FOODS_DOUGH)
                .addIngredient(Tags.Items.EGGS)
                .addIngredient(C_OIL)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);
        // 鸡蛋炒馒头
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.EGG_FRIED_MANTOU.get(), 1, COOKING_TIME, EXPERIENCE)
                .addIngredient(ModItems.STEAMED_BUN.get(), 2)
                .addIngredient(Ingredient.of(Tags.Items.EGGS), 2)
                .addIngredient(C_OIL)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);
        // 炸鸡翅
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.FRIED_CHICKEN_WING.get(), 4, COOKING_TIME, EXPERIENCE)
                .addIngredient(ModItems.CHICKEN_WING.get(), 4)
                .addIngredient(Ingredient.of(C_OIL), 2)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);
        // 薄脆
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.FRIED_CRISP_WRAPPER.get(), 4, COOKING_TIME, EXPERIENCE)
                .addIngredient(CommonTags.Items.FOODS_DOUGH)
                .addIngredient(C_OIL)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);
        // 炸蘑菇
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.FRIED_MUSHROOM.get(), 5, COOKING_TIME, EXPERIENCE)
                .addIngredient(Ingredient.of(Tags.Items.MUSHROOMS), 5)
                .addIngredient(C_OIL)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);
        // 煎饼果子
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.JIANBING_GUOZI.get(), 1, COOKING_TIME, EXPERIENCE)
                .addIngredient(CommonTags.Items.FOODS_DOUGH)
                .addIngredient(Tags.Items.EGGS)
                .addIngredient(C_OIL)
                .addIngredient(Tags.Items.FOODS_VEGETABLE)
                .addIngredient(ModItems.FRIED_CRISP_WRAPPER.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);
        // 猪油
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.LARD.get(), 3, COOKING_TIME, EXPERIENCE, Items.BOWL)
                .addIngredient(Items.PORKCHOP)
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output);
        // 土豆炖鸡块
        CookingPotRecipeBuilder.cookingPotRecipe(ModBlocks.PETATO_CHICKEN.get().asItem(), 1, COOKING_TIME, EXPERIENCE, Items.BUCKET)
                .addIngredient(CommonTags.Items.FOODS_RAW_CHICKEN)
                .addIngredient(Items.POTATO)
                .addIngredient(C_OIL)
                .addIngredient(Tags.Items.MUSHROOMS)
                .addIngredient(Items.WATER_BUCKET)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);
        // 馒头
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.STEAMED_BUN.get(), 1, COOKING_TIME, EXPERIENCE)
                .addIngredient(CommonTags.Items.FOODS_DOUGH)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);
        // 葵花子油
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.SUNFLOWER_OIL.get(), 1, COOKING_TIME, EXPERIENCE, Items.GLASS_BOTTLE)
                .addIngredient(Items.SUNFLOWER)
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output);
    }
}