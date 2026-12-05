package com.example.spinosaurus;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.Heightmap;

public class SpinosaurusMod implements ModInitializer {
	public static final String MOD_ID = "spinosaurus";

	// Spawn-Einstellungen: hoeheres Gewicht = haeufiger
	private static final int SPAWN_WEIGHT = 8;
	private static final int MIN_GROUP = 1;
	private static final int MAX_GROUP = 1;

	public static final ResourceKey<EntityType<?>> SPINOSAURUS_KEY =
			ResourceKey.create(Registries.ENTITY_TYPE, id("spinosaurus"));

	public static final EntityType<SpinosaurusEntity> SPINOSAURUS = Registry.register(
			BuiltInRegistries.ENTITY_TYPE, SPINOSAURUS_KEY,
			EntityType.Builder.<SpinosaurusEntity>of(SpinosaurusEntity::new, MobCategory.CREATURE)
					.sized(3.5F, 4.8F)
					.clientTrackingRange(10)
					.build(SPINOSAURUS_KEY));

	public static final SoundEvent ROAR_SOUND = Registry.register(
			BuiltInRegistries.SOUND_EVENT, id("entity.spinosaurus.roar"),
			SoundEvent.createVariableRangeEvent(id("entity.spinosaurus.roar")));

	public static final ResourceKey<EntityType<?>> GALLILIMUS_KEY =
			ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, "gallilimus"));

	public static final EntityType<GallilimusEntity> GALLILIMUS = Registry.register(
			BuiltInRegistries.ENTITY_TYPE, GALLILIMUS_KEY,
			EntityType.Builder.<GallilimusEntity>of(GallilimusEntity::new, MobCategory.CREATURE)
					.sized(1.3F, 3.0F)
					.clientTrackingRange(10)
					.build(GALLILIMUS_KEY));

	public static final SoundEvent GALLILIMUS_ROAR_SOUND = Registry.register(
			BuiltInRegistries.SOUND_EVENT, Identifier.fromNamespaceAndPath(MOD_ID, "entity.gallilimus.roar"),
			SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(MOD_ID, "entity.gallilimus.roar")));

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		FabricDefaultAttributeRegistry.register(SPINOSAURUS, SpinosaurusEntity.createSpinosaurusAttributes());

		ResourceKey<Item> eggKey = ResourceKey.create(Registries.ITEM, id("spinosaurus_spawn_egg"));
		Item egg = Registry.register(BuiltInRegistries.ITEM, eggKey,
				new SpawnEggItem(new Item.Properties().spawnEgg(SPINOSAURUS).setId(eggKey)));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(output -> output.accept(egg));

		SpawnPlacements.register(SPINOSAURUS, SpawnPlacementTypes.NO_RESTRICTIONS,
				Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, SpinosaurusEntity::checkSpawnRules);
		BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.RIVER),
				MobCategory.CREATURE, SPINOSAURUS, SPAWN_WEIGHT, MIN_GROUP, MAX_GROUP);

		registerGallilimus();
		ModBlocks.register();
		FenceBlocks.register();
		DecoBlocks.register();
	}

	private static void registerGallilimus() {
		FabricDefaultAttributeRegistry.register(GALLILIMUS, GallilimusEntity.createGallilimusAttributes());

		ResourceKey<Item> eggKey = ResourceKey.create(Registries.ITEM, id("gallilimus_spawn_egg"));
		Item egg = Registry.register(BuiltInRegistries.ITEM, eggKey,
				new SpawnEggItem(new Item.Properties().spawnEgg(GALLILIMUS).setId(eggKey)));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(output -> output.accept(egg));

		SpawnPlacements.register(GALLILIMUS, SpawnPlacementTypes.ON_GROUND,
				Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, GallilimusEntity::checkSpawnRules);
		// Herden von 2 bis 4 Tieren in Ebenen
		BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.SUNFLOWER_PLAINS),
				MobCategory.CREATURE, GALLILIMUS, 12, 2, 4);
	}
}
