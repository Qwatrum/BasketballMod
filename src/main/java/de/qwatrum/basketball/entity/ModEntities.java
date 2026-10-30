package de.qwatrum.basketball.entity;

import de.qwatrum.basketball.Basketball;
import de.qwatrum.basketball.entity.custom.BasketballEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {

    public static final ResourceKey<EntityType<?>> BASKETBALL_KEY = ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "basketball"));

    public static final EntityType<BasketballEntity> BASKETBALL = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "basketball"),
            EntityType.Builder.of(BasketballEntity::new, MobCategory.MISC).sized(0.5f, 0.5f).build(BASKETBALL_KEY));

    public static void registerModEntities() {
        // pass
    }
}
