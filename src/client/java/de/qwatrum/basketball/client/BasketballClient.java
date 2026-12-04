package de.qwatrum.basketball.client;

import de.qwatrum.basketball.client.entity.*;
import de.qwatrum.basketball.client.menu.custom.ShoemakerScreen;
import de.qwatrum.basketball.entity.ModEntities;
import de.qwatrum.basketball.client.keymapping.ModKeyMappings;
import de.qwatrum.basketball.menu.ModMenuTypes;
import de.qwatrum.basketball.networking.packet.TestPayloadC2S;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.Arrays;
import java.util.Objects;

public class BasketballClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        ModelLayerRegistry.registerModelLayer(ModModelLayerLocations.BASKETBALL, BasketballModel::createBodyLayer);
        EntityRenderers.register(ModEntities.BASKETBALL, BasketballRenderer::new);
        ModelLayerRegistry.registerModelLayer(ModModelLayerLocations.COACH, CoachModel::createBodyLayer);
        EntityRenderers.register(ModEntities.COACH, CoachRenderer::new);

        MenuScreens.register(ModMenuTypes.SHOEMAKER_MENU, ShoemakerScreen::new);

        ModKeyMappings.registerModKeyMappings();

        ClientTickEvents.END_CLIENT_TICK.register(BasketballClient::onEndTick);
    }

    public static void onEndTick(Minecraft client) {
        while(ModKeyMappings.BASKETBALL_KEYMAPPING.consumeClick()) {


            HitResult hit = client.hitResult;

            if (hit != null && hit.getType() == HitResult.Type.BLOCK) {
                BlockHitResult blockHit = (BlockHitResult) hit;
                BlockPos targetPos = blockHit.getBlockPos();


                String[] blockNames = {"Net"};
                if (Arrays.stream(blockNames).anyMatch(i -> {
                    assert client.level != null;
                    return Objects.equals(i, client.level.getBlockState(targetPos).getBlock().getName().getString());
                })) {
                    ClientPlayNetworking.send(new TestPayloadC2S("basketball", targetPos.getX(), targetPos.getY()+1.0, targetPos.getZ()));
                }
            }


        }
    }
}
