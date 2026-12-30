package com.chenjdy.homecooked_delight.init;

import com.chenjdy.homecooked_delight.HomecookedDelight;
import com.chenjdy.homecooked_delight.item.MooncakeItem;
import com.chenjdy.homecooked_delight.item.ToothKnifeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import vectorwing.farmersdelight.common.FoodValues;
import vectorwing.farmersdelight.common.item.ConsumableItem;

import static vectorwing.farmersdelight.common.registry.ModItems.bowlFoodItem;
import static vectorwing.farmersdelight.common.registry.ModItems.foodItem;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, HomecookedDelight.MODID);

    // 五花肉
    public static final RegistryObject<Item> PORK_BELLY = ITEMS.register("pork_belly",
            () -> new Item(foodItem(ModFoods.PORK_BELLY)));
    // 熟五花肉
    public static final RegistryObject<Item> COOK_PORK_BELLY = ITEMS.register("cook_pork_belly",
            () -> new Item(foodItem(ModFoods.COOK_PORK_BELLY)));
    // 鸡翅
    public static final RegistryObject<Item> CHICKEN_WING = ITEMS.register("chicken_wing",
            () -> new Item(foodItem(ModFoods.PORK_BELLY)));
    // 熟鸡翅
    public static final RegistryObject<Item> COOK_CHICKEN_WING = ITEMS.register("cook_chicken_wing",
            () -> new Item(foodItem(ModFoods.COOK_PORK_BELLY)));
    // 卤蛋
    public static final RegistryObject<Item> BRAISED_EGG = ITEMS.register("braised_egg",
            () -> new ConsumableItem(foodItem(ModFoods.BRAISED_EGG)));
    // 卤五花肉
    public static final RegistryObject<Item> BRAISED_PORK_BELLY = ITEMS.register("braised_pork_belly",
            () -> new ConsumableItem(foodItem(ModFoods.BRAISED_PORK_BELLY)));
    // 卤鸡翅
    public static final RegistryObject<Item> BRAISED_CHICKEN_WING = ITEMS.register("braised_chicken_wing",
            () -> new ConsumableItem(foodItem(ModFoods.BRAISED_PORK_BELLY)));
    // 卤鸡丁
    public static final RegistryObject<Item> BRAISED_CHICKEN_CUTS = ITEMS.register("braised_chicken_cuts",
            () -> new ConsumableItem(foodItem(ModFoods.BRAISED_CHICKEN_CUTS)));
    // 卤海带
    public static final RegistryObject<Item> BRAISED_KELP = ITEMS.register("braised_kelp",
            () -> new ConsumableItem(foodItem(ModFoods.BRAISED_KELP)));
    // 鸡蛋灌饼
    public static final RegistryObject<Item> EGG_FILLED_PANCAKE = ITEMS.register("egg_filled_pancake",
            () -> new Item(foodItem(FoodValues.EGG_SANDWICH)));
    // 鸡蛋炒馒头
    public static final RegistryObject<Item> EGG_FRIED_MANTOU = ITEMS.register("egg_fried_mantou",
            () -> new Item(foodItem(FoodValues.EGG_SANDWICH)));
    // 煎饼果子
    public static final RegistryObject<Item> JIANBING_GUOZI = ITEMS.register("jianbing_guozi",
            () -> new Item(foodItem(FoodValues.MUTTON_WRAP)));
    // 肉夹馍
    public static final RegistryObject<Item> ROUGAMO = ITEMS.register("rougamo",
            () -> new ConsumableItem(foodItem(ModFoods.ROUGAMO)));
    // 豪华肉夹馍
    public static final RegistryObject<Item> HAOHUA_ROUGAMO = ITEMS.register("haohua_rougamo",
            () -> new ConsumableItem(foodItem(ModFoods.HAOHUA_ROUGAMO)));
    // 月饼
    public static final RegistryObject<Item> MOONCAKE = ITEMS.register("mooncake",
            () -> new MooncakeItem(foodItem(ModFoods.MOONCAKE)));
    // 烧饼
    public static final RegistryObject<Item> SHAOBING = ITEMS.register("shaobing",
            () -> new Item(foodItem(ModFoods.STEAMED_BUN)));
    // 馒头
    public static final RegistryObject<Item> STEAMED_BUN = ITEMS.register("steamed_bun",
            () -> new Item(foodItem(ModFoods.STEAMED_BUN)));
    // 油酥面团
    public static final RegistryObject<Item> SHORTCRUST_PASTRY = ITEMS.register("shortcrust_pastry",
            () -> new Item(foodItem(FoodValues.WHEAT_DOUGH)));
    // 油渣
    public static final RegistryObject<Item> CRACKLINGS = ITEMS.register("cracklings",
            () -> new Item(foodItem(FoodValues.COOKED_CHICKEN_CUTS)));
    // 薄脆
    public static final RegistryObject<Item> FRIED_CRISP_WRAPPER = ITEMS.register("fried_crisp_wrapper",
            () -> new Item(foodItem(ModFoods.FRIED_CRISP_WRAPPER)));
    // 炸鸡翅
    public static final RegistryObject<Item> FRIED_CHICKEN_WING = ITEMS.register("fried_chicken_wing",
            () -> new Item(foodItem(ModFoods.COOK_PORK_BELLY)));
    // 炸蘑菇
    public static final RegistryObject<Item> FRIED_MUSHROOM = ITEMS.register("fried_mushroom",
            () -> new Item(foodItem(ModFoods.FRIED_CRISP_WRAPPER)));
    // 碗装卤汁
    public static final RegistryObject<Item> BOWL_BRAISING_SAUCE = ITEMS.register("bowl_braising_sauce",
            () -> new ConsumableItem(bowlFoodItem(ModFoods.BOWL_BRAISING_SAUCE)));
    // 碗装土豆炖鸡块
    public static final RegistryObject<Item> BOWL_OF_POTATO_CHICKEN = ITEMS.register("bowl_of_potato_chicken",
            () -> new ConsumableItem(bowlFoodItem(ModFoods.BOWL_OF_POTATO_CHICKEN)));
    // 碗装大锅菜
    public static final RegistryObject<Item> BOWL_DAGUOCAI = ITEMS.register("bowl_daguocai",
            () -> new ConsumableItem(bowlFoodItem(ModFoods.BOWL_DAGUOCAI)));
    // 疙瘩汤
    public static final RegistryObject<Item> DOUGH_DROP_SOUP = ITEMS.register("dough_drop_soup",
            () -> new ConsumableItem(bowlFoodItem(FoodValues.BEEF_STEW)));
    // 猪油
    public static final RegistryObject<Item> LARD = ITEMS.register("lard",
            () -> new Item(new Item.Properties().craftRemainder(Items.BOWL)));
    // 葵花子油
    public static final RegistryObject<Item> SUNFLOWER_OIL = ITEMS.register("sunflower_oil",
            () -> new Item(new Item.Properties().craftRemainder(Items.GLASS_BOTTLE)));
    // 香料包
    public static final RegistryObject<Item> SPICE_POUCH = ITEMS.register("spice_pouch",
            () -> new Item(new Item.Properties()));
    // 牙齿
    public static final RegistryObject<Item> TOOTH = ITEMS.register("tooth",
            () -> new Item(new Item.Properties()));
    // 牙齿刀
    public static final RegistryObject<Item> TEETH_BLADE = ITEMS.register("teeth_blade",
            () -> new ToothKnifeItem(new Item.Properties()));
}