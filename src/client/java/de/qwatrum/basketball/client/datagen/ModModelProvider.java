package de.qwatrum.basketball.client.datagen;

import de.qwatrum.basketball.block.ModBlocks;
import de.qwatrum.basketball.item.ModArmorMaterials;
import de.qwatrum.basketball.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.world.item.equipment.trim.TrimMaterials.Palette;

import java.util.HashMap;
import java.util.Map;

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

        Map<Palette, Palette> map = new HashMap<>();
        itemModelGenerators.generateTrimmableItem(ModItems.REFEREE_CHESTPLATE, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false, map);
        itemModelGenerators.generateTrimmableItem(ModItems.REFEREE_LEGGINGS, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false, map);
        itemModelGenerators.generateTrimmableItem(ModItems.REFEREE_BOOTS, ItemModelGenerators.TRIM_PREFIX_BOOTS, false, map);


    }
}
