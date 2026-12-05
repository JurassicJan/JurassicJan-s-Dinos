package com.example.spinosaurus.client;

import com.example.spinosaurus.GallilimusEntity;
import com.example.spinosaurus.SpinosaurusMod;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class GallilimusRenderer extends MobRenderer<GallilimusEntity, GallilimusRenderState, GallilimusModel> {
	private static final Identifier TEXTURE = SpinosaurusMod.id("textures/entity/gallilimus.png");

	public GallilimusRenderer(EntityRendererProvider.Context context) {
		super(context, new GallilimusModel(context.bakeLayer(SpinosaurusClient.GALLILIMUS_LAYER)), 0.5F);
	}

	@Override
	public GallilimusRenderState createRenderState() {
		return new GallilimusRenderState();
	}

	@Override
	public void extractRenderState(GallilimusEntity entity, GallilimusRenderState state, float partialTick) {
		super.extractRenderState(entity, state, partialTick);
		state.standAnimationState.copyFrom(entity.standAnimationState);
		state.roarAnimationState.copyFrom(entity.roarAnimationState);
		state.eatAnimationState.copyFrom(entity.eatAnimationState);
	}

	@Override
	public Identifier getTextureLocation(GallilimusRenderState state) {
		return TEXTURE;
	}
}
