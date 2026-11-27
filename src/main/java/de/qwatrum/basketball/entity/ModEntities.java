package de.qwatrum.basketball.entity;

import de.qwatrum.basketball.Basketball;
import de.qwatrum.basketball.entity.custom.BasketballEntity;
import de.qwatrum.basketball.entity.custom.CoachEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {

    public static final ResourceKey<EntityType<?>> BASKETBALL_KEY = ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "basketball"));
    public static final ResourceKey<EntityType<?>> COACH_KEY = ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "coach"));

    public static final EntityType<BasketballEntity> BASKETBALL = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "basketball"),
            EntityType.Builder.of(BasketballEntity::new, MobCategory.MISC).sized(0.5f, 0.5f).build(BASKETBALL_KEY));
    public static final EntityType<CoachEntity> COACH = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "coach"),
            EntityType.Builder.of(CoachEntity::new, MobCategory.MISC).sized(0.75f, 2f).build(COACH_KEY));

    public static void registerModEntities() {
        // pass
    }
}
