package com.chenjdy.homecooked_delight.datagen.model;

import com.chenjdy.homecooked_delight.HomecookedDelight;
import com.chenjdy.homecooked_delight.init.ModBlocks;
import com.chenjdy.homecooked_delight.init.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ItemModelGenerator extends ItemModelProvider {
    public ItemModelGenerator(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, HomecookedDelight.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.PORK_BELLY.get());
        basicItem(ModItems.COOK_PORK_BELLY.get());
        basicItem(ModItems.CHICKEN_WING.get());
        basicItem(ModItems.COOK_CHICKEN_WING.get());
        basicItem(ModItems.BRAISED_EGG.get());
        basicItem(ModItems.BRAISED_PORK_BELLY.get());
        basicItem(ModItems.BRAISED_CHICKEN_WING.get());
        basicItem(ModItems.BRAISED_CHICKEN_CUTS.get());
        basicItem(ModItems.BRAISED_KELP.get());
        basicItem(ModItems.EGG_FILLED_PANCAKE.get());
        basicItem(ModItems.EGG_FRIED_MANTOU.get());
        basicItem(ModItems.JIANBING_GUOZI.get());
        basicItem(ModItems.ROUGAMO.get());
        basicItem(ModItems.HAOHUA_ROUGAMO.get());
        basicItem(ModItems.MOONCAKE.get());
        basicItem(ModItems.SHAOBING.get());
        basicItem(ModItems.STEAMED_BUN.get());
        basicItem(ModItems.SHORTCRUST_PASTRY.get());
        basicItem(ModItems.CRACKLINGS.get());
        basicItem(ModItems.FRIED_CRISP_WRAPPER.get());
        basicItem(ModItems.FRIED_CHICKEN_WING.get());
        basicItem(ModItems.FRIED_MUSHROOM.get());
        basicItem(ModItems.BOWL_BRAISING_SAUCE.get());
        basicItem(ModItems.BOWL_OF_POTATO_CHICKEN.get());
        basicItem(ModItems.BOWL_DAGUOCAI.get());
        basicItem(ModItems.DOUGH_DROP_SOUP.get());
        basicItem(ModItems.LARD.get());
        basicItem(ModItems.SUNFLOWER_OIL.get());
        basicItem(ModItems.SPICE_POUCH.get());
        basicItem(ModItems.TOOTH.get());
        withExistingParent(ModItems.TEETH_BLADE.getId().getPath(), mcLoc("item/handheld")).texture("layer0", modLoc("item/teeth_blade"));
        basicItem(ModBlocks.BRAISED_MEAT_BROTH.get().asItem());
        basicItem(ModBlocks.PETATO_CHICKEN.get().asItem());
        basicItem(ModBlocks.DAGUOCAI.get().asItem());
    }
}