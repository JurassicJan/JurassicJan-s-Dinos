package com.example.spinosaurus.client;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class SpinosaurusRenderState extends LivingEntityRenderState {
	public final AnimationState standAnimationState = new AnimationState();
	public final AnimationState roarAnimationState = new AnimationState();
	public final AnimationState attackAnimationState = new AnimationState();
}
