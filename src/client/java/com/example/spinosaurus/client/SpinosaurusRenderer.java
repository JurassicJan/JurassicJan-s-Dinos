package com.example.spinosaurus.client;

import com.example.spinosaurus.SpinosaurusEntity;
import com.example.spinosaurus.SpinosaurusMod;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class SpinosaurusRenderer extends MobRenderer<SpinosaurusEntity, SpinosaurusRenderState, SpinosaurusModel> {
	private static final Identifier TEXTURE = SpinosaurusMod.id("textures/entity/spinosaurus.png");

	public SpinosaurusRenderer(EntityRendererProvider.Context context) {
		super(context, new SpinosaurusModel(context.bakeLayer(SpinosaurusClient.LAYER)), 1.4F);
	}

	@Override
	public SpinosaurusRenderState createRenderState() {
		return new SpinosaurusRenderState();
	}

	@Override
	public void extractRenderState(SpinosaurusEntity entity, SpinosaurusRenderState state, float partialTick) {
		super.extractRenderState(entity, state, partialTick);
		state.standAnimationState.copyFrom(entity.standAnimationState);
		state.roarAnimationState.copyFrom(entity.roarAnimationState);
		state.attackAnimationState.copyFrom(entity.attackAnimationState);
	}

	@Override
	public Identifier getTextureLocation(SpinosaurusRenderState state) {
		return TEXTURE;
	}
}
