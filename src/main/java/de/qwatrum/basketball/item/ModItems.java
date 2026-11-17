package de.qwatrum.basketball.item;

import de.qwatrum.basketball.Basketball;
import de.qwatrum.basketball.entity.ModEntities;
import de.qwatrum.basketball.food.ModFoods;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.*;

import java.util.function.Function;

public class ModItems {

    public static final Item BASKETBALL = registerItem("basketball",
            properties -> new SpawnEggItem(properties
                    .stacksTo(1)
                    .spawnEgg(ModEntities.BASKETBALL)

            ));

    public static final Item CRAFTORADE = registerItem("craftorade",
            properties -> new Item(properties
                    .food(ModFoods.CRAFTORADE, ModFoods.CRAFTORADE_CONSUMABLE)
                    .stacksTo(1)
            ));

    public static final Item WHISTLE = registerItem("whistle", properties ->
            new Item(properties
                    .stacksTo(1)
            ));

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Basketball.MOD_ID, name), function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Basketball.MOD_ID, name)))));
    }
    public static void registerModItems() {

        /*
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
            output.accept(BASKETBALL);
        });
         */
    }
}
