package mod.lokotess.food.entity.custom;

import mod.lokotess.food.entity.ModEntities;
import mod.lokotess.food.sound.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.chicken.Chicken;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class TurkeyEntity extends Animal {
    private static final EntityDimensions BABY_DIMENSIONS;
    public float flap;
    public float oFlap;
    public float oFlapSpeed;
    public float flapSpeed;
    public float flapping = 1.0F;
    private float nextFlap = 1.0F;

    public TurkeyEntity(EntityType<? extends Animal> entityType, Level level) {
        super((EntityType<? extends Chicken>) entityType, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.4D));
        this.goalSelector.addGoal(2, new BreedGoal(this, 1.0D));
        this.goalSelector.addGoal(3, new TemptGoal(this, 1.0D, stack -> stack.is(Items.MELON_SEEDS), false));
        this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.1D));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 6.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.TEMPT_RANGE, 16d)
                .add(Attributes.FOLLOW_RANGE, 24D);
    }

    public EntityDimensions getDefaultDimensions(Pose p_480471_) {
        return this.isBaby() ? BABY_DIMENSIONS : super.getDefaultDimensions(p_480471_);
    }

    protected boolean isFlapping() {
        return this.flyDist > this.nextFlap;
    }

    protected void onFlap() {
        this.nextFlap = this.flyDist + this.flapSpeed / 2.0F;
    }

    @Override
    public void aiStep() {
        super.aiStep();

        this.oFlap = this.flap;
        this.oFlapSpeed = this.flapSpeed;

        if (!this.onGround() && this.getDeltaMovement().y < 0.0D) {
            this.flapSpeed = (float)((double)this.flapSpeed + (this.onGround() ? -1.0D : 0.4D));
            this.flapSpeed = Mth.clamp(this.flapSpeed, 0.0F, 1.0F);

            this.flap += this.flapping * 0.5F;
        } else {
            this.flapSpeed = (float)((double)this.flapSpeed * 0.9D);
            this.flap += this.flapping * 0.2F;
        }
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(Items.MELON_SEEDS);
    }

    @Override
    public @org.jspecify.annotations.Nullable TurkeyEntity getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        return ModEntities.TURKEY.get().create(level, EntitySpawnReason.BREEDING);
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.TURKEY_IDLE.get();
    }

    @Nullable
    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return ModSounds.TURKEY_HURT.get();
    }

    @Nullable
    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.TURKEY_DEATH.get();
    }

    static {
        BABY_DIMENSIONS = EntityDimensions.scalable(0.3F, 0.4F).withEyeHeight(0.28125F).withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.375F, 0.0F));
    }
}
