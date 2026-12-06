package com.example.spinosaurus.client;

import com.example.spinosaurus.SpinosaurusMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class SpinosaurusClient implements ClientModInitializer {
	public static final ModelLayerLocation LAYER =
			new ModelLayerLocation(SpinosaurusMod.id("spinosaurus"), "main");

	public static final ModelLayerLocation GALLILIMUS_LAYER =
			new ModelLayerLocation(SpinosaurusMod.id("gallilimus"), "main");

	public static final ModelLayerLocation COMPSOGNATHUS_LAYER =
			new ModelLayerLocation(SpinosaurusMod.id("compsognathus"), "main");

	public static final ModelLayerLocation NASUTOCERATOPS_LAYER =
			new ModelLayerLocation(SpinosaurusMod.id("nasutoceratops"), "main");

	@Override
	public void onInitializeClient() {
		ModelLayerRegistry.registerModelLayer(NASUTOCERATOPS_LAYER, NasutoceratopsModel::createLayer);
		EntityRenderers.register(SpinosaurusMod.NASUTOCERATOPS, NasutoceratopsRenderer::new);
		ModelLayerRegistry.registerModelLayer(LAYER, SpinosaurusModel::createLayer);
		EntityRenderers.register(SpinosaurusMod.SPINOSAURUS, SpinosaurusRenderer::new);
		ModelLayerRegistry.registerModelLayer(GALLILIMUS_LAYER, GallilimusModel::createLayer);
		EntityRenderers.register(SpinosaurusMod.GALLILIMUS, GallilimusRenderer::new);
		ModelLayerRegistry.registerModelLayer(COMPSOGNATHUS_LAYER, CompsognathusModel::createLayer);
		EntityRenderers.register(SpinosaurusMod.COMPSOGNATHUS, CompsognathusRenderer::new);
	}
}
