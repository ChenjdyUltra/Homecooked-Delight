package com.chenjdy.homecooked_delight.datagen.tag;

import com.chenjdy.homecooked_delight.HomecookedDelight;
import com.chenjdy.homecooked_delight.init.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.common.tag.ModTags;
import java.util.concurrent.CompletableFuture;

public class TagItem extends ItemTagsProvider {

    private static final TagKey<Item> FORGE_OIL = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("forge", "oil"));

    public TagItem(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider, CompletableFuture<TagsProvider.TagLookup<Block>> pBlockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pLookupProvider, pBlockTags, HomecookedDelight.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.Items.KNIVES).add(ModItems.TEETH_BLADE.get());
        tag(CommonTags.Items.TOOLS_KNIVES).add(ModItems.TEETH_BLADE.get());
        tag(FORGE_OIL).add(ModItems.LARD.get(), ModItems.SUNFLOWER_OIL.get());
    }
}