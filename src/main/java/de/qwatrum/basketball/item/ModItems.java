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
import net.minecraft.world.item.equipment.ArmorType;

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

    public static final Item WHISTLE = registerItem("whistle",
            properties -> new Item(properties
                    .stacksTo(1)
            ));

    public static final Item REFEREE_CHESTPLATE = registerItem("referee_chestplate",
            properties -> new Item(properties
                    .humanoidArmor(ModArmorMaterials.BASKETBALL_ARMOR_MATERIAL, ArmorType.CHESTPLATE)
            ));
    public static final Item REFEREE_LEGGINGS = registerItem("referee_leggings",
            properties -> new Item(properties
                    .humanoidArmor(ModArmorMaterials.BASKETBALL_ARMOR_MATERIAL, ArmorType.LEGGINGS)
            ));
    public static final Item REFEREE_BOOTS = registerItem("referee_boots",
            properties -> new Item(properties
                    .humanoidArmor(ModArmorMaterials.BASKETBALL_ARMOR_MATERIAL, ArmorType.BOOTS)
            ));

    public static final Item SHOES_BOOTS = registerItem("shoes_boots",
            properties -> new Item(properties
                    .humanoidArmor(ModArmorMaterials.BASKETBALL_ARMOR_MATERIAL, ArmorType.BOOTS)
            ));

    public static final Item SHOE_LEATHER = registerItem("shoe_leather",
            properties -> new Item(properties
                    .stacksTo(64)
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
