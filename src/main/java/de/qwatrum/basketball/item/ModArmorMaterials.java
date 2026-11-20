package de.qwatrum.basketball.item;

import de.qwatrum.basketball.Basketball;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.EquipmentAsset;

public class ModArmorMaterials {

    public static final ResourceKey<? extends Registry<EquipmentAsset>> REGISTRY_KEY = ResourceKey.createRegistryKey(Identifier.withDefaultNamespace("equipment_asset"));

    public static final ResourceKey<EquipmentAsset> BASKETBALL_KEY = ResourceKey.create(REGISTRY_KEY, Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "basketball"));

    public static final ArmorMaterial BASKETBALL_ARMOR_MATERIAL = new ArmorMaterial(750,
            ArmorMaterials.makeDefense(1, 1, 2, 1, 7),
            1, SoundEvents.ARMOR_EQUIP_LEATHER, 2, 0, ItemTags.REPAIRS_LEATHER_ARMOR, BASKETBALL_KEY);
}
