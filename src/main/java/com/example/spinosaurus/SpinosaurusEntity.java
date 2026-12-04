package com.example.spinosaurus;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.pathfinder.PathType;

public class SpinosaurusEntity extends PathfinderMob {
	private static final byte EVENT_ROAR = 100;
	private static final byte EVENT_ATTACK = 101;

	// Laengen in Ticks, passend zu den Blockbench-Animationen
	private static final int ROAR_TICKS = 129;       // 6,42 s, passend zum Sound
	private static final int ATTACK_TICKS = 48;      // 2,375 s
	private static final int ATTACK_HIT_TICK = 14;   // Kopf ist unten (ca. 0,67 s)
	private static final int ROAR_COOLDOWN = 400;
	private static final double TERRITORY_RADIUS = 10.0;

	public final AnimationState standAnimationState = new AnimationState();
	public final AnimationState roarAnimationState = new AnimationState();
	public final AnimationState attackAnimationState = new AnimationState();

	private int roarTicks;
	private int attackTicks;
	private int roarCooldown;

	public SpinosaurusEntity(EntityType<? extends SpinosaurusEntity> type, Level level) {
		super(type, level);
		this.setPathfindingMalus(PathType.WATER, 0.0F);
	}

	public static AttributeSupplier.Builder createSpinosaurusAttributes() {
		return PathfinderMob.createMobAttributes()
				.add(Attributes.MAX_HEALTH, 60.0)
				.add(Attributes.MOVEMENT_SPEED, 0.25)
				.add(Attributes.ATTACK_DAMAGE, 10.0)
				.add(Attributes.ATTACK_KNOCKBACK, 1.0)
				.add(Attributes.KNOCKBACK_RESISTANCE, 0.6)
				.add(Attributes.FOLLOW_RANGE, 24.0)
				.add(Attributes.STEP_HEIGHT, 1.1);
	}

	/** Am Flussufer oder im flachen Wasser, nur bei Tageslicht. */
	public static boolean checkSpawnRules(EntityType<SpinosaurusEntity> type, ServerLevelAccessor level,
			EntitySpawnReason reason, BlockPos pos, RandomSource random) {
		BlockPos ground = pos.below();
		// bis zu 3 Bloecke tiefes Wasser erlaubt
		for (int i = 0; i < 3 && level.getFluidState(ground).is(FluidTags.WATER); i++) {
			ground = ground.below();
		}
		return !level.getBlockState(ground).isAir()
				&& level.getFluidState(ground).isEmpty()
				&& level.getRawBrightness(pos, 0) > 8;
	}

	@Override
	public boolean checkSpawnObstruction(LevelReader level) {
		// Standard waere: nicht in Fluessigkeiten. Der Spinosaurus darf ins Wasser.
		return level.isUnobstructed(this);
	}

	@Override
	public boolean removeWhenFarAway(double distanceToClosestPlayer) {
		return false;
	}

	@Override
	protected void registerGoals() {
		this.goalSelector.addGoal(0, new FloatGoal(this));
		this.goalSelector.addGoal(1, new SpinosaurusAttackGoal(this));
		this.goalSelector.addGoal(2, new RandomStrollGoal(this, 0.8));
		this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 12.0F));
		this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));

		this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
		// Revierverhalten: greift Spieler an, die zu nahe kommen
		this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false,
				(target, level) -> target.distanceToSqr(this) < TERRITORY_RADIUS * TERRITORY_RADIUS));
	}

	@Override
	public void tick() {
		super.tick();

		if (this.roarTicks > 0 && --this.roarTicks == 0) {
			this.roarAnimationState.stop();
		}

		if (this.attackTicks > 0) {
			this.attackTicks--;
			if (this.level() instanceof ServerLevel serverLevel && this.attackTicks == ATTACK_TICKS - ATTACK_HIT_TICK) {
				LivingEntity target = this.getTarget();
				if (target != null && target.isAlive() && this.isWithinMeleeAttackRange(target)) {
					this.doHurtTarget(serverLevel, target);
				}
			}
			if (this.attackTicks == 0) {
				this.attackAnimationState.stop();
			}
		}

		if (this.level().isClientSide()) {
			boolean idle = this.roarTicks == 0 && this.attackTicks == 0 && !this.walkAnimation.isMoving();
			this.standAnimationState.animateWhen(idle, this.tickCount);
		} else {
			if (this.roarCooldown > 0) {
				this.roarCooldown--;
			}
			// Bruellt, wenn er ein Ziel entdeckt, und ab und zu einfach so
			boolean spotted = this.getTarget() != null;
			if (this.roarCooldown == 0 && this.attackTicks == 0 && (spotted || this.random.nextInt(900) == 0)) {
				this.startRoar();
			}
			if (this.roarTicks > 0) {
				this.getNavigation().stop();
			}
		}
	}

	private void startRoar() {
		this.roarTicks = ROAR_TICKS;
		this.roarCooldown = ROAR_COOLDOWN;
		this.level().broadcastEntityEvent(this, EVENT_ROAR);
		this.playSound(SpinosaurusMod.ROAR_SOUND, 3.0F, 1.0F);
	}

	private void startAttack() {
		this.attackTicks = ATTACK_TICKS;
		this.roarTicks = 0; // ein Biss unterbricht das Bruellen
		this.level().broadcastEntityEvent(this, EVENT_ATTACK);
		this.playSound(SoundEvents.RAVAGER_ATTACK, 1.0F, 0.8F);
	}

	@Override
	public void handleEntityEvent(byte id) {
		if (id == EVENT_ROAR) {
			this.roarTicks = ROAR_TICKS;
			this.standAnimationState.stop();
			this.roarAnimationState.start(this.tickCount);
		} else if (id == EVENT_ATTACK) {
			this.attackTicks = ATTACK_TICKS;
			this.roarTicks = 0;
			this.roarAnimationState.stop();
			this.standAnimationState.stop();
			this.attackAnimationState.start(this.tickCount);
		} else {
			super.handleEntityEvent(id);
		}
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return SoundEvents.RAVAGER_AMBIENT;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return SoundEvents.RAVAGER_HURT;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return SoundEvents.RAVAGER_DEATH;
	}

	private static class SpinosaurusAttackGoal extends MeleeAttackGoal {
		private final SpinosaurusEntity spino;

		SpinosaurusAttackGoal(SpinosaurusEntity spino) {
			super(spino, 1.2, true);
			this.spino = spino;
		}

		@Override
		protected void checkAndPerformAttack(LivingEntity target) {
			// Schaden kommt erst in tick(), wenn der Biss in der Animation ankommt
			if (this.spino.attackTicks == 0
					&& this.spino.isWithinMeleeAttackRange(target)
					&& this.spino.getSensing().hasLineOfSight(target)) {
				this.spino.startAttack();
			}
		}
	}
}
