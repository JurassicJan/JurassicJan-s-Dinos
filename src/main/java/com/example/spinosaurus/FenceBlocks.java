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

public final class FenceBlocks {
	public static FencePostBlock POST;
	public static FenceWireBlock WIRE;

	public static void register() {
		ResourceKey<Block> postKey = ResourceKey.create(Registries.BLOCK, SpinosaurusMod.id("fence_post"));
		POST = Registry.register(BuiltInRegistries.BLOCK, postKey, new FencePostBlock(properties(postKey)));
		ResourceKey<Block> wireKey = ResourceKey.create(Registries.BLOCK, SpinosaurusMod.id("fence_wire"));
		WIRE = Registry.register(BuiltInRegistries.BLOCK, wireKey, new FenceWireBlock(properties(wireKey)));

		ResourceKey<Item> postItemKey = ResourceKey.create(Registries.ITEM, SpinosaurusMod.id("fence_post"));
		Item post = Registry.register(BuiltInRegistries.ITEM, postItemKey,
				new BlockItem(POST, new Item.Properties().useBlockDescriptionPrefix().setId(postItemKey)));
		ResourceKey<Item> meshKey = ResourceKey.create(Registries.ITEM, SpinosaurusMod.id("fence_mesh"));
		Item mesh = Registry.register(BuiltInRegistries.ITEM, meshKey,
				new FenceMeshItem(new Item.Properties().setId(meshKey)));

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(output -> {
			output.accept(post);
			output.accept(mesh);
		});
	}

	private static BlockBehaviour.Properties properties(ResourceKey<Block> key) {
		return BlockBehaviour.Properties.of().setId(key).strength(2.0F, 6.0F).sound(SoundType.METAL).noOcclusion();
	}

	private FenceBlocks() {
	}
}
