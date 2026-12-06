package com.example.spinosaurus.client;

import com.example.spinosaurus.NasutoceratopsEntity;
import com.example.spinosaurus.SpinosaurusMod;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class NasutoceratopsRenderer extends MobRenderer<NasutoceratopsEntity, NasutoceratopsRenderState, NasutoceratopsModel> {
	private static final Identifier TEXTURE = SpinosaurusMod.id("textures/entity/nasutoceratops.png");

	public NasutoceratopsRenderer(EntityRendererProvider.Context context) {
		super(context, new NasutoceratopsModel(context.bakeLayer(SpinosaurusClient.NASUTOCERATOPS_LAYER)), 1.2F);
	}

	@Override
	public NasutoceratopsRenderState createRenderState() {
		return new NasutoceratopsRenderState();
	}

	@Override
	public void extractRenderState(NasutoceratopsEntity entity, NasutoceratopsRenderState state, float partialTick) {
		super.extractRenderState(entity, state, partialTick);
		state.standAnimationState.copyFrom(entity.standAnimationState);
		state.roarAnimationState.copyFrom(entity.roarAnimationState);
		state.hasChest = entity.hasChest();
	}

	@Override
	public Identifier getTextureLocation(NasutoceratopsRenderState state) {
		return TEXTURE;
	}
}
