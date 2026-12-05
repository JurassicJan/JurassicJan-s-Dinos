package com.example.spinosaurus.client;

import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class GallilimusModel extends EntityModel<GallilimusRenderState> {
	private final KeyframeAnimation stand;
	private final KeyframeAnimation eat;
	private final KeyframeAnimation roar;
	private final KeyframeAnimation run;

	public GallilimusModel(ModelPart root) {
		super(root);
		this.stand = GallilimusAnimations.STAND.bake(root);
		this.eat = GallilimusAnimations.EAT.bake(root);
		this.roar = GallilimusAnimations.ROAR.bake(root);
		this.run = GallilimusAnimations.RUN.bake(root);
	}

	public static LayerDefinition createLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();

		PartDefinition bone = root.addOrReplaceChild("bone", CubeListBuilder.create()
				.texOffs(42, 2).addBox(-2F, -2F, -1F, 4F, 2F, 4F)
				.texOffs(40, 36).addBox(-1F, -18F, -3F, 2F, 16F, 2F)
				.texOffs(0, 45).addBox(-2F, -6F, -4F, 4F, 6F, 3F),
				PartPose.offsetAndRotation(0F, 14F, -8F, -0.1309F, 0F, 0F));

		PartDefinition bone2 = root.addOrReplaceChild("bone2", CubeListBuilder.create()
				.texOffs(54, 12).addBox(-1F, -3F, -2F, 0F, 1F, 2F)
				.texOffs(50, 31).addBox(-1F, -2F, -3F, 2F, 2F, 3F)
				.texOffs(54, 15).addBox(1F, -3F, -2F, 0F, 1F, 2F)
				.texOffs(0, 54).addBox(-0.5F, -2F, -6F, 1F, 2F, 3F),
				PartPose.offset(0F, -2F, -8F));

		PartDefinition bone3 = root.addOrReplaceChild("bone3", CubeListBuilder.create()
				.texOffs(8, 54).addBox(-0.5F, -1F, -6F, 1F, 1F, 3F)
				.texOffs(40, 18).addBox(-1F, -1F, -3F, 2F, 1F, 3F),
				PartPose.offset(0F, -1F, -8F));

		PartDefinition bone5 = root.addOrReplaceChild("bone5", CubeListBuilder.create()
				.texOffs(26, 22).addBox(0F, -12F, 23F, 0F, 2F, 12F),
				PartPose.offset(0F, 24F, 0F));
		bone5.addOrReplaceChild("bone5_cube0", CubeListBuilder.create()
				.texOffs(40, 8).addBox(-1F, -1F, 0F, 2F, 5F, 5F),
				PartPose.offsetAndRotation(0F, -13F, 8F, -0.04363F, 0F, 0F));
		bone5.addOrReplaceChild("bone5_cube1", CubeListBuilder.create()
				.texOffs(0, 22).addBox(-1F, 0F, -1F, 2F, 3F, 11F),
				PartPose.offsetAndRotation(0F, -13F, 14F, -0.08727F, 0F, 0F));

		PartDefinition bone6 = root.addOrReplaceChild("bone6", CubeListBuilder.create(),
				PartPose.offsetAndRotation(3F, 13F, 3F, 0.47997F, 0F, 0F));
		bone6.addOrReplaceChild("bone6_cube0", CubeListBuilder.create()
				.texOffs(14, 45).addBox(-2F, -2F, -2F, 3F, 5F, 4F),
				PartPose.offsetAndRotation(1F, 1F, 0F, 0.74176F, 0F, 0F));
		bone6.addOrReplaceChild("bone6_cube1", CubeListBuilder.create()
				.texOffs(0, 36).addBox(-1F, 3F, -9F, 1F, 0F, 9F),
				PartPose.offsetAndRotation(1F, 1F, 0F, 0.61087F, 0F, 0F));
		bone6.addOrReplaceChild("bone6_cube2", CubeListBuilder.create()
				.texOffs(28, 51).addBox(3F, -1F, -6F, 2F, 1F, 3F),
				PartPose.offsetAndRotation(-3F, 11F, -3F, -0.47997F, 0F, 0F));

		PartDefinition bone7 = root.addOrReplaceChild("bone7", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-4F, 13F, 3F, 0.47997F, 0F, 0F));
		bone7.addOrReplaceChild("bone7_cube0", CubeListBuilder.create()
				.texOffs(48, 36).addBox(-2F, -2F, -2F, 3F, 5F, 4F),
				PartPose.offsetAndRotation(1F, 1F, 0F, 0.74176F, 0F, 0F));
		bone7.addOrReplaceChild("bone7_cube1", CubeListBuilder.create()
				.texOffs(20, 36).addBox(-1F, 3F, -9F, 1F, 0F, 9F),
				PartPose.offsetAndRotation(1F, 1F, 0F, 0.61087F, 0F, 0F));
		bone7.addOrReplaceChild("bone7_cube2", CubeListBuilder.create()
				.texOffs(48, 52).addBox(2F, -1F, -6F, 2F, 1F, 3F),
				PartPose.offsetAndRotation(-3F, 11F, -3F, -0.47997F, 0F, 0F));

		PartDefinition bone8 = root.addOrReplaceChild("bone8", CubeListBuilder.create(),
				PartPose.offset(3F, 14F, -5F));
		bone8.addOrReplaceChild("bone8_cube0", CubeListBuilder.create()
				.texOffs(54, 8).addBox(-1F, 0.46565F, -1.76136F, 1F, 0F, 2F),
				PartPose.offsetAndRotation(1F, 2F, -5F, 1.52716F, 0F, 0F));
		bone8.addOrReplaceChild("bone8_cube1", CubeListBuilder.create()
				.texOffs(48, 45).addBox(-1F, -3F, -6F, 1F, 1F, 6F),
				PartPose.offsetAndRotation(1F, 5F, 1F, -0.08727F, 0F, 0F));
		bone8.addOrReplaceChild("bone8_cube2", CubeListBuilder.create()
				.texOffs(28, 45).addBox(0F, -0.96472F, -1.1363F, 1F, 2F, 4F),
				PartPose.offsetAndRotation(0F, 0F, 0F, -1.309F, 0F, 0F));

		PartDefinition bone9 = root.addOrReplaceChild("bone9", CubeListBuilder.create(),
				PartPose.offset(-3F, 14F, -4F));
		bone9.addOrReplaceChild("bone9_cube0", CubeListBuilder.create()
				.texOffs(50, 18).addBox(-1F, -3F, -6F, 1F, 1F, 6F),
				PartPose.offsetAndRotation(0F, 5F, 0F, -0.08727F, 0F, 0F));
		bone9.addOrReplaceChild("bone9_cube1", CubeListBuilder.create()
				.texOffs(50, 25).addBox(-1F, -2F, -5F, 1F, 2F, 4F),
				PartPose.offsetAndRotation(0F, 4F, -1F, -1.309F, 0F, 0F));
		bone9.addOrReplaceChild("bone9_cube2", CubeListBuilder.create()
				.texOffs(54, 10).addBox(-8F, 0.46565F, -1.76136F, 1F, 0F, 2F),
				PartPose.offsetAndRotation(7F, 2F, -6F, 1.52716F, 0F, 0F));

		PartDefinition bone4 = root.addOrReplaceChild("bone4", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3F, -15F, -6F, 6F, 8F, 14F),
				PartPose.offset(0F, 24F, 0F));

		return LayerDefinition.create(mesh, 64, 64);
	}

	@Override
	public void setupAnim(GallilimusRenderState state) {
		super.setupAnim(state);

		// Run folgt der Laufgeschwindigkeit: beim Schlendern kleiner, beim Rennen voll
		this.run.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 1.2F, 1.5F);
		this.stand.apply(state.standAnimationState, state.ageInTicks);
		this.eat.apply(state.eatAnimationState, state.ageInTicks);
		this.roar.apply(state.roarAnimationState, state.ageInTicks);
	}
}
