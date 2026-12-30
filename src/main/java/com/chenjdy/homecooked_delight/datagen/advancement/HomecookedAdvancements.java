package com.chenjdy.homecooked_delight.datagen.advancement;

import com.chenjdy.homecooked_delight.HomecookedDelight;
import com.chenjdy.homecooked_delight.init.ModBlocks;
import com.chenjdy.homecooked_delight.init.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.FrameType;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.ForgeAdvancementProvider;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class HomecookedAdvancements extends ForgeAdvancementProvider {

    public HomecookedAdvancements(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, existingFileHelper, List.of(new Generator()));
    }

    public static class Generator implements ForgeAdvancementProvider.AdvancementGenerator {

        @Override
        public void generate(HolderLookup.Provider registries, Consumer<Advancement> saver, ExistingFileHelper existingFileHelper) {
            // 根成就
            Advancement root = Advancement.Builder.advancement()
                    .display(ModItems.STEAMED_BUN.get(), title("main/root"), description("main/root"),
                            ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/stone.png"),
                            FrameType.TASK, true, true, false)
                    .addCriterion("has_steamed_bun", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.STEAMED_BUN.get()))
                    .save(saver, id("main/root"));
            // 分支一
            Advancement tooth = branch(root, ModItems.TOOTH.get(), "main/tooth", FrameType.TASK)
                    .save(saver, id("main/tooth"));
            branch(tooth, ModItems.TEETH_BLADE.get(), "main/teeth_blade", FrameType.CHALLENGE)
                    .save(saver, id("main/teeth_blade"));
            // 分支二
            branch(root, ModBlocks.PETATO_CHICKEN.get().asItem(), "main/petato_chicken", FrameType.TASK)
                    .save(saver, id("main/petato_chicken"));
            // 分支三
            branch(root, ModBlocks.DAGUOCAI.get().asItem(), "main/daguocai", FrameType.CHALLENGE)
                    .save(saver, id("main/daguocai"));
            // 分支四
            Advancement porkBelly = branch(root, ModItems.PORK_BELLY.get(), "main/pork_belly", FrameType.TASK)
                    .save(saver, id("main/pork_belly"));
            Advancement braisedMeatBroth = branch(porkBelly, ModBlocks.BRAISED_MEAT_BROTH.get().asItem(), "main/braised_meat_broth", FrameType.TASK)
                    .save(saver, id("main/braised_meat_broth"));
            Advancement rougamo = branch(braisedMeatBroth, ModItems.ROUGAMO.get(), "main/rougamo", FrameType.TASK)
                    .save(saver, id("main/rougamo"));
            branch(rougamo, ModItems.HAOHUA_ROUGAMO.get(), "main/haohua_rougamo", FrameType.CHALLENGE)
                    .save(saver, id("main/haohua_rougamo"));
        }

        private static Advancement.Builder branch(Advancement parent, ItemLike icon, String path, FrameType type) {
            return Advancement.Builder.advancement()
                    .parent(parent)
                    .display(icon, title(path), description(path), null, type, true, true, false)
                    .addCriterion("has_" + path.replace('/', '_'), InventoryChangeTrigger.TriggerInstance.hasItems(icon));
        }

        private static Component title(String path) {
            return Component.translatable(key(path) + ".title");
        }

        private static Component description(String path) {
            return Component.translatable(key(path) + ".description");
        }

        private static String key(String path) {
            return "advancements." + HomecookedDelight.MODID + "." + path.replace('/', '.');
        }

        private static String id(String path) {
            return HomecookedDelight.MODID + ":" + path;
        }
    }
}