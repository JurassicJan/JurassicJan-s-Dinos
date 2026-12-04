package com.example.spinosaurus.client;

import com.example.spinosaurus.SpinosaurusMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class SpinosaurusClient implements ClientModInitializer {
	public static final ModelLayerLocation LAYER =
			new ModelLayerLocation(SpinosaurusMod.id("spinosaurus"), "main");

	@Override
	public void onInitializeClient() {
		ModelLayerRegistry.registerModelLayer(LAYER, SpinosaurusModel::createLayer);
		EntityRenderers.register(SpinosaurusMod.SPINOSAURUS, SpinosaurusRenderer::new);
	}
}
