package com.example.spinosaurus;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class DecoBlocks {
	public static void register() {
		ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, SpinosaurusMod.id("hammond_statue"));
		Block statue = Registry.register(BuiltInRegistries.BLOCK, blockKey, new HammondStatueBlock(BlockBehaviour.Properties.of()
				.setId(blockKey).strength(2.0F, 6.0F).sound(SoundType.STONE).noOcclusion()));

		ResourceKey<Item> statueKey = ResourceKey.create(Registries.ITEM, SpinosaurusMod.id("hammond_statue"));
		Item statueItem = Registry.register(BuiltInRegistries.ITEM, statueKey,
				new BlockItem(statue, new Item.Properties().useBlockDescriptionPrefix().setId(statueKey)));
		ResourceKey<Item> stickKey = ResourceKey.create(Registries.ITEM, SpinosaurusMod.id("walking_stick"));
		Item stick = Registry.register(BuiltInRegistries.ITEM, stickKey,
				new Item(new Item.Properties().stacksTo(1).setId(stickKey)));

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(output -> {
			output.accept(statueItem);
			output.accept(stick);
		});
	}

	private DecoBlocks() {
	}
}
