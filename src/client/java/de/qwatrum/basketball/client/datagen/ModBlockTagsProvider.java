package de.qwatrum.basketball.client.datagen;

import de.qwatrum.basketball.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        builder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.BACKBOARD_BLOCK.properties().blockId())
                .add(ModBlocks.GAMECLOCK_BLOCK.properties().blockId())
                .add(ModBlocks.SHOTCLOCK_BLOCK.properties().blockId())
                .add(ModBlocks.POINTS_COUNTER_BLOCK.properties().blockId())
                .add(ModBlocks.RIM_BLOCK.properties().blockId());

        builder(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.FLOOR_BLOCK.properties().blockId())
                .add(ModBlocks.SHOEMAKER.properties().blockId());

    }
}
