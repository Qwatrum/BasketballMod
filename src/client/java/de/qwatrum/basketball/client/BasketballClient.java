package de.qwatrum.basketball.client;

import de.qwatrum.basketball.entity.ModEntities;
import de.qwatrum.basketball.client.entity.BasketballModel;
import de.qwatrum.basketball.client.entity.BasketballRenderer;
import de.qwatrum.basketball.client.entity.ModModelLayerLocations;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class BasketballClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        ModelLayerRegistry.registerModelLayer(ModModelLayerLocations.BASKETBALL, BasketballModel::createBodyLayer);
        EntityRenderers.register(ModEntities.BASKETBALL, BasketballRenderer::new);
    }
}
