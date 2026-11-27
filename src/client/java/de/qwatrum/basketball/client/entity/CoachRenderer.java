package de.qwatrum.basketball.client.entity;

import de.qwatrum.basketball.Basketball;
import de.qwatrum.basketball.entity.custom.CoachEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class CoachRenderer extends MobRenderer<CoachEntity, CoachRenderState, CoachModel> {


    public CoachRenderer(EntityRendererProvider.Context context) {
        super(context, new CoachModel(context.bakeLayer(ModModelLayerLocations.COACH)), 0.45f);
    }

    @Override
    public Identifier getTextureLocation(CoachRenderState state) {
        return Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "textures/entity/basketball/coach.png");
    }

    @Override
    public CoachRenderState createRenderState() {
        return new CoachRenderState();
    }

    @Override
    public void extractRenderState(CoachEntity entity, CoachRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);

        state.idleAnimationState.copyFrom(entity.idleAnimationState);
    }
}