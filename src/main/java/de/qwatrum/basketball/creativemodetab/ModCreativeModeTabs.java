package de.qwatrum.basketball.creativemodetab;

import de.qwatrum.basketball.Basketball;
import de.qwatrum.basketball.block.ModBlocks;
import de.qwatrum.basketball.item.ModItems;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTabs {

    public static final CreativeModeTab BASKETBALL_ITEM_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "basketball_items"),
            FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.BASKETBALL))
                    .title(Component.translatable("creativemodetab.basketball.basketball_items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.BASKETBALL);
                        output.accept(ModItems.CRAFTORADE);
                        output.accept(ModItems.WHISTLE);
                        output.accept(ModItems.REFEREE_CHESTPLATE);
                        output.accept(ModItems.REFEREE_LEGGINGS);
                        output.accept(ModItems.REFEREE_BOOTS);
                        output.accept(ModItems.SHOE_LEATHER);
                        output.accept(ModItems.SHOES_BOOTS);
                        output.accept(ModBlocks.RIM_BLOCK);
                        output.accept(ModBlocks.NET_BLOCK);
                        output.accept(ModBlocks.BACKBOARD_BLOCK);
                        output.accept(ModBlocks.FLOOR_BLOCK);
                        output.accept(ModBlocks.POINTS_COUNTER_BLOCK);
                        output.accept(ModBlocks.SHOTCLOCK_BLOCK);
                        output.accept(ModBlocks.GAMECLOCK_BLOCK);
                        output.accept(ModBlocks.SHOEMAKER);
                    })
                    .build()

    );

    public static void registerModCreativeModeTabs() {

    }
}
