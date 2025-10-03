package com.Frogsty.PastLife.entity.custom;

import com.Frogsty.PastLife.entity.ModEntities;
import com.Frogsty.PastLife.item.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.ZombifiedPiglin;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;

import java.util.List;

import static org.openjdk.nashorn.internal.objects.NativeWeakSet.add;

public class ScarabEntity extends Monster {
    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;

    public ScarabEntity(EntityType<? extends Monster> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0D, true));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this,1.0));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(0, new HurtByTargetGoal(this).setAlertOthers(ScarabEntity.class));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(5, new NearestAttackableTargetGoal<>(this, AbstractVillager.class, false));
        this.targetSelector.addGoal(6, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));


    }

    public static AttributeSupplier.Builder createAttributes(){
        return Mob.createLivingAttributes()
                .add(Attributes.MAX_HEALTH,6D)
                .add(Attributes.MOVEMENT_SPEED,0.30D)
                .add(Attributes.FOLLOW_RANGE,30D)
                .add(Attributes.ATTACK_DAMAGE,1D);


    }
    @Override
    public boolean isAggressive() {
        return true;
    }
    @Override
    public void setTarget(@Nullable LivingEntity theTarget) {
        super.setTarget(theTarget);

        if (theTarget!= null) {
            this.setAggressive(true);
        }
    }
    @Override
    public boolean canAttackType(EntityType<?> type) {
        return true;
    }


    @Override
    public void die(DamageSource cause) {
        super.die(cause);

        if (this.random.nextFloat() < 0.60f) {
            this.spawnAtLocation(ModItems.SCARAB.get());
        }
    }

    private void setupAnimationStates() {
        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 40;
            this.idleAnimationState.start(this.tickCount);
        }else{
            --this.idleAnimationTimeout;
        }
    }

    @Override
    public void tick() {
        super.tick();

        if (this.level().isClientSide()){
            this.setupAnimationStates();
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        boolean result = super.hurt(source, amount);

        if (!this.level().isClientSide() && source.getEntity() instanceof LivingEntity attacker) {
            List<ScarabEntity> nearbyScarabs = this.level().getEntitiesOfClass(
                    ScarabEntity.class,
                    this.getBoundingBox().inflate(20.0D)
            );

            for (ScarabEntity scarab : nearbyScarabs) {
                if (scarab != this && !scarab.isDeadOrDying()) {
                    scarab.setTarget(attacker);
                    scarab.setAggressive(true);
                }
            }
        }

        return result;
    }



}
