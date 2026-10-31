package de.qwatrum.basketball.entity.custom;

import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.Level;

public class BasketballEntity extends PathfinderMob {

    public final AnimationState idleAnimationState = new AnimationState();

    public BasketballEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 10000d)
                .add(Attributes.MOVEMENT_SPEED, 0d)
                .add(Attributes.SAFE_FALL_DISTANCE, 10000d)
                .add(Attributes.TEMPT_RANGE, 0d)
                .add(Attributes.FOLLOW_RANGE, 0d)
                .add(Attributes.BOUNCINESS, 0.7d)
                .add(Attributes.FRICTION_MODIFIER, 0.02d)
                .add(Attributes.SCALE, 0.32d)
                .add(Attributes.AIR_DRAG_MODIFIER, 0.002d)
                .add(Attributes.MAX_ABSORPTION, 100d);
    }
}
