package com.chenjdy.homecooked_delight.compat.jei;

import com.chenjdy.homecooked_delight.HomecookedDelight;
import com.chenjdy.homecooked_delight.init.ModItems;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import java.util.List;

@JeiPlugin
public class ModPlugin implements IModPlugin {

    private static final ResourceLocation ID = HomecookedDelight.id("jei_plugin");

    @Override
    public ResourceLocation getPluginUid() {
        return ID;
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addIngredientInfo(List.of(new ItemStack(ModItems.TEETH_BLADE.get())), VanillaTypes.ITEM_STACK,
                Component.translatable("jei.farmersdelight.info.knife"));
    }
}