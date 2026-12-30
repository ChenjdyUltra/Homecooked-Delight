package com.chenjdy.homecooked_delight.datagen.recipe;

import com.chenjdy.homecooked_delight.HomecookedDelight;
import com.chenjdy.homecooked_delight.init.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import vectorwing.farmersdelight.common.tag.CommonTags;
import java.util.function.Consumer;

public class DecorationRecipeProvider extends RecipeProvider {
    private static final int FURNACE_TIME = 200;
    private static final int SMOKER_TIME = 100;
    private static final int CAMPFIRE_TIME = 600;
    private static final float XP = 0.35f;
    private static final TagKey<Item> C_OIL = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("forge", "oil"));

    public DecorationRecipeProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> consumer) {

        //香料包
        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, ModItems.SPICE_POUCH.get())
                .pattern("CD")
                .pattern("PS")
                .define('P', Items.POPPY)
                .define('C', vectorwing.farmersdelight.common.registry.ModItems.CANVAS.get())
                .define('D', Items.DANDELION)
                .define('S', Items.STRING)
                .unlockedBy("has_planks", has(vectorwing.farmersdelight.common.registry.ModItems.CANVAS.get()))
                .save(consumer);
        //牙齿刀
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.TEETH_BLADE.get())
                .pattern("S")
                .pattern("T")
                .define('T', ModItems.TOOTH.get())
                .define('S', Items.STICK)
                .unlockedBy("has_planks", has(ModItems.TOOTH.get()))
                .save(consumer);
        // 油酥面团
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.SHORTCRUST_PASTRY.get())
                .requires(C_OIL)
                .requires(CommonTags.Items.DOUGH)
                .unlockedBy("has_oil", has(C_OIL))
                .save(consumer);
        // 肉夹馍
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.ROUGAMO.get())
                .requires(ModItems.SHAOBING.get())
                .requires(ModItems.BRAISED_PORK_BELLY.get())
                .unlockedBy("has_shaobing", has(ModItems.SHAOBING.get()))
                .save(consumer);
        // 豪华肉夹馍
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.HAOHUA_ROUGAMO.get())
                .requires(ModItems.SHAOBING.get())
                .requires(ModItems.BRAISED_EGG.get())
                .requires(ModItems.BRAISED_PORK_BELLY.get())
                .requires(ModItems.BRAISED_CHICKEN_CUTS.get())
                .requires(ModItems.BRAISED_KELP.get())
                .unlockedBy("has_shaobing", has(ModItems.SHAOBING.get()))
                .save(consumer);
        //烧饼
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(ModItems.SHORTCRUST_PASTRY.get()), RecipeCategory.FOOD, ModItems.SHAOBING.get(), XP, FURNACE_TIME)
                .unlockedBy("has_shortcrust_pastry", has(ModItems.SHORTCRUST_PASTRY.get()))
                .save(consumer, HomecookedDelight.id("smelting/shaobing"));
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(ModItems.SHORTCRUST_PASTRY.get()), RecipeCategory.FOOD, ModItems.SHAOBING.get(), XP, SMOKER_TIME)
                .unlockedBy("has_shortcrust_pastry", has(ModItems.SHORTCRUST_PASTRY.get()))
                .save(consumer, HomecookedDelight.id("smoking/shaobing"));
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(ModItems.SHORTCRUST_PASTRY.get()), RecipeCategory.FOOD, ModItems.SHAOBING.get(), XP, CAMPFIRE_TIME)
                .unlockedBy("has_shortcrust_pastry", has(ModItems.SHORTCRUST_PASTRY.get()))
                .save(consumer, HomecookedDelight.id("campfire/shaobing"));
        // 熟五花肉
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(ModItems.PORK_BELLY.get()), RecipeCategory.FOOD, ModItems.COOK_PORK_BELLY.get(), XP, FURNACE_TIME)
                .unlockedBy("has_pork_belly", has(ModItems.PORK_BELLY.get()))
                .save(consumer, HomecookedDelight.id("smelting/cook_pork_belly"));
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(ModItems.PORK_BELLY.get()), RecipeCategory.FOOD, ModItems.COOK_PORK_BELLY.get(), XP, SMOKER_TIME)
                .unlockedBy("has_pork_belly", has(ModItems.PORK_BELLY.get()))
                .save(consumer, HomecookedDelight.id("smoking/cook_pork_belly"));
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(ModItems.PORK_BELLY.get()), RecipeCategory.FOOD, ModItems.COOK_PORK_BELLY.get(), XP, CAMPFIRE_TIME)
                .unlockedBy("has_pork_belly", has(ModItems.PORK_BELLY.get()))
                .save(consumer, HomecookedDelight.id("campfire/cook_pork_belly"));
        // 熟鸡翅
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(ModItems.CHICKEN_WING.get()), RecipeCategory.FOOD, ModItems.COOK_CHICKEN_WING.get(), XP, FURNACE_TIME)
                .unlockedBy("has_chicken_wing", has(ModItems.CHICKEN_WING.get()))
                .save(consumer, HomecookedDelight.id("smelting/cook_chicken_wing"));
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(ModItems.CHICKEN_WING.get()), RecipeCategory.FOOD, ModItems.COOK_CHICKEN_WING.get(), XP, SMOKER_TIME)
                .unlockedBy("has_chicken_wing", has(ModItems.CHICKEN_WING.get()))
                .save(consumer, HomecookedDelight.id("smoking/cook_chicken_wing"));
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(ModItems.CHICKEN_WING.get()), RecipeCategory.FOOD, ModItems.COOK_CHICKEN_WING.get(), XP, CAMPFIRE_TIME)
                .unlockedBy("has_chicken_wing", has(ModItems.CHICKEN_WING.get()))
                .save(consumer, HomecookedDelight.id("campfire/cook_chicken_wing"));
    }
}