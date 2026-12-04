package de.qwatrum.basketball.networking;

import de.qwatrum.basketball.bossbar.ModStatusBar;
import de.qwatrum.basketball.entity.ModEntities;
import de.qwatrum.basketball.entity.custom.BasketballEntity;
import de.qwatrum.basketball.item.ModItems;
import de.qwatrum.basketball.networking.packet.TestPayloadC2S;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class ServerboundPackets {
    public static void handleTestPayload(TestPayloadC2S testPayloadC2S, ServerPlayNetworking.Context context) {
        if (testPayloadC2S.name().equals("basketball")) {
            Player player = context.player();
            if (player.getActiveItem().getItem() == ModItems.BASKETBALL) {
                if (player.getItemBySlot(EquipmentSlot.FEET).getItem().getDefaultInstance().getItem() == ModItems.SHOES_BOOTS.getDefaultInstance().getItem()) {
                    if (!ModStatusBar.hasBar(context.player())) {

                        ModStatusBar.startBar(context.player(), "Stamina Refresh");
                        player.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 100, 0, false, false, false));
                        player.getActiveItem().setCount(0);

                        BlockPos startPos = BlockPos.containing(player.getEyePosition().add(0, -0.5, 0).add(player.getLookAngle()).add(player.getLookAngle()));
                        double dx = testPayloadC2S.x() - startPos.getX();
                        double dy = testPayloadC2S.y()+0.5 - startPos.getY();
                        double dz = testPayloadC2S.z() - startPos.getZ();
                        double d = Math.sqrt(dx*dx + dz*dz);
                        double g = 18;
                        double t = 0.6*Math.sqrt(Math.sqrt(d));
                        Vec3 basketballVelocity = Vec3.ZERO;
                        basketballVelocity = basketballVelocity.add((dx/t), ((dy+0.5*g*t*t)/t), (dz/t)).scale(0.064);
                        BasketballEntity basketball = ModEntities.BASKETBALL.spawn(context.player().level(), startPos, EntitySpawnReason.TRIGGERED);

                        basketball.setDeltaMovement(basketballVelocity);
                    } else {
                        ModStatusBar.startBar(context.player(), "!! Stamina Refresh !!");
                        player.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 200, 3, false, false, false));
                    }
                }
            }
        }
    }
}
