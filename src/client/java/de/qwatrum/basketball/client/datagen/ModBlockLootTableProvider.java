package de.qwatrum.basketball.client.datagen;

import de.qwatrum.basketball.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {

        dropSelf(ModBlocks.BACKBOARD_BLOCK);
        dropSelf(ModBlocks.SHOEMAKER);
        dropSelf(ModBlocks.GAMECLOCK_BLOCK);
        dropSelf(ModBlocks.SHOTCLOCK_BLOCK);
        dropSelf(ModBlocks.POINTS_COUNTER_BLOCK);
        dropSelf(ModBlocks.FLOOR_BLOCK);
        dropSelf(ModBlocks.RIM_BLOCK);

    }
}
