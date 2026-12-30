package com.chenjdy.homecooked_delight.init;

import com.chenjdy.homecooked_delight.HomecookedDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HomecookedDelight.MODID);

    public static final RegistryObject<CreativeModeTab> HOMECOOKED_DELIGHT_TAB =
            CREATIVE_MODE_TABS.register("homecooked_delight_tab", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.BRAISED_EGG.get()))
                    .title(Component.translatable("itemGroup.homecooked_delight_tab"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.LARD.get());
                        output.accept(ModItems.SUNFLOWER_OIL.get());
                        output.accept(ModItems.SPICE_POUCH.get());
                        output.accept(ModItems.SHORTCRUST_PASTRY.get());
                        output.accept(ModItems.PORK_BELLY.get());
                        output.accept(ModItems.COOK_PORK_BELLY.get());
                        output.accept(ModItems.CHICKEN_WING.get());
                        output.accept(ModItems.COOK_CHICKEN_WING.get());
                        output.accept(ModItems.STEAMED_BUN.get());
                        output.accept(ModItems.SHAOBING.get());
                        output.accept(ModItems.BRAISED_KELP.get());
                        output.accept(ModItems.BRAISED_EGG.get());
                        output.accept(ModItems.BRAISED_PORK_BELLY.get());
                        output.accept(ModItems.BRAISED_CHICKEN_WING.get());
                        output.accept(ModItems.BRAISED_CHICKEN_CUTS.get());
                        output.accept(ModItems.FRIED_CRISP_WRAPPER.get());
                        output.accept(ModItems.CRACKLINGS.get());
                        output.accept(ModItems.FRIED_MUSHROOM.get());
                        output.accept(ModItems.FRIED_CHICKEN_WING.get());
                        output.accept(ModItems.EGG_FILLED_PANCAKE.get());
                        output.accept(ModItems.EGG_FRIED_MANTOU.get());
                        output.accept(ModItems.JIANBING_GUOZI.get());
                        output.accept(ModItems.ROUGAMO.get());
                        output.accept(ModItems.HAOHUA_ROUGAMO.get());
                        output.accept(ModItems.MOONCAKE.get());
                        output.accept(ModItems.DOUGH_DROP_SOUP.get());
                        output.accept(ModBlocks.BRAISED_MEAT_BROTH.get());
                        output.accept(ModItems.BOWL_BRAISING_SAUCE.get());
                        output.accept(ModBlocks.PETATO_CHICKEN.get());
                        output.accept(ModItems.BOWL_OF_POTATO_CHICKEN.get());
                        output.accept(ModBlocks.DAGUOCAI.get());
                        output.accept(ModItems.BOWL_DAGUOCAI.get());
                        output.accept(ModItems.TOOTH.get());
                        output.accept(ModItems.TEETH_BLADE.get());
                    }).build());
}