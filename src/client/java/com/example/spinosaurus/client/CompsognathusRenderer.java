package com.example.spinosaurus.client;

import com.example.spinosaurus.CompsognathusEntity;
import com.example.spinosaurus.SpinosaurusMod;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class CompsognathusRenderer extends MobRenderer<CompsognathusEntity, CompsognathusRenderState, CompsognathusModel> {
	private static final Identifier TEXTURE = SpinosaurusMod.id("textures/entity/compsognathus.png");

	public CompsognathusRenderer(EntityRendererProvider.Context context) {
		super(context, new CompsognathusModel(context.bakeLayer(SpinosaurusClient.COMPSOGNATHUS_LAYER)), 0.3F);
	}

	@Override
	public CompsognathusRenderState createRenderState() {
		return new CompsognathusRenderState();
	}

	@Override
	public void extractRenderState(CompsognathusEntity entity, CompsognathusRenderState state, float partialTick) {
		super.extractRenderState(entity, state, partialTick);
		state.standAnimationState.copyFrom(entity.standAnimationState);
		state.attackAnimationState.copyFrom(entity.attackAnimationState);
	}

	@Override
	public Identifier getTextureLocation(CompsognathusRenderState state) {
		return TEXTURE;
	}
}
