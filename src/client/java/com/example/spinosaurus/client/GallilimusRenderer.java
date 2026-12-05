package com.example.spinosaurus.client;

import com.example.spinosaurus.GallilimusEntity;
import com.example.spinosaurus.SpinosaurusMod;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class GallilimusRenderer extends MobRenderer<GallilimusEntity, GallilimusRenderState, GallilimusModel> {
	private static final Identifier TEXTURE = SpinosaurusMod.id("textures/entity/gallilimus.png");

	public GallilimusRenderer(EntityRendererProvider.Context context) {
		super(context, new GallilimusModel(context.bakeLayer(SpinosaurusClient.GALLILIMUS_LAYER)), 0.85F);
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

	/** Vergroessert das Modell: 3 Bloecke hoch. */
	@Override
	protected void scale(GallilimusRenderState state, PoseStack poseStack) {
		poseStack.scale(1.66F, 1.66F, 1.66F); // Breite, Hoehe, Laenge
	}

	@Override
	public Identifier getTextureLocation(GallilimusRenderState state) {
		return TEXTURE;
	}
}
