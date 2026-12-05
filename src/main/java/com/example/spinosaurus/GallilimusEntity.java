package com.example.spinosaurus;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class GallilimusEntity extends PathfinderMob {
	private static final byte EVENT_ROAR = 100;
	private static final byte EVENT_EAT = 101;

	private static final int ROAR_TICKS = 32; // 1,58 s
	private static final int EAT_TICKS = 33;  // 1,62 s
	private static final float DUST_SPEED = 0.55F; // ab diesem Lauftempo staubt es

	public final AnimationState standAnimationState = new AnimationState();
	public final AnimationState eatAnimationState = new AnimationState();
	public final AnimationState roarAnimationState = new AnimationState();

	private int roarTicks;
	private int eatTicks;
	private int runRoarCooldown;

	public GallilimusEntity(EntityType<? extends GallilimusEntity> type, Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createGallilimusAttributes() {
		return PathfinderMob.createMobAttributes()
				.add(Attributes.MAX_HEALTH, 20.0)
				.add(Attributes.MOVEMENT_SPEED, 0.25)
				.add(Attributes.STEP_HEIGHT, 1.0);
	}

	public static boolean checkSpawnRules(EntityType<GallilimusEntity> type, ServerLevelAccessor level,
			EntitySpawnReason reason, BlockPos pos, RandomSource random) {
		return level.getBlockState(pos.below()).is(Blocks.GRASS_BLOCK) && level.getRawBrightness(pos, 0) > 8;
	}

	@Override
	public boolean removeWhenFarAway(double distanceToClosestPlayer) {
		return false;
	}

	@Override
	protected void registerGoals() {
		this.goalSelector.addGoal(0, new FloatGoal(this));
		this.goalSelector.addGoal(1, new AvoidEntityGoal<>(this, SpinosaurusEntity.class, 16.0F, 1.5, 1.9));
		this.goalSelector.addGoal(2, new PanicGoal(this, 1.9));
		this.goalSelector.addGoal(3, new RandomStrollGoal(this, 1.8, 400)); // ab und zu ein Sprint
		this.goalSelector.addGoal(4, new WaterAvoidingRandomStrollGoal(this, 0.8));
		this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 8.0F));
	}

	@Override
	public void tick() {
		super.tick();

		if (this.roarTicks > 0 && --this.roarTicks == 0) {
			this.roarAnimationState.stop();
		}
		if (this.eatTicks > 0 && --this.eatTicks == 0) {
			this.eatAnimationState.stop();
		}

		if (this.level().isClientSide()) {
			boolean moving = this.walkAnimation.isMoving();
			if (moving) {
				this.eatTicks = 0;
				this.eatAnimationState.stop();
			}
			this.standAnimationState.animateWhen(!moving && this.roarTicks == 0 && this.eatTicks == 0, this.tickCount);
			if (this.onGround() && this.walkAnimation.speed() > DUST_SPEED) {
				this.spawnDust();
			}
		} else {
			if (this.runRoarCooldown > 0) {
				this.runRoarCooldown--;
			}
			boolean running = !this.getNavigation().isDone() && this.getMoveControl().getSpeedModifier() >= 1.4;
			if (running && this.roarTicks == 0 && this.runRoarCooldown == 0 && this.random.nextInt(40) == 0) {
				this.startRoar();
				this.runRoarCooldown = 80; // mindestens 4 Sekunden Pause beim Rennen
			}

			if (this.eatTicks > 0) {
				if (this.hurtTime > 0) {
					this.eatTicks = 0;
				} else {
					this.getNavigation().stop();
				}
			} else if (this.roarTicks == 0 && this.getNavigation().isDone() && this.hurtTime == 0) {
				if (this.onGround() && this.random.nextInt(300) == 0
						&& this.level().getBlockState(this.blockPosition().below()).is(Blocks.GRASS_BLOCK)) {
					this.eatTicks = EAT_TICKS;
					this.level().broadcastEntityEvent(this, EVENT_EAT);
				} else if (this.random.nextInt(800) == 0) {
					this.startRoar();
				}
			}
		}
	}

	private void startRoar() {
		this.roarTicks = ROAR_TICKS;
		this.level().broadcastEntityEvent(this, EVENT_ROAR);
		this.playSound(SpinosaurusMod.GALLILIMUS_ROAR_SOUND, 2.0F, 0.95F + this.random.nextFloat() * 0.1F);
	}

	/** Staubwolken hinter den Fuessen: helle Staubfahne plus Kruemel vom Boden. */
	private void spawnDust() {
		BlockState ground = this.level().getBlockState(this.blockPosition().below());
		for (int i = 0; i < 2; i++) {
			double x = this.getX() + (this.random.nextDouble() - 0.5) * 0.8 - this.getDeltaMovement().x * 2.0;
			double z = this.getZ() + (this.random.nextDouble() - 0.5) * 0.8 - this.getDeltaMovement().z * 2.0;
			double y = this.getY() + 0.1;
			this.level().addParticle(ParticleTypes.DUST_PLUME, x, y, z, 0.0, 0.02, 0.0);
			if (!ground.isAir()) {
				this.level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, ground), x, y, z, 0.0, 0.1, 0.0);
			}
		}
		if (this.tickCount % 3 == 0) {
			this.level().addParticle(ParticleTypes.POOF, this.getX(), this.getY() + 0.1, this.getZ(), 0.0, 0.02, 0.0);
		}
	}

	@Override
	public void handleEntityEvent(byte id) {
		if (id == EVENT_ROAR) {
			this.roarTicks = ROAR_TICKS;
			this.standAnimationState.stop();
			this.roarAnimationState.start(this.tickCount);
		} else if (id == EVENT_EAT) {
			this.eatTicks = EAT_TICKS;
			this.standAnimationState.stop();
			this.eatAnimationState.start(this.tickCount);
		} else {
			super.handleEntityEvent(id);
		}
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return SoundEvents.PARROT_HURT;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return SoundEvents.PARROT_DEATH;
	}
}
