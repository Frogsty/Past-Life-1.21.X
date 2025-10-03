package com.Frogsty.PastLife.entity.custom;

import com.Frogsty.PastLife.entity.ModEntities;
import com.Frogsty.PastLife.entity.MummyVariant;
import com.Frogsty.PastLife.entity.ai.MummyAttackGoal;
import com.Frogsty.PastLife.item.ModItems;
import net.minecraft.Util;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.util.GoalUtils;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Drowned;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.ZombifiedPiglin;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.Nullable;

public class MummyEntity extends Monster {



    private static final EntityDataAccessor<Integer> VARIANT =
            SynchedEntityData.defineId(MummyEntity.class, EntityDataSerializers.INT);

    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;
    public final AnimationState attackAnimationState = new AnimationState();
    public int attackAnimationTimeout = 0;


    public MummyEntity(EntityType<? extends Monster> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new MummyAttackGoal(this, 1.0D, true));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        this.addBehaviourGoals();
    }
    protected void addBehaviourGoals() {
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(5, new NearestAttackableTargetGoal<>(this, AbstractVillager.class, false));
        this.targetSelector.addGoal(6, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
        this.targetSelector.addGoal(7, new HurtByTargetGoal(this).setAlertOthers(ZombifiedPiglin.class));
        this.goalSelector.addGoal(8, new WaterAvoidingRandomStrollGoal(this, 1.0));


    }


    public static AttributeSupplier.Builder createAttributes(){
        return Mob.createLivingAttributes()
                .add(Attributes.MAX_HEALTH,15D)
                .add(Attributes.MOVEMENT_SPEED,0.23D)
                .add(Attributes.FOLLOW_RANGE,40D)
                .add(Attributes.ATTACK_DAMAGE,3D);


    }



    @Override
    public boolean isAggressive() {
        return true;}
    @Override
    public void setTarget(@Nullable LivingEntity theTarget) {
        super.setTarget(theTarget);

        if (theTarget!= null) {
            this.setAggressive(true);
        }
    }
    @Override
    public boolean doHurtTarget(Entity target) {
        boolean flag = super.doHurtTarget(target);
        if (flag && this.level().isClientSide) {
            this.attackAnimationState.start(this.tickCount);
        }
        return flag;
    }
    @Override
    public boolean canAttackType(EntityType<?> type) {
        return true;
    }
    @Override
    public void die(DamageSource cause) {
        super.die(cause);

        if (this.random.nextFloat() < 0.20f) {
            this.spawnAtLocation(ModItems.ANCIENT_BANDAGE.get());
        }
        if (this.random.nextFloat() < 0.80f) {
            this.spawnAtLocation(Items.ROTTEN_FLESH);
        }
        if (this.random.nextFloat() < 0.5f) {
            this.spawnAtLocation(ModItems.GOLDEN_KHOPESH.get());
        }
        if (!this.level().isClientSide) {
            for (int i = 0; i < 5; i++) {
                ScarabEntity scarab = new ScarabEntity(ModEntities.SCARAB.get(), this.level());
                scarab.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), 0.0F);
                this.level().addFreshEntity(scarab);
            }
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
    protected void defineSynchedData(SynchedEntityData.Builder pBuilder) {
        super.defineSynchedData(pBuilder);
        pBuilder.define(VARIANT, 0);
    }

    private int getTypeVariant() {
        return this.entityData.get(VARIANT);
    }

    public MummyVariant getVariant() {
        return MummyVariant.byId(this.getTypeVariant() & 255);
    }

    private void setVariant(MummyVariant variant) {
        this.entityData.set(VARIANT, variant.getId() & 255);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag pCompound) {
        super.addAdditionalSaveData(pCompound);
        pCompound.putInt("Variant", this.getTypeVariant());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag pCompound) {
        super.readAdditionalSaveData(pCompound);
        this.entityData.set(VARIANT, pCompound.getInt("Variant"));
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor pLevel, DifficultyInstance pDifficulty,
                                        MobSpawnType pSpawnType, @Nullable SpawnGroupData pSpawnGroupData) {
        MummyVariant variant = Util.getRandom(MummyVariant.values(), this.random);
        this.setVariant(variant);
        return super.finalizeSpawn(pLevel, pDifficulty, pSpawnType, pSpawnGroupData);
    }

}
