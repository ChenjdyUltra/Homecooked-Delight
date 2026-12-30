package com.chenjdy.homecooked_delight.datagen;

import com.chenjdy.homecooked_delight.HomecookedDelight;
import com.chenjdy.homecooked_delight.datagen.advancement.HomecookedAdvancements;
import com.chenjdy.homecooked_delight.datagen.lootmodifier.GlobalLootModifiers;
import com.chenjdy.homecooked_delight.datagen.loottable.LootTableGenerator;
import com.chenjdy.homecooked_delight.datagen.model.BlockStateGenerator;
import com.chenjdy.homecooked_delight.datagen.model.ItemModelGenerator;
import com.chenjdy.homecooked_delight.datagen.recipe.CookingPotRecipes;
import com.chenjdy.homecooked_delight.datagen.recipe.DecorationRecipeProvider;
import com.chenjdy.homecooked_delight.datagen.tag.TagBlock;
import com.chenjdy.homecooked_delight.datagen.tag.TagItem;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import java.util.concurrent.CompletableFuture;

@Mod.EventBusSubscriber(modid = HomecookedDelight.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        var generator = event.getGenerator();
        var pack = generator.getPackOutput();
        var helper = event.getExistingFileHelper();
        var registries = event.getLookupProvider();

        generator.addProvider(event.includeClient(), new BlockStateGenerator(pack, helper));
        generator.addProvider(event.includeClient(), new ItemModelGenerator(pack, helper));
        generator.addProvider(event.includeServer(), new LootTableGenerator(pack));
        generator.addProvider(event.includeServer(), new GlobalLootModifiers(pack, HomecookedDelight.MODID));
        TagBlock tagBlock = new TagBlock(pack, registries, helper);
        generator.addProvider(event.includeServer(), tagBlock);
        generator.addProvider(event.includeServer(), new TagItem(pack, registries, tagBlock.contentsGetter(), helper));
        generator.addProvider(event.includeServer(), new HomecookedAdvancements(pack, registries, helper));
        generator.addProvider(event.includeServer(), new CookingPotRecipes(pack));
        generator.addProvider(event.includeServer(), named("decoration", new DecorationRecipeProvider(pack)));
    }

    private static DataProvider named(String name, DataProvider delegate) {
        return new DataProvider() {
            @Override
            public CompletableFuture<?> run(CachedOutput cache) {
                return delegate.run(cache);
            }

            @Override
            public String getName() {
                return name;
            }
        };
    }
}