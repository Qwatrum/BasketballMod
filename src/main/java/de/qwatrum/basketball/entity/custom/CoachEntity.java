package de.qwatrum.basketball.entity.custom;

import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class CoachEntity extends PathfinderMob {

    public final AnimationState idleAnimationState = new AnimationState();

    public CoachEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new WaterAvoidingRandomStrollGoal(this, 0.5f));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 6f));
    }

    @Override
    public void tick() {
        super.tick();

    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 20d)
                .add(Attributes.MOVEMENT_SPEED, 0.25d)
                .add(Attributes.SAFE_FALL_DISTANCE, 3d)
                .add(Attributes.TEMPT_RANGE, 0d)
                .add(Attributes.FOLLOW_RANGE, 0d)
                .add(Attributes.SCALE, 1d);
    }
}