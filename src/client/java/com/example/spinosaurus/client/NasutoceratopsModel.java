package com.example.spinosaurus.client;

import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class NasutoceratopsModel extends EntityModel<NasutoceratopsRenderState> {
	private final ModelPart chest;
	private final KeyframeAnimation stand;
	private final KeyframeAnimation run;
	private final KeyframeAnimation roar;

	public NasutoceratopsModel(ModelPart root) {
		super(root);
		this.chest = root.getChild("bone").getChild("chest");
		this.stand = NasutoceratopsAnimations.STAND.bake(root);
		this.run = NasutoceratopsAnimations.RUN.bake(root);
		this.roar = NasutoceratopsAnimations.ROAR.bake(root);
	}

	public static LayerDefinition createLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();

		PartDefinition bone = root.addOrReplaceChild("bone", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-10F, -25F, -19F, 20F, 19F, 37F),
				PartPose.offset(0F, 24F, 0.5F));

		PartDefinition bone2 = root.addOrReplaceChild("bone2", CubeListBuilder.create()
				.texOffs(60, 101).addBox(-3F, -1F, -4F, 6F, 12F, 7F),
				PartPose.offset(9F, 13F, -11.5F));

		PartDefinition bone3 = root.addOrReplaceChild("bone3", CubeListBuilder.create()
				.texOffs(0, 84).addBox(-4F, -2F, -4F, 6F, 14F, 9F),
				PartPose.offset(10F, 12F, 11.5F));

		PartDefinition bone4 = root.addOrReplaceChild("bone4", CubeListBuilder.create()
				.texOffs(86, 102).addBox(-2F, -1F, -5F, 6F, 12F, 7F),
				PartPose.offset(-10F, 13F, -10.5F));

		PartDefinition bone5 = root.addOrReplaceChild("bone5", CubeListBuilder.create()
				.texOffs(86, 79).addBox(-2F, -2F, -4F, 6F, 14F, 9F),
				PartPose.offset(-10F, 12F, 11.5F));

		PartDefinition bone6 = root.addOrReplaceChild("bone6", CubeListBuilder.create()
				.texOffs(50, 79).addBox(-4F, -9F, -9F, 8F, 12F, 10F)
				.texOffs(112, 102).addBox(-3F, -7F, -15F, 6F, 8F, 6F),
				PartPose.offset(0F, 10F, -23.5F));

		PartDefinition bone7 = root.addOrReplaceChild("bone7", CubeListBuilder.create()
				.texOffs(114, 8).addBox(-3F, -1F, -6F, 6F, 2F, 6F),
				PartPose.offset(0F, 12F, -32.5F));

		PartDefinition bone8 = root.addOrReplaceChild("bone8", CubeListBuilder.create(),
				PartPose.offset(0F, 24F, 0.5F));
		bone8.addOrReplaceChild("bone8_cube0", CubeListBuilder.create()
				.texOffs(0, 107).addBox(-3F, -10F, -5F, 6F, 10F, 7F),
				PartPose.offsetAndRotation(0F, -11F, -20F, -0.1309F, 0F, 0F));

		PartDefinition bone9 = root.addOrReplaceChild("bone9", CubeListBuilder.create()
				.texOffs(114, 34).addBox(5.5F, -26.5F, -40F, 2F, 2F, 7F),
				PartPose.offset(0F, 24F, 0.5F));
		bone9.addOrReplaceChild("bone9_cube0", CubeListBuilder.create()
				.texOffs(30, 84).addBox(-1F, -2F, -4F, 2F, 2F, 7F),
				PartPose.offsetAndRotation(5F, -23F, -31F, -0.43633F, -0.47997F, 0F));

		PartDefinition bone10 = root.addOrReplaceChild("bone10", CubeListBuilder.create()
				.texOffs(114, 25).addBox(-8F, -26.5F, -40F, 2F, 2F, 7F),
				PartPose.offset(0F, 24F, 0.5F));
		bone10.addOrReplaceChild("bone10_cube0", CubeListBuilder.create()
				.texOffs(114, 16).addBox(-1F, -2F, -4F, 2F, 2F, 7F),
				PartPose.offsetAndRotation(-5F, -23F, -31F, -0.43633F, 0.6545F, 0F));

		PartDefinition bone11 = root.addOrReplaceChild("bone11", CubeListBuilder.create(),
				PartPose.offset(0F, 1F, -22.5F));
		bone11.addOrReplaceChild("bone11_cube0", CubeListBuilder.create()
				.texOffs(94, 56).addBox(-7F, -15F, -1F, 14F, 17F, 2F),
				PartPose.offsetAndRotation(0F, 0F, 0F, -0.82903F, 0F, 0F));

		PartDefinition bone12 = root.addOrReplaceChild("bone12", CubeListBuilder.create(),
				PartPose.offset(0F, 7F, 18.5F));
		bone12.addOrReplaceChild("bone12_cube0", CubeListBuilder.create()
				.texOffs(0, 56).addBox(-5F, -8F, -5F, 10F, 13F, 15F),
				PartPose.offsetAndRotation(0F, 3F, 1F, -0.43633F, 0F, 0F));

		PartDefinition bone13 = root.addOrReplaceChild("bone13", CubeListBuilder.create()
				.texOffs(50, 56).addBox(-4F, -6F, -3F, 8F, 9F, 14F)
				.texOffs(114, 0).addBox(-4F, 3F, -3F, 8F, 2F, 6F),
				PartPose.offset(0F, 13F, 29.5F));

		PartDefinition bone14 = root.addOrReplaceChild("bone14", CubeListBuilder.create()
				.texOffs(30, 101).addBox(-2F, -5F, 0F, 4F, 5F, 11F)
				.texOffs(30, 93).addBox(-2F, 0F, 0F, 4F, 2F, 3F),
				PartPose.offset(0F, 12F, 40.5F));

		// Kiste fuer die Ausruestung (nur sichtbar, wenn ausgeruestet)
		bone.addOrReplaceChild("chest", CubeListBuilder.create()
				.texOffs(150, 0).addBox(-6.0F, -33.0F, 8.0F, 12.0F, 8.0F, 10.0F)
				.texOffs(150, 20).addBox(-6.0F, -36.0F, 8.0F, 12.0F, 3.0F, 10.0F)
				.texOffs(150, 36).addBox(-1.0F, -35.0F, 7.0F, 2.0F, 4.0F, 1.0F),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		return LayerDefinition.create(mesh, 256, 256);
	}

	@Override
	public void setupAnim(NasutoceratopsRenderState state) {
		super.setupAnim(state);

		this.chest.visible = state.hasChest;

		// Run folgt dem Lauftempo: schwerer Schritt, beim Rennen voll
		this.run.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 1.3F, 2.0F);
		this.stand.apply(state.standAnimationState, state.ageInTicks);
		this.roar.apply(state.roarAnimationState, state.ageInTicks);
	}
}
