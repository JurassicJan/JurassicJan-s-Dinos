package com.example.spinosaurus.client;

import com.example.spinosaurus.SpinosaurusEntity;
import com.example.spinosaurus.SpinosaurusMod;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class SpinosaurusRenderer extends MobRenderer<SpinosaurusEntity, SpinosaurusRenderState, SpinosaurusModel> {
	private static final Identifier TEXTURE = SpinosaurusMod.id("textures/entity/spinosaurus.png");

	public SpinosaurusRenderer(EntityRendererProvider.Context context) {
		super(context, new SpinosaurusModel(context.bakeLayer(SpinosaurusClient.LAYER)), 2.4F);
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

	/** Vergroessert das Modell: 5 Bloecke hoch, 14 Bloecke lang. */
	@Override
	protected void scale(SpinosaurusRenderState state, PoseStack poseStack) {
		poseStack.scale(1.9F, 1.78F, 2.02F); // Breite, Hoehe, Laenge
	}

	@Override
	public Identifier getTextureLocation(SpinosaurusRenderState state) {
		return TEXTURE;
	}
}
