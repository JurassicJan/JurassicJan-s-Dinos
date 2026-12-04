package com.example.spinosaurus.client;

import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;

/** Aus den Blockbench-Animationen Roar, Stand und Attack uebernommen. */
public final class SpinosaurusAnimations {
	public static final AnimationDefinition ROAR = AnimationDefinition.Builder.withLength(6.42F)
			.addAnimation("bone", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.04167F, KeyframeAnimations.degreeVec(-2.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5.50333F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5.75333F, KeyframeAnimations.degreeVec(2.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(6.42F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.04167F, KeyframeAnimations.degreeVec(-2.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.08333F, KeyframeAnimations.degreeVec(-7.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.125F, KeyframeAnimations.degreeVec(-15F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.16667F, KeyframeAnimations.degreeVec(-12.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.25F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.29167F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.33333F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.375F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.41667F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.45833F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(-17.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.95F, KeyframeAnimations.degreeVec(-17.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.25F, KeyframeAnimations.degreeVec(-17.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.4F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.55F, KeyframeAnimations.degreeVec(-17.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.7F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.85F, KeyframeAnimations.degreeVec(-17.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.15F, KeyframeAnimations.degreeVec(-17.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.3F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.45F, KeyframeAnimations.degreeVec(-17.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.6F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.75F, KeyframeAnimations.degreeVec(-17.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.9F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.05F, KeyframeAnimations.degreeVec(-17.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.2F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.35F, KeyframeAnimations.degreeVec(-17.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.5F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.65F, KeyframeAnimations.degreeVec(-17.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.8F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.95F, KeyframeAnimations.degreeVec(-17.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(4.1F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(4.25F, KeyframeAnimations.degreeVec(-17.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(4.4F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(4.55F, KeyframeAnimations.degreeVec(-17.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(4.7F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(4.85F, KeyframeAnimations.degreeVec(-17.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5.15F, KeyframeAnimations.degreeVec(-17.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5.25333F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5.295F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5.42F, KeyframeAnimations.degreeVec(-15F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5.50333F, KeyframeAnimations.degreeVec(-10F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5.62833F, KeyframeAnimations.degreeVec(-2.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5.75333F, KeyframeAnimations.degreeVec(2.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(6.42F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone2", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.04167F, KeyframeAnimations.posVec(0F, 0F, 1F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(6.42F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.04167F, KeyframeAnimations.degreeVec(-2.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.08333F, KeyframeAnimations.degreeVec(10F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.125F, KeyframeAnimations.degreeVec(5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.16667F, KeyframeAnimations.degreeVec(17.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.20833F, KeyframeAnimations.degreeVec(22.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.25F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.29167F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.33333F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.375F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.41667F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.45833F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.65F, KeyframeAnimations.degreeVec(27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.8F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.95F, KeyframeAnimations.degreeVec(27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.1F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.25F, KeyframeAnimations.degreeVec(27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.4F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.55F, KeyframeAnimations.degreeVec(27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.7F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.85F, KeyframeAnimations.degreeVec(27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.15F, KeyframeAnimations.degreeVec(27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.3F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.45F, KeyframeAnimations.degreeVec(27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.6F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.75F, KeyframeAnimations.degreeVec(27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.9F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.05F, KeyframeAnimations.degreeVec(27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.2F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.35F, KeyframeAnimations.degreeVec(27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.5F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.65F, KeyframeAnimations.degreeVec(27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.8F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.95F, KeyframeAnimations.degreeVec(27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(4.1F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(4.25F, KeyframeAnimations.degreeVec(27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(4.4F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(4.55F, KeyframeAnimations.degreeVec(27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(4.7F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(4.85F, KeyframeAnimations.degreeVec(27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5.15F, KeyframeAnimations.degreeVec(27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5.25333F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5.42F, KeyframeAnimations.degreeVec(25F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5.50333F, KeyframeAnimations.degreeVec(15F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5.62833F, KeyframeAnimations.degreeVec(7.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5.75333F, KeyframeAnimations.degreeVec(2.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(6.42F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone3", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.04167F, KeyframeAnimations.posVec(0F, 0F, 1F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(6.42F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.build();

	public static final AnimationDefinition STAND = AnimationDefinition.Builder.withLength(8.01282F)
			.looping()
			.addAnimation("bone2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(-2.50000F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.36218F, KeyframeAnimations.degreeVec(-5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.48397F, KeyframeAnimations.degreeVec(-2.06000F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.84615F, KeyframeAnimations.degreeVec(0.44000F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5.28846F, KeyframeAnimations.degreeVec(-2.06000F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(6.57051F, KeyframeAnimations.degreeVec(0.44000F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(8.01282F, KeyframeAnimations.degreeVec(-2.06000F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(-2.50000F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.36218F, KeyframeAnimations.degreeVec(-5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.48397F, KeyframeAnimations.degreeVec(-2.50000F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.84615F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5.20833F, KeyframeAnimations.degreeVec(-2.50000F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(6.65064F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(8.01282F, KeyframeAnimations.degreeVec(-2.50000F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.build();

	public static final AnimationDefinition ATTACK = AnimationDefinition.Builder.withLength(2.37500F)
			.addAnimation("bone", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.66667F, KeyframeAnimations.degreeVec(22.50000F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.70833F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.66667F, KeyframeAnimations.degreeVec(22.50000F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.70833F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone2", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.66667F, KeyframeAnimations.posVec(0F, -6.37430F, -4.93642F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.70833F, KeyframeAnimations.posVec(0F, -2.37000F, -0.94000F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.37500F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.66667F, KeyframeAnimations.degreeVec(62.50000F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.20833F, KeyframeAnimations.degreeVec(22.50000F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.70833F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone3", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.66667F, KeyframeAnimations.posVec(0F, -6.37430F, -4.93642F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.70833F, KeyframeAnimations.posVec(0F, -2.37000F, -0.94000F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.37500F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone6", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(-112.50000F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.91667F, KeyframeAnimations.degreeVec(-60F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.04167F, KeyframeAnimations.degreeVec(-12.50000F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.37500F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone7", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(-115F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.95833F, KeyframeAnimations.degreeVec(-7.50000F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(2.37500F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.build();

	private SpinosaurusAnimations() {
	}
}
