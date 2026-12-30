package com.chenjdy.homecooked_delight.init;

import com.chenjdy.homecooked_delight.HomecookedDelight;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import vectorwing.farmersdelight.common.block.RotatedFeastBlock;

import java.util.Arrays;
import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, HomecookedDelight.MODID);

    // 卤肉汤
    private static final VoxelShape[] POT_SHAPES = constantShapes(Block.box(2.0D, 0.0D, 2.0D, 14.0D, 6.0D, 14.0D));
    public static final RegistryObject<RotatedFeastBlock> BRAISED_MEAT_BROTH = registerBlock("braised_meat_broth",
            () -> new RotatedFeastBlock(Block.Properties.copy(Blocks.STONE), ModItems.BOWL_BRAISING_SAUCE, true, POT_SHAPES, null));
    // 土豆炖鸡块
    public static final RegistryObject<RotatedFeastBlock> PETATO_CHICKEN = registerBlock("petato_chicken",
            () -> new RotatedFeastBlock(Block.Properties.copy(Blocks.STONE), ModItems.BOWL_OF_POTATO_CHICKEN, true, POT_SHAPES, null));
    // 大锅菜
    private static final VoxelShape[] FULL_SHAPES = constantShapes(Shapes.block());
    public static final RegistryObject<RotatedFeastBlock> DAGUOCAI = registerBlock("daguocai",
            () -> new RotatedFeastBlock(Block.Properties.copy(Blocks.CAULDRON), ModItems.BOWL_DAGUOCAI, true, FULL_SHAPES, null));

    private static VoxelShape[] constantShapes(VoxelShape shape) {
        VoxelShape[] shapes = new VoxelShape[5];
        Arrays.fill(shapes, shape);
        return shapes;
    }

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }
}