package com.example.spinosaurus;

import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.Entity;

/**
 * Nasutoceratops: mit Blaettern zaehmbar, kann eine Kiste tragen (27 Slots) und geritten werden.
 */
public class NasutoceratopsEntity extends TamableAnimal {
	private static final byte EVENT_ROAR = 100;
	private static final int ROAR_TICKS = 23; // 1,125 s

	private static final EntityDataAccessor<Boolean> HAS_CHEST =
			SynchedEntityData.defineId(NasutoceratopsEntity.class, EntityDataSerializers.BOOLEAN);

	public final AnimationState standAnimationState = new AnimationState();
	public final AnimationState roarAnimationState = new AnimationState();

	private final SimpleContainer inventory = new SimpleContainer(27);
	private int roarTicks;

	public NasutoceratopsEntity(EntityType<? extends NasutoceratopsEntity> type, Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createNasutoceratopsAttributes() {
		return PathfinderMob.createMobAttributes()
				.add(Attributes.MAX_HEALTH, 50.0)
				.add(Attributes.MOVEMENT_SPEED, 0.25)
				.add(Attributes.KNOCKBACK_RESISTANCE, 0.5)
				.add(Attributes.STEP_HEIGHT, 1.1)
				.add(Attributes.FOLLOW_RANGE, 24.0);
	}

	public static boolean checkSpawnRules(EntityType<NasutoceratopsEntity> type, ServerLevelAccessor level,
			EntitySpawnReason reason, BlockPos pos, RandomSource random) {
		return level.getBlockState(pos.below()).is(BlockTags.ANIMALS_SPAWNABLE_ON) && level.getRawBrightness(pos, 0) > 8;
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(HAS_CHEST, false);
	}

	public boolean hasChest() {
		return this.entityData.get(HAS_CHEST);
	}

	@Override
	public int getMaxSpawnClusterSize() {
		return 3;
	}

	@Override
	public boolean removeWhenFarAway(double distance) {
		return false;
	}

	@Override
	protected void registerGoals() {
		this.goalSelector.addGoal(0, new FloatGoal(this));
		this.goalSelector.addGoal(1, new PanicGoal(this, 1.5));
		this.goalSelector.addGoal(2, new FollowOwnerGoal(this, 1.1, 6.0F, 2.0F));
		this.goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 0.8));
		this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 6.0F));
		this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));
	}

	@Override
	public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
		return null;
	}

	@Override
	public boolean isFood(ItemStack stack) {
		return false;
	}

	// ---------------------------------------------------------------- Interaktion

	@Override
	public InteractionResult mobInteract(Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);

		if (!this.isTame()) {
			if (stack.is(ItemTags.LEAVES)) {
				if (!this.level().isClientSide()) {
					stack.consume(1, player);
					if (this.random.nextInt(3) == 0) {
						this.tame(player);
						this.navigation.stop();
						this.level().broadcastEntityEvent(this, (byte) 7);
					} else {
						this.level().broadcastEntityEvent(this, (byte) 6);
					}
				}
				return InteractionResult.SUCCESS;
			}
			return InteractionResult.PASS;
		}

		if (!this.isOwnedBy(player)) {
			return InteractionResult.PASS;
		}

		if (stack.is(ItemTags.LEAVES) && this.getHealth() < this.getMaxHealth()) {
			if (!this.level().isClientSide()) {
				stack.consume(1, player);
				this.heal(4.0F);
			}
			return InteractionResult.SUCCESS;
		}

		if (stack.is(Items.CHEST) && !this.hasChest()) {
			if (!this.level().isClientSide()) {
				stack.consume(1, player);
				this.entityData.set(HAS_CHEST, true);
				this.playSound(SoundEvents.DONKEY_CHEST, 1.0F, 1.0F);
			}
			return InteractionResult.SUCCESS;
		}

		if (player.isSecondaryUseActive()) {
			if (this.hasChest()) {
				if (!this.level().isClientSide()) {
					player.openMenu(new SimpleMenuProvider(
							(id, playerInv, p) -> ChestMenu.threeRows(id, playerInv, this.inventory),
							this.getDisplayName()));
				}
				return InteractionResult.SUCCESS;
			}
			return InteractionResult.PASS;
		}

		if (!this.isVehicle()) {
			if (!this.level().isClientSide()) {
				player.startRiding(this);
			}
			return InteractionResult.SUCCESS;
		}
		return InteractionResult.PASS;
	}

	// ---------------------------------------------------------------- Reiten

	@Override
	public LivingEntity getControllingPassenger() {
		Entity first = this.getFirstPassenger();
		if (first instanceof Player player && this.isOwnedBy(player)) {
			return player;
		}
		return null;
	}

	@Override
	protected boolean canAddPassenger(Entity passenger) {
		return this.getPassengers().isEmpty();
	}

	@Override
	protected void tickRidden(Player player, Vec3 input) {
		super.tickRidden(player, input);
		this.setRot(player.getYRot(), player.getXRot() * 0.5F);
		this.yRotO = this.yBodyRot = this.yHeadRot = this.getYRot();
		this.setYRot(player.getYRot());
	}

	@Override
	protected Vec3 getRiddenInput(Player player, Vec3 input) {
		float strafe = player.xxa * 0.5F;
		float forward = player.zza;
		if (forward <= 0.0F) {
			forward *= 0.25F;
		}
		return new Vec3(strafe, 0.0, forward);
	}

	@Override
	protected float getRiddenSpeed(Player player) {
		return (float) this.getAttributeValue(Attributes.MOVEMENT_SPEED) * 1.1F;
	}

	// ---------------------------------------------------------------- Tick / Animation

	@Override
	public void tick() {
		super.tick();

		if (this.roarTicks > 0) {
			this.roarTicks--;
			if (this.roarTicks == 0) {
				this.roarAnimationState.stop();
			}
		}

		if (!this.level().isClientSide() && this.roarTicks == 0 && !this.isVehicle() && this.random.nextInt(900) == 0) {
			this.startRoar();
		}

		if (this.level().isClientSide()) {
			this.standAnimationState.animateWhen(this.roarTicks == 0 && !this.walkAnimation.isMoving(), this.tickCount);
		}
	}

	private void startRoar() {
		this.roarTicks = ROAR_TICKS;
		this.level().broadcastEntityEvent(this, EVENT_ROAR);
		this.playSound(SoundEvents.RAVAGER_ROAR, 1.0F, 1.1F);
	}

	@Override
	public void handleEntityEvent(byte id) {
		if (id == EVENT_ROAR) {
			this.roarTicks = ROAR_TICKS;
			this.standAnimationState.stop();
			this.roarAnimationState.start(this.tickCount);
		} else {
			super.handleEntityEvent(id);
		}
	}

	@Override
	public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
		boolean result = super.hurtServer(level, source, amount);
		if (result && this.roarTicks == 0 && this.isAlive() && this.random.nextInt(3) == 0) {
			this.startRoar();
		}
		return result;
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

	// ---------------------------------------------------------------- Speichern / Drops

	@Override
	protected void addAdditionalSaveData(ValueOutput output) {
		super.addAdditionalSaveData(output);
		output.putBoolean("HasChest", this.hasChest());
		NonNullList<ItemStack> items = NonNullList.withSize(27, ItemStack.EMPTY);
		for (int i = 0; i < 27; i++) {
			items.set(i, this.inventory.getItem(i));
		}
		ContainerHelper.saveAllItems(output, items);
	}

	@Override
	protected void readAdditionalSaveData(ValueInput input) {
		super.readAdditionalSaveData(input);
		this.entityData.set(HAS_CHEST, input.getBooleanOr("HasChest", false));
		NonNullList<ItemStack> items = NonNullList.withSize(27, ItemStack.EMPTY);
		ContainerHelper.loadAllItems(input, items);
		for (int i = 0; i < 27; i++) {
			this.inventory.setItem(i, items.get(i));
		}
	}

	@Override
	protected void dropCustomDeathLoot(ServerLevel level, DamageSource source, boolean killedByPlayer) {
		super.dropCustomDeathLoot(level, source, killedByPlayer);
		if (this.hasChest()) {
			this.spawnAtLocation(level, new ItemStack(Items.CHEST));
			for (int i = 0; i < this.inventory.getContainerSize(); i++) {
				ItemStack stack = this.inventory.getItem(i);
				if (!stack.isEmpty()) {
					this.spawnAtLocation(level, stack);
				}
			}
			this.inventory.clearContent();
		}
	}
}
