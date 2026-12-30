package com.chenjdy.homecooked_delight.datagen.model;

import com.chenjdy.homecooked_delight.HomecookedDelight;
import com.chenjdy.homecooked_delight.init.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import vectorwing.farmersdelight.common.block.FeastBlock;

public class BlockStateGenerator extends BlockStateProvider {

    public BlockStateGenerator(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, HomecookedDelight.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        feastBlock(ModBlocks.BRAISED_MEAT_BROTH.get(), "braised_meat_broth");
        feastBlock(ModBlocks.PETATO_CHICKEN.get(), "petato_chicken");
        feastBlock(ModBlocks.DAGUOCAI.get(), "daguocai");
    }

    private void feastBlock(Block block, String name) {
        getVariantBuilder(block).forAllStates(state -> {
            int servings = state.getValue(FeastBlock.SERVINGS);
            String suffix = servings == 0 ? "_leftovers" : "_stage" + (4 - servings);
            return ConfiguredModel.builder()
                    .modelFile(model("block/" + name + suffix))
                    .rotationY(horizontalY(state))
                    .build();
        });
    }

    private ModelFile model(String path) {
        return new ModelFile.UncheckedModelFile(HomecookedDelight.id(path));
    }

    private static int horizontalY(BlockState state) {
        return ((int) state.getValue(BlockStateProperties.HORIZONTAL_FACING).toYRot() + 180) % 360;
    }
}