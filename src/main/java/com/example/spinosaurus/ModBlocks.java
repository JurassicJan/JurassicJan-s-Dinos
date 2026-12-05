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
import net.minecraft.world.level.material.PushReaction;

public final class ModBlocks {
	public static void register() {
		ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, SpinosaurusMod.id("gate_block"));
		Block gate = Registry.register(BuiltInRegistries.BLOCK, blockKey, new GateBlock(BlockBehaviour.Properties.of()
				.setId(blockKey)
				.strength(5.0F, 1200.0F)
				.sound(SoundType.METAL)
				.noOcclusion()
				.pushReaction(PushReaction.IMMOVEABLE)));

		ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, SpinosaurusMod.id("gate_block"));
		Item item = Registry.register(BuiltInRegistries.ITEM, itemKey,
				new BlockItem(gate, new Item.Properties().useBlockDescriptionPrefix().setId(itemKey)));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(output -> output.accept(item));
	}

	private ModBlocks() {
	}
}
