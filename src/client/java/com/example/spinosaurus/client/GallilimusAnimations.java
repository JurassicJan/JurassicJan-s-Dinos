package com.example.spinosaurus.client;

import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;

/** Aus den Blockbench-Animationen Stand, Eat, Roar und Run uebernommen. */
public final class GallilimusAnimations {
	public static final AnimationDefinition STAND = AnimationDefinition.Builder.withLength(4.79167F)
			.looping()
			.addAnimation("bone2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.83333F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.04167F, KeyframeAnimations.degreeVec(0F, -37.5F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.29167F, KeyframeAnimations.degreeVec(3.8261F, -37.3329F, -6.293F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.75F, KeyframeAnimations.degreeVec(0F, -37.5F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.95833F, KeyframeAnimations.degreeVec(0F, 2.5F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.83333F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.04167F, KeyframeAnimations.degreeVec(0F, -37.5F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.29167F, KeyframeAnimations.degreeVec(3.8261F, -37.3329F, -6.293F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.75F, KeyframeAnimations.degreeVec(0F, -37.5F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(3.95833F, KeyframeAnimations.degreeVec(0F, 2.5F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.build();

	public static final AnimationDefinition EAT = AnimationDefinition.Builder.withLength(1.61667F)
			.addAnimation("bone", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.0875F, KeyframeAnimations.degreeVec(24.35002F, -0.03533F, -0.1721F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.175F, KeyframeAnimations.degreeVec(48.70005F, -0.07065F, -0.3442F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2625F, KeyframeAnimations.degreeVec(73.05007F, -0.10598F, -0.5163F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.35F, KeyframeAnimations.degreeVec(97.4001F, -0.1413F, -0.6884F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.26667F, KeyframeAnimations.degreeVec(97.4001F, -0.1413F, -0.6884F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.35417F, KeyframeAnimations.degreeVec(73.05007F, -0.10598F, -0.5163F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.44167F, KeyframeAnimations.degreeVec(48.70005F, -0.07065F, -0.3442F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.52917F, KeyframeAnimations.degreeVec(24.35002F, -0.03533F, -0.1721F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.61667F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.0875F, KeyframeAnimations.posVec(-0.00183F, -0.00133F, 0.75F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.175F, KeyframeAnimations.posVec(-0.00367F, -0.00266F, 1.49999F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2625F, KeyframeAnimations.posVec(-0.0055F, -0.00399F, 2.24999F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.35F, KeyframeAnimations.posVec(-0.00734F, -0.00532F, 2.99999F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.26667F, KeyframeAnimations.posVec(-0.00734F, -0.00532F, 2.99999F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.35417F, KeyframeAnimations.posVec(-0.0055F, -0.00399F, 2.24999F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.44167F, KeyframeAnimations.posVec(-0.00367F, -0.00266F, 1.49999F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.52917F, KeyframeAnimations.posVec(-0.00183F, -0.00133F, 0.75F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.61667F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.0875F, KeyframeAnimations.degreeVec(19.375F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.175F, KeyframeAnimations.degreeVec(38.75F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2625F, KeyframeAnimations.degreeVec(58.125F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.35F, KeyframeAnimations.degreeVec(77.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.26667F, KeyframeAnimations.degreeVec(77.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.35417F, KeyframeAnimations.degreeVec(58.125F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.44167F, KeyframeAnimations.degreeVec(38.75F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.52917F, KeyframeAnimations.degreeVec(19.375F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.61667F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone2", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.0875F, KeyframeAnimations.posVec(0F, -4.77442F, -3.37523F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.175F, KeyframeAnimations.posVec(0F, -9.54884F, -6.75046F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2625F, KeyframeAnimations.posVec(0F, -14.32326F, -10.1257F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.35F, KeyframeAnimations.posVec(0F, -19.09768F, -13.50093F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.26667F, KeyframeAnimations.posVec(0F, -19.09768F, -13.50093F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.35417F, KeyframeAnimations.posVec(0F, -14.32326F, -10.1257F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.44167F, KeyframeAnimations.posVec(0F, -9.54884F, -6.75046F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.52917F, KeyframeAnimations.posVec(0F, -4.77442F, -3.37523F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.61667F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.0875F, KeyframeAnimations.degreeVec(19.375F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.175F, KeyframeAnimations.degreeVec(38.75F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2625F, KeyframeAnimations.degreeVec(58.125F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.35F, KeyframeAnimations.degreeVec(77.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.6F, KeyframeAnimations.degreeVec(100F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.975F, KeyframeAnimations.degreeVec(75F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.26667F, KeyframeAnimations.degreeVec(75F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.35417F, KeyframeAnimations.degreeVec(56.25F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.44167F, KeyframeAnimations.degreeVec(37.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.52917F, KeyframeAnimations.degreeVec(18.75F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.61667F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone3", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.0875F, KeyframeAnimations.posVec(0F, -4.58446F, -3.07705F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.175F, KeyframeAnimations.posVec(0F, -9.16891F, -6.1541F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2625F, KeyframeAnimations.posVec(0F, -13.75337F, -9.23114F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.35F, KeyframeAnimations.posVec(0F, -18.33782F, -12.30819F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.26667F, KeyframeAnimations.posVec(0F, -18.33782F, -12.30819F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.35417F, KeyframeAnimations.posVec(0F, -13.75337F, -9.23114F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.44167F, KeyframeAnimations.posVec(0F, -9.16891F, -6.1541F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.52917F, KeyframeAnimations.posVec(0F, -4.58446F, -3.07705F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.61667F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone8", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.0875F, KeyframeAnimations.degreeVec(10.625F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.175F, KeyframeAnimations.degreeVec(21.25F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2625F, KeyframeAnimations.degreeVec(31.875F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.35F, KeyframeAnimations.degreeVec(42.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.26667F, KeyframeAnimations.degreeVec(42.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.35417F, KeyframeAnimations.degreeVec(31.875F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.44167F, KeyframeAnimations.degreeVec(21.25F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.52917F, KeyframeAnimations.degreeVec(10.625F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.61667F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone8", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.0875F, KeyframeAnimations.posVec(0F, -0.5F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.175F, KeyframeAnimations.posVec(0F, -1F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2625F, KeyframeAnimations.posVec(0F, -1.5F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.35F, KeyframeAnimations.posVec(0F, -2F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.26667F, KeyframeAnimations.posVec(0F, -2F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.35417F, KeyframeAnimations.posVec(0F, -1.5F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.44167F, KeyframeAnimations.posVec(0F, -1F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.52917F, KeyframeAnimations.posVec(0F, -0.5F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.61667F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone9", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.0875F, KeyframeAnimations.degreeVec(13.75F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.175F, KeyframeAnimations.degreeVec(27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2625F, KeyframeAnimations.degreeVec(41.25F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.35F, KeyframeAnimations.degreeVec(55F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.26667F, KeyframeAnimations.degreeVec(55F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.35417F, KeyframeAnimations.degreeVec(41.25F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.44167F, KeyframeAnimations.degreeVec(27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.52917F, KeyframeAnimations.degreeVec(13.75F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.61667F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone9", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.0875F, KeyframeAnimations.posVec(0F, -0.5F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.175F, KeyframeAnimations.posVec(0F, -1F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.2625F, KeyframeAnimations.posVec(0F, -1.5F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.35F, KeyframeAnimations.posVec(0F, -2F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.26667F, KeyframeAnimations.posVec(0F, -2F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.35417F, KeyframeAnimations.posVec(0F, -1.5F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.44167F, KeyframeAnimations.posVec(0F, -1F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.52917F, KeyframeAnimations.posVec(0F, -0.5F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.61667F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.build();

	public static final AnimationDefinition ROAR = AnimationDefinition.Builder.withLength(1.58333F)
			.addAnimation("bone2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.29167F, KeyframeAnimations.degreeVec(-27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.875F, KeyframeAnimations.degreeVec(-27.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.58333F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.29167F, KeyframeAnimations.degreeVec(12.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.875F, KeyframeAnimations.degreeVec(12.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.58333F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.build();

	public static final AnimationDefinition RUN = AnimationDefinition.Builder.withLength(0.54167F)
			.looping()
			.addAnimation("bone5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.04167F, KeyframeAnimations.degreeVec(2.5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.33333F, KeyframeAnimations.degreeVec(5F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.45833F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone6", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(60F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.45833F, KeyframeAnimations.degreeVec(60F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone6", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0F, KeyframeAnimations.posVec(0F, -1F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.25F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.45833F, KeyframeAnimations.posVec(0F, -1F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone7", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.25F, KeyframeAnimations.degreeVec(80F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.45833F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("bone7", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.25F, KeyframeAnimations.posVec(0F, -1F, 0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(0.45833F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)))
			.build();

	private GallilimusAnimations() {
	}
}
