package de.qwatrum.basketball.client.datagen;

import de.qwatrum.basketball.Basketball;
import de.qwatrum.basketball.block.ModBlocks;
import de.qwatrum.basketball.block.custom.GameclockBlock;
import de.qwatrum.basketball.block.custom.PointsCounterBlock;
import de.qwatrum.basketball.block.custom.ShotclockBlock;
import de.qwatrum.basketball.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.equipment.trim.TrimMaterials.Palette;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ModModelProvider extends FabricModelProvider {

    private static final TextureSlot DISPLAY = TextureSlot.create("display");
    private static final TextureSlot SIDE = TextureSlot.create("side");


    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {

        blockModelGenerators.createNonTemplateModelBlock(ModBlocks.RIM_BLOCK);
        blockModelGenerators.createNonTemplateModelBlock(ModBlocks.BACKBOARD_BLOCK);
        blockModelGenerators.createNonTemplateModelBlock(ModBlocks.NET_BLOCK);

        blockModelGenerators.createTrivialCube(ModBlocks.FLOOR_BLOCK);

        ModelTemplate counterBase = new ModelTemplate(
                Optional.of(Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "block/counter_base")),
                Optional.empty(),
                DISPLAY, SIDE, TextureSlot.PARTICLE
        );
        PropertyDispatch.C1<MultiVariant, Integer> dispatch = PropertyDispatch.initial(PointsCounterBlock.SCORE);

        for (int i=0; i<=9; i++) {
            TextureMapping textures = new TextureMapping()
                    .put(DISPLAY, new Material(Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "block/counter_digit_"+i)))
                    .put(SIDE, new Material(Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "block/counter_side")))
                    .put(TextureSlot.PARTICLE, new Material(Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "block/counter_side")));

            Identifier model = counterBase.createWithSuffix(ModBlocks.POINTS_COUNTER_BLOCK, "_" + i, textures, blockModelGenerators.modelOutput);
            dispatch.select(i, BlockModelGenerators.plainVariant(model));

        }

        blockModelGenerators.blockStateOutput.accept(MultiVariantGenerator.dispatch(ModBlocks.POINTS_COUNTER_BLOCK).with(dispatch).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));


        ModelTemplate shotclockBase = new ModelTemplate(
                Optional.of(Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "block/shotclock_base")),
                Optional.empty(),
                DISPLAY, SIDE, TextureSlot.PARTICLE
        );
        PropertyDispatch.C1<MultiVariant, Integer> shotclock_dispatch = PropertyDispatch.initial(ShotclockBlock.TIME);

        for (int i=0; i<=24; i++) {
            TextureMapping textures = new TextureMapping()
                    .put(DISPLAY, new Material(Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "block/shotclock_digit_"+i)))
                    .put(SIDE, new Material(Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "block/shotclock_side")))
                    .put(TextureSlot.PARTICLE, new Material(Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "block/shotclock_side")));

            Identifier model = shotclockBase.createWithSuffix(ModBlocks.SHOTCLOCK_BLOCK, "_" + i, textures, blockModelGenerators.modelOutput);
            shotclock_dispatch.select(i, BlockModelGenerators.plainVariant(model));

        }

        blockModelGenerators.blockStateOutput.accept(MultiVariantGenerator.dispatch(ModBlocks.SHOTCLOCK_BLOCK).with(shotclock_dispatch).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));


        ModelTemplate gameclockBase = new ModelTemplate(
                Optional.of(Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "block/gameclock_base")),
                Optional.empty(),
                DISPLAY, SIDE, TextureSlot.PARTICLE
        );
        PropertyDispatch.C1<MultiVariant, Integer> gameclock_dispatch = PropertyDispatch.initial(GameclockBlock.TIME);

        for (int i=0; i<=9; i++) {
            TextureMapping textures = new TextureMapping()
                    .put(DISPLAY, new Material(Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "block/gameclock_digit_"+i)))
                    .put(SIDE, new Material(Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "block/gameclock_side")))
                    .put(TextureSlot.PARTICLE, new Material(Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "block/gameclock_side")));

            Identifier model = gameclockBase.createWithSuffix(ModBlocks.GAMECLOCK_BLOCK, "_" + i, textures, blockModelGenerators.modelOutput);
            gameclock_dispatch.select(i, BlockModelGenerators.plainVariant(model));

        }

        blockModelGenerators.blockStateOutput.accept(MultiVariantGenerator.dispatch(ModBlocks.GAMECLOCK_BLOCK).with(gameclock_dispatch).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));

        blockModelGenerators.createHorizontallyRotatedBlock(ModBlocks.SHOEMAKER, TexturedModel.ORIENTABLE);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {

        itemModelGenerators.declareCustomModelItem(ModItems.BASKETBALL);
        itemModelGenerators.declareCustomModelItem(ModItems.CRAFTORADE);
        itemModelGenerators.declareCustomModelItem(ModItems.WHISTLE);
        itemModelGenerators.generateFlatItem(ModItems.SHOE_LEATHER, ModelTemplates.FLAT_ITEM);

        Map<Palette, Palette> map = new HashMap<>();
        itemModelGenerators.generateTrimmableItem(ModItems.REFEREE_CHESTPLATE, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false, map);
        itemModelGenerators.generateTrimmableItem(ModItems.REFEREE_LEGGINGS, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false, map);
        itemModelGenerators.generateTrimmableItem(ModItems.REFEREE_BOOTS, ItemModelGenerators.TRIM_PREFIX_BOOTS, false, map);
        itemModelGenerators.generateTrimmableItem(ModItems.SHOES_BOOTS, ItemModelGenerators.TRIM_PREFIX_BOOTS, false, map);


    }
}
