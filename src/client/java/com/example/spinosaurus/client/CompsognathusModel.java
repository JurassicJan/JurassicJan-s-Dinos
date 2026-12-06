package com.example.spinosaurus.client;

import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class CompsognathusModel extends EntityModel<CompsognathusRenderState> {
	private final KeyframeAnimation stand;
	private final KeyframeAnimation run;
	private final KeyframeAnimation attack;

	public CompsognathusModel(ModelPart root) {
		super(root);
		this.stand = CompsognathusAnimations.STAND.bake(root);
		this.run = CompsognathusAnimations.RUN.bake(root);
		this.attack = CompsognathusAnimations.ATTACK.bake(root);
	}

	public static LayerDefinition createLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();

		PartDefinition bone = root.addOrReplaceChild("bone", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-3F, -5F, 0.5F, 5F, 2F, 2F),
				PartPose.offset(-2F, 24F, -1.5F));

		PartDefinition bone2 = root.addOrReplaceChild("bone2", CubeListBuilder.create(),
				PartPose.offset(-5F, 20F, 0F));
		bone2.addOrReplaceChild("bone2_cube0", CubeListBuilder.create()
				.texOffs(0, 6).addBox(0F, -3F, 0F, 1F, 4F, 1F),
				PartPose.offsetAndRotation(-0.15476F, -0.18738F, -0.5F, 0F, 0F, -0.43633F));

		PartDefinition bone3 = root.addOrReplaceChild("bone3", CubeListBuilder.create(),
				PartPose.offset(-6F, 18F, 0F));
		bone3.addOrReplaceChild("bone3_cube0", CubeListBuilder.create()
				.texOffs(4, 6).addBox(-1F, 0F, 0F, 1F, 3F, 1F),
				PartPose.offsetAndRotation(0F, 0F, -0.5F, 0F, 0F, 1.5708F));

		PartDefinition bone4 = root.addOrReplaceChild("bone4", CubeListBuilder.create(),
				PartPose.offset(-6F, 18F, 0F));
		bone4.addOrReplaceChild("bone4_cube0", CubeListBuilder.create()
				.texOffs(8, 10).addBox(0F, 0F, 0F, 0F, 3F, 1F),
				PartPose.offsetAndRotation(0F, 0F, -0.5F, 0F, 0F, 1.5708F));

		PartDefinition bone5 = root.addOrReplaceChild("bone5", CubeListBuilder.create()
				.texOffs(8, 7).addBox(-1F, 0F, -1F, 1F, 2F, 1F)
				.texOffs(10, 10).addBox(0F, 2F, -1F, 0F, 2F, 1F)
				.texOffs(10, 4).addBox(-1F, 4F, -1F, 1F, 0F, 1F),
				PartPose.offset(-1F, 20F, -0.5F));

		PartDefinition bone6 = root.addOrReplaceChild("bone6", CubeListBuilder.create()
				.texOffs(4, 10).addBox(0F, 0F, 0F, 1F, 2F, 1F)
				.texOffs(0, 11).addBox(1F, 2F, 0F, 0F, 2F, 1F)
				.texOffs(10, 5).addBox(0F, 4F, 0F, 1F, 0F, 1F),
				PartPose.offset(-2F, 20F, 0.5F));

		PartDefinition bone9 = root.addOrReplaceChild("bone9", CubeListBuilder.create()
				.texOffs(2, 11).addBox(0F, 0F, -0.05F, 1F, 2F, 0F),
				PartPose.offset(-4F, 20F, -1F));

		PartDefinition bone10 = root.addOrReplaceChild("bone10", CubeListBuilder.create()
				.texOffs(12, 7).addBox(0F, 0F, 0.04F, 1F, 2F, 0F),
				PartPose.offset(-4F, 20F, 1F));

		PartDefinition bone11 = root.addOrReplaceChild("bone11", CubeListBuilder.create()
				.texOffs(0, 4).addBox(0F, -1F, -0.5F, 4F, 1F, 1F),
				PartPose.offset(0F, 20F, 0F));

		PartDefinition bone12 = root.addOrReplaceChild("bone12", CubeListBuilder.create()
				.texOffs(8, 6).addBox(0F, 0F, 0F, 3F, 1F, 0F),
				PartPose.offset(4F, 19F, 0F));

		return LayerDefinition.create(mesh, 16, 16);
	}

	@Override
	public void setupAnim(CompsognathusRenderState state) {
		super.setupAnim(state);

		// Das Blockbench-Modell liegt entlang der X-Achse, der Kopf muss nach vorne zeigen
		this.root.yRot = (float) (-Math.PI / 2.0);

		this.run.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 1.4F, 1.5F);
		this.stand.apply(state.standAnimationState, state.ageInTicks);
		this.attack.apply(state.attackAnimationState, state.ageInTicks);
	}
}
