package de.qwatrum.basketball.client.entity;

import de.qwatrum.basketball.Basketball;
import de.qwatrum.basketball.entity.custom.BasketballEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class BasketballRenderer extends MobRenderer<BasketballEntity, BasketballRenderState, BasketballModel> {


    public BasketballRenderer(EntityRendererProvider.Context context) {
        super(context, new BasketballModel(context.bakeLayer(ModModelLayerLocations.BASKETBALL)), 0.45f);
    }

    @Override
    public Identifier getTextureLocation(BasketballRenderState state) {
        return Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "textures/entity/basketball/basketball.png");
    }

    @Override
    public BasketballRenderState createRenderState() {
        return new BasketballRenderState();
    }

    @Override
    public void extractRenderState(BasketballEntity entity, BasketballRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);

        state.idleAnimationState.copyFrom(entity.idleAnimationState);
    }
}
