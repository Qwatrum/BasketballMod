package de.qwatrum.basketball.menu;

import de.qwatrum.basketball.Basketball;
import de.qwatrum.basketball.menu.custom.ShoemakerMenu;
import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.MenuType;

public class ModMenuTypes {
    public static final MenuType<ShoemakerMenu> SHOEMAKER_MENU = Registry.register(BuiltInRegistries.MENU, Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "shoemaker_menu"), new ExtendedMenuType<>(ShoemakerMenu::new, BlockPos.STREAM_CODEC));

    public static void registerModMenuTypes() {

    }
}
