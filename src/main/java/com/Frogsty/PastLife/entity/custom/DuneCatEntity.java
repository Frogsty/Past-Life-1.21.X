package com.Frogsty.PastLife.entity.custom;

import com.Frogsty.PastLife.entity.ModEntities;
import com.Frogsty.PastLife.item.ModItems;
import io.netty.util.Timeout;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;


public class DuneCatEntity extends TamableAnimal{
    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;
    private SitWhenOrderedToGoal sitGoal;
    public final AnimationState sittingAnimationState = new AnimationState();

    public DuneCatEntity(EntityType<? extends TamableAnimal> pEntityType, Level pLevel) {super(pEntityType, pLevel);
    }

    @Override
    protected void registerGoals(){

        this.sitGoal = new SitWhenOrderedToGoal(this);

        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new WaterAvoidingRandomStrollGoal(this,1.0));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(3, new TemptGoal(this, 1.15, stack -> stack.is(ModItems.MUMMY_FISH.get()), false));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(4, new FollowOwnerGoal(this, 1.0D, 10.0F, 2.0F));
        this.goalSelector.addGoal(5, new SitWhenOrderedToGoal(this));

        this.goalSelector.addGoal(1, this.sitGoal);


    }
    public static AttributeSupplier.Builder createAttributes(){
        return Mob.createLivingAttributes()
                .add(Attributes.MAX_HEALTH,10D)
                .add(Attributes.MOVEMENT_SPEED,0.30D)
                .add(Attributes.FOLLOW_RANGE,30D);


    }


    @Override
    public boolean isFood(ItemStack pStack) {
        return false;
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel pLevel, AgeableMob pOtherParent) {
        return ModEntities.DUNE_CAT.get().create(pLevel);
    }
    private void setupAnimationStates() {
        if (this.isOrderedToSit()) {
            this.idleAnimationState.stop();
            if (!this.sittingAnimationState.isStarted()) {
                this.sittingAnimationState.start(this.tickCount);
            }
        } else {
            this.sittingAnimationState.stop();
            if (this.idleAnimationTimeout <= 0) {
                this.idleAnimationTimeout = 40;
                this.idleAnimationState.start(this.tickCount);
            } else {
                --this.idleAnimationTimeout;
            }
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
    public void die(DamageSource cause) {
        super.die(cause);

        if (this.random.nextFloat() < 0.60f) {
            this.spawnAtLocation(Items.GOLD_INGOT);
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        if (itemstack.is(ModItems.MUMMY_FISH.get())) {
            if (!player.getAbilities().instabuild) {
                itemstack.shrink(1);
            }

            if (this.level().random.nextInt(3) == 0) {
                this.tame(player);
                this.level().broadcastEntityEvent(this, (byte)7);
            } else {
                this.level().broadcastEntityEvent(this, (byte)6);
            }

            return InteractionResult.SUCCESS;
        } else if (this.isTame() && this.isOwnedBy(player) && itemstack.isEmpty()) {
            this.setOrderedToSit(!this.isOrderedToSit());
            return InteractionResult.SUCCESS;
        }

        return super.mobInteract(player, hand);
    }
}


