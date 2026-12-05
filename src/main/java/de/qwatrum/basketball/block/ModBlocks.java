package de.qwatrum.basketball.block;

import de.qwatrum.basketball.Basketball;
import de.qwatrum.basketball.block.custom.*;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.awt.*;
import java.util.function.Function;

public class ModBlocks {

    public static final Block RIM_BLOCK = registerBlock("rim_block", properties -> new RimBlock(properties
            .strength(2f)
            .requiresCorrectToolForDrops()
    ));

    public static final Block BACKBOARD_BLOCK = registerBlock("backboard_block", properties -> new BackboardBlock(properties
            .strength(2f)
            .requiresCorrectToolForDrops()
    ));

    public static final Block NET_BLOCK = registerBlock("net_block", properties -> new NetBlock(properties
            .strength(2f)
    ));

    public static final Block FLOOR_BLOCK = registerBlock("floor_block", properties -> new Block(properties
            .strength(3f)
            .ignitedByLava()
            .jumpFactor(1.1f)
            .sound(SoundType.WOOD)
            .requiresCorrectToolForDrops()
    ));


    public static final Block POINTS_COUNTER_BLOCK = registerBlock("pointscounter_block", properties -> new PointsCounterBlock(properties
            .strength(2f)
            .requiresCorrectToolForDrops()
    ));

    public static final Block SHOTCLOCK_BLOCK = registerBlock("shotclock_block", properties -> new ShotclockBlock(properties
            .strength(2f)
            .requiresCorrectToolForDrops()
    ));

    public static final Block GAMECLOCK_BLOCK = registerBlock("gameclock_block", properties -> new GameclockBlock(properties
            .strength(2f)
            .requiresCorrectToolForDrops()
    ));

    public static final Block SHOEMAKER = registerBlock("shoemaker", properties -> new ShoeMakerBlock(properties
            .strength(3f)
            .requiresCorrectToolForDrops()
    ));

    public static void registerModBlocks() {

    }

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Basketball.MOD_ID, name))));

        registerBlockItem(name, toRegister);

        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(Basketball.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Basketball.MOD_ID, name), new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Basketball.MOD_ID, name)))));

    }
}
