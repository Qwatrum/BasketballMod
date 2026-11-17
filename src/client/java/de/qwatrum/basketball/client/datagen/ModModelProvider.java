package de.qwatrum.basketball.client.datagen;

import de.qwatrum.basketball.block.ModBlocks;
import de.qwatrum.basketball.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;

public class ModModelProvider extends FabricModelProvider {


    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {

        blockModelGenerators.createNonTemplateModelBlock(ModBlocks.RIM_BLOCK);
        blockModelGenerators.createNonTemplateModelBlock(ModBlocks.BACKBOARD_BLOCK);
        blockModelGenerators.createNonTemplateModelBlock(ModBlocks.NET_BLOCK);

        blockModelGenerators.createTrivialCube(ModBlocks.FLOOR_BLOCK);

    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {

        itemModelGenerators.declareCustomModelItem(ModItems.BASKETBALL);
        itemModelGenerators.declareCustomModelItem(ModItems.CRAFTORADE);
        itemModelGenerators.declareCustomModelItem(ModItems.WHISTLE);

    }
}
