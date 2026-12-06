package com.example.spinosaurus;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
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
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

/** Kleiner Rudeljaeger: jagt Huehner und Kaninchen, das ganze Rudel wehrt sich gemeinsam. */
public class CompsognathusEntity extends PathfinderMob {
	private static final byte EVENT_ATTACK = 100;

	private static final int ATTACK_TICKS = 17;   // 0,83 s
	private static final int ATTACK_HIT_TICK = 4; // Kopf ist vorne (ca. 0,2 s)

	public final AnimationState standAnimationState = new AnimationState();
	public final AnimationState attackAnimationState = new AnimationState();

	private int attackTicks;

	public CompsognathusEntity(EntityType<? extends CompsognathusEntity> type, Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createCompsognathusAttributes() {
		return PathfinderMob.createMobAttributes()
				.add(Attributes.MAX_HEALTH, 8.0)
				.add(Attributes.MOVEMENT_SPEED, 0.32)
				.add(Attributes.ATTACK_DAMAGE, 2.0)
				.add(Attributes.FOLLOW_RANGE, 16.0);
	}

	public static boolean checkSpawnRules(EntityType<CompsognathusEntity> type, ServerLevelAccessor level,
			EntitySpawnReason reason, BlockPos pos, RandomSource random) {
		return level.getBlockState(pos.below()).is(BlockTags.ANIMALS_SPAWNABLE_ON) && level.getRawBrightness(pos, 0) > 8;
	}

	/** Beute: Huehner und Kaninchen (ueber den Registry-Namen, unabhaengig von Klassenpaketen). */
	private static boolean isPrey(LivingEntity target) {
		String path = BuiltInRegistries.ENTITY_TYPE.getKey(target.getType()).getPath();
		return path.equals("chicken") || path.equals("rabbit");
	}

	@Override
	public int getMaxSpawnClusterSize() {
		return 5;
	}

	@Override
	protected void registerGoals() {
		this.goalSelector.addGoal(0, new FloatGoal(this));
		this.goalSelector.addGoal(1, new CompsognathusAttackGoal(this));
		this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.9));
		this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 6.0F));
		this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));

		// Das Rudel hilft einem verletzten Tier
		this.targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
		this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, LivingEntity.class, 10, true, false,
				(target, level) -> isPrey(target)));
	}

	@Override
	public void tick() {
		super.tick();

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
			this.standAnimationState.animateWhen(this.attackTicks == 0 && !this.walkAnimation.isMoving(), this.tickCount);
		}
	}

	private void startAttack() {
		this.attackTicks = ATTACK_TICKS;
		this.level().broadcastEntityEvent(this, EVENT_ATTACK);
		this.playSound(SoundEvents.FOX_BITE, 1.0F, 1.3F);
	}

	@Override
	public void handleEntityEvent(byte id) {
		if (id == EVENT_ATTACK) {
			this.attackTicks = ATTACK_TICKS;
			this.standAnimationState.stop();
			this.attackAnimationState.start(this.tickCount);
		} else {
			super.handleEntityEvent(id);
		}
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return SoundEvents.PARROT_AMBIENT;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return SoundEvents.PARROT_HURT;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return SoundEvents.PARROT_DEATH;
	}

	private static class CompsognathusAttackGoal extends MeleeAttackGoal {
		private final CompsognathusEntity comp;

		CompsognathusAttackGoal(CompsognathusEntity comp) {
			super(comp, 1.3, true);
			this.comp = comp;
		}

		@Override
		protected void checkAndPerformAttack(LivingEntity target) {
			// Schaden kommt erst in tick(), wenn der Biss in der Animation ankommt
			if (this.comp.attackTicks == 0 && this.comp.isWithinMeleeAttackRange(target)
					&& this.comp.getSensing().hasLineOfSight(target)) {
				this.comp.startAttack();
			}
		}
	}
}
