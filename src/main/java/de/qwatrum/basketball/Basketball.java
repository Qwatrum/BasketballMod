package de.qwatrum.basketball;

import de.qwatrum.basketball.entity.ModEntities;
import de.qwatrum.basketball.entity.custom.BasketballEntity;
import de.qwatrum.basketball.item.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.phys.Vec3;

import java.util.Random;

public class Basketball implements ModInitializer {

    public static String MOD_ID = "basketball";

    @Override
    public void onInitialize() {

        ModItems.registerModItems();
        ModEntities.registerModEntities();

        FabricDefaultAttributeRegistry.register(ModEntities.BASKETBALL, BasketballEntity.createAttributes());

        UseItemCallback.EVENT.register(((player, level, interactionHand) -> {
            if (player.getActiveItem().getItem() == ModItems.BASKETBALL) {
                if (!player.isCreative()) {
                    player.getActiveItem().setCount(0);
                }

                BasketballEntity basketball = ModEntities.BASKETBALL.create(level, EntitySpawnReason.EVENT);

                Vec3 shooting_movement = player.getLookAngle();
                Random random = new Random();
                shooting_movement.scale((random.nextDouble()+0.5) * ((player.isShiftKeyDown()) ? 20.0: 10.0));
                shooting_movement.add(player.getKnownMovement());

                basketball.setDeltaMovement(shooting_movement);

                basketball.setPos(player.getEyePosition().add(0, -0.5, 0));

                level.addFreshEntity(basketball);

                return InteractionResult.SUCCESS;
            }

            return InteractionResult.PASS;
        }));
    }
}
