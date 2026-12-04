package de.qwatrum.basketball.block.entity;

import de.qwatrum.basketball.Basketball;
import de.qwatrum.basketball.block.ModBlocks;
import de.qwatrum.basketball.block.entity.custom.ShoemakerBlockEntity;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.CrafterBlockEntity;

public class ModBlockEntities {
    public static final BlockEntityType<ShoemakerBlockEntity> SHOEMAKER_BE = register("shoemaker_be", ShoemakerBlockEntity::new, ModBlocks.SHOEMAKER);
    private static <T extends BlockEntity> BlockEntityType<T> register(
            String name,
            FabricBlockEntityTypeBuilder.Factory<? extends T> entityFactory,
            Block... blocks
    ) {
        Identifier id = Identifier.fromNamespaceAndPath(Basketball.MOD_ID, name);

        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id, FabricBlockEntityTypeBuilder.<T>create(entityFactory, blocks).build());
    }

    public static void registerBlockEntities() {

    }
}
