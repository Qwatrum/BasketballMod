package de.qwatrum.basketball;

import de.qwatrum.basketball.block.ModBlocks;
import de.qwatrum.basketball.block.entity.ModBlockEntities;
import de.qwatrum.basketball.bossbar.ModStatusBar;
import de.qwatrum.basketball.coach.CoachAnswer;
import de.qwatrum.basketball.creativemodetab.ModCreativeModeTabs;
import de.qwatrum.basketball.entity.ModEntities;
import de.qwatrum.basketball.entity.custom.BasketballEntity;
import de.qwatrum.basketball.entity.custom.CoachEntity;
import de.qwatrum.basketball.item.ModItems;
import de.qwatrum.basketball.menu.ModMenuTypes;
import de.qwatrum.basketball.networking.ModPackets;
import de.qwatrum.basketball.sound.ModSounds;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.animal.cow.Cow;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.BellBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;

import java.util.Random;

public class Basketball implements ModInitializer {

    public static String MOD_ID = "basketball";
    private long prevTime = 0;

    @Override
    public void onInitialize() {

        ModCreativeModeTabs.registerModCreativeModeTabs();
        ModBlocks.registerModBlocks();
        ModItems.registerModItems();
        ModEntities.registerModEntities();
        ModPackets.registerPackets();
        ModStatusBar.register();
        ModSounds.registerSounds();
        ModBlockEntities.registerBlockEntities();
        ModMenuTypes.registerModMenuTypes();
        
        FabricDefaultAttributeRegistry.register(ModEntities.BASKETBALL, BasketballEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.COACH, CoachEntity.createAttributes());

        UseItemCallback.EVENT.register(((player, level, interactionHand) -> {
            if (player.getActiveItem().getItem() == ModItems.BASKETBALL) {
                if (!player.isCreative()) {
                    player.getActiveItem().setCount(0);
                }

                BasketballEntity basketball = ModEntities.BASKETBALL.create(level, EntitySpawnReason.EVENT);

                Vec3 shooting_movement = player.getLookAngle();
                Random random = new Random();
                double scale = 1.0d;
                if (player.isCrouching()) {
                    scale = 0.5d;
                }
                if (player.isJumping()) {
                    scale *= (random.nextDouble(1.5d) + 0.7d);
                }
                shooting_movement = shooting_movement.scale(scale);
                shooting_movement = shooting_movement.add(player.getKnownMovement());

                basketball.setDeltaMovement(shooting_movement);

                basketball.setPos(player.getEyePosition().add(0, -0.5, 0).add(player.getLookAngle()));

                level.addFreshEntity(basketball);

                return InteractionResult.SUCCESS;
            } else if (player.getActiveItem().getItem() == ModItems.WHISTLE) {
                player.level().playLocalSound(player.getOnPos().above(), ModSounds.WHISTLE_BLOW, SoundSource.PLAYERS, 2.0f, 1.0f, true);
                return InteractionResult.SUCCESS;
            }

            return InteractionResult.PASS;
        }));

        AttackEntityCallback.EVENT.register(((player, level, interactionHand, entity, entityHitResult) -> {
            if (entity instanceof Player) {
                Player player_entity = (Player) entity;

                if (player_entity.getActiveItem().getItem() == ModItems.BASKETBALL) {
                    ItemStack basketball = player_entity.getActiveItem();
                    player_entity.getActiveItem().setCount(0);

                    if (player.getInventory().getFreeSlot() == -1) {
                        Block.popResource(level, entity.getOnPos(), basketball);
                    } else {
                        player.addItem(basketball);
                    }

                    return InteractionResult.SUCCESS;

                }

            }

            return InteractionResult.PASS;
        }));

        UseEntityCallback.EVENT.register(((player, level, interactionHand, entity, entityHitResult) -> {
            if (entity.getType() == ModEntities.BASKETBALL) {
                entity.discard();

                ItemStack basketball = ModItems.BASKETBALL.getDefaultInstance();
                if (player.getInventory().getFreeSlot() == -1) {
                    Block.popResource(level, entity.getOnPos(), basketball);
                } else {
                    player.addItem(basketball);
                }

                return InteractionResult.SUCCESS;
            } else if (entity.getType() == ModEntities.COACH) {
                if (prevTime == 0 || level.getGameTime()-prevTime>10) {
                    player.sendSystemMessage(
                            Component.literal(CoachAnswer.getAnswer())
                    );
                    prevTime = level.getGameTime();

                }

                return InteractionResult.SUCCESS;
            } else if (entity.getType() == EntityTypes.VILLAGER) {
                CoachEntity coachEntity = ModEntities.COACH.create(level, EntitySpawnReason.EVENT);
                coachEntity.setPos(entity.position());
                coachEntity.setSpeed(0.25f);
                entity.discard();


                level.addFreshEntity(coachEntity);
                return InteractionResult.SUCCESS;
            }

            return InteractionResult.PASS;
        }));

    }
}
