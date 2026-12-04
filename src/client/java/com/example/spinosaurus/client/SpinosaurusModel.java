package com.example.spinosaurus.client;

import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class SpinosaurusModel extends EntityModel<SpinosaurusRenderState> {
	private final ModelPart bone4;
	private final ModelPart bone5;
	private final ModelPart bone9;
	private final ModelPart bone10;
	private final ModelPart bone12;
	private final ModelPart bone13;
	private final ModelPart bone14;
	private final KeyframeAnimation stand;
	private final KeyframeAnimation roar;
	private final KeyframeAnimation attack;

	public SpinosaurusModel(ModelPart root) {
		super(root);
		this.bone4 = root.getChild("bone4");
		this.bone5 = root.getChild("bone5");
		this.bone9 = root.getChild("bone9");
		this.bone10 = root.getChild("bone10");
		this.bone12 = root.getChild("bone12");
		this.bone13 = root.getChild("bone13");
		this.bone14 = root.getChild("bone14");
		this.stand = SpinosaurusAnimations.STAND.bake(root);
		this.roar = SpinosaurusAnimations.ROAR.bake(root);
		this.attack = SpinosaurusAnimations.ATTACK.bake(root);
	}

	public static LayerDefinition createLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();

		PartDefinition bone11 = root.addOrReplaceChild("bone11", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-8F, -12F, -21F, 16F, 16F, 32F)
				.texOffs(0, 48).addBox(-2F, -27F, -21F, 4F, 15F, 32F),
				PartPose.offset(0F, 6F, 1F));

		PartDefinition bone = root.addOrReplaceChild("bone", CubeListBuilder.create()
				.texOffs(93, 26).addBox(-4F, -4F, -11F, 8F, 8F, 14F)
				.texOffs(58, 120).addBox(-4F, -18F, -11F, 8F, 14F, 9F),
				PartPose.offset(0F, 2F, -20F));

		PartDefinition bone2 = root.addOrReplaceChild("bone2", CubeListBuilder.create()
				.texOffs(0, 126).addBox(-5F, -5F, -8F, 10F, 5F, 8F)
				.texOffs(134, 29).addBox(-2F, -4F, -19F, 4F, 4F, 11F)
				.texOffs(128, 113).addBox(-3F, -4F, -22F, 6F, 4F, 3F)
				.texOffs(0, 139).addBox(1F, -0.60876F, -18.20665F, 0F, 2F, 11F)
				.texOffs(22, 139).addBox(-1F, -0.60876F, -18.20665F, 0F, 2F, 11F)
				.texOffs(0, -1).addBox(4F, -7F, -8F, 1F, 2F, 3F)
				.texOffs(0, -1).addBox(-5F, -7F, -8F, 1F, 2F, 3F),
				PartPose.offset(0F, -13F, -28F));

		PartDefinition bone3 = root.addOrReplaceChild("bone3", CubeListBuilder.create()
				.texOffs(128, 98).addBox(-2F, -1F, -18F, 4F, 4F, 11F)
				.texOffs(146, 113).addBox(-3F, -1F, -21F, 6F, 4F, 3F)
				.texOffs(128, 85).addBox(-5F, -1F, -7F, 10F, 5F, 8F)
				.texOffs(44, 143).addBox(-1F, -1.60876F, -17.20665F, 0F, 1F, 11F)
				.texOffs(152, 5).addBox(3F, -1F, -3F, 1F, 4F, 2F)
				.texOffs(152, 11).addBox(-4F, -1F, -3F, 1F, 4F, 2F)
				.texOffs(36, 126).addBox(1F, -1.60876F, -17.20665F, 0F, 2F, 11F),
				PartPose.offset(0F, -12F, -29F));

		PartDefinition bone4 = root.addOrReplaceChild("bone4", CubeListBuilder.create()
				.texOffs(140, 76).addBox(-3F, 0F, -3F, 6F, 3F, 6F)
				.texOffs(44, 139).addBox(-3F, 1F, -4F, 6F, 2F, 1F),
				PartPose.offset(8F, 21F, 3F));
		bone4.addOrReplaceChild("bone4_cube0", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1F, -2F, -1F, 2F, 1F, 2F),
				PartPose.offsetAndRotation(2F, 3F, -4F, 0.74176F, -0.39270F, 0F));
		bone4.addOrReplaceChild("bone4_cube1", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1F, -2F, -1F, 2F, 1F, 2F),
				PartPose.offsetAndRotation(0F, 3F, -4F, 0.74176F, 0F, 0F));
		bone4.addOrReplaceChild("bone4_cube2", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1F, -2F, -1F, 2F, 1F, 2F),
				PartPose.offsetAndRotation(-2F, 3F, -4F, 0.74176F, 0.39270F, 0F));

		PartDefinition bone5 = root.addOrReplaceChild("bone5", CubeListBuilder.create()
				.texOffs(82, 144).addBox(-3F, 0F, -3F, 6F, 3F, 6F)
				.texOffs(0, 152).addBox(-3F, 1F, -4F, 6F, 2F, 1F),
				PartPose.offset(-8F, 21F, 3F));
		bone5.addOrReplaceChild("bone5_cube0", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1F, -2F, -1F, 2F, 1F, 2F),
				PartPose.offsetAndRotation(-2F, 3F, -4F, 0.74176F, 0.39270F, 0F));
		bone5.addOrReplaceChild("bone5_cube1", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1F, -2F, -1F, 2F, 1F, 2F),
				PartPose.offsetAndRotation(0F, 3F, -4F, 0.74176F, 0F, 0F));
		bone5.addOrReplaceChild("bone5_cube2", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1F, -2F, -1F, 2F, 1F, 2F),
				PartPose.offsetAndRotation(2F, 3F, -4F, 0.74176F, -0.39270F, 0F));

		PartDefinition bone6 = root.addOrReplaceChild("bone6", CubeListBuilder.create()
				.texOffs(122, 144).addBox(0F, 4F, -8F, 4F, 5F, 5F)
				.texOffs(140, 44).addBox(0F, -2F, -3F, 4F, 11F, 5F)
				.texOffs(58, 95).addBox(3F, 4F, -12F, 1F, 1F, 4F)
				.texOffs(58, 100).addBox(3F, 6F, -12F, 1F, 1F, 4F)
				.texOffs(58, 115).addBox(3F, 8F, -12F, 1F, 1F, 4F),
				PartPose.offsetAndRotation(7F, 7.22354F, -16.89778F, 1.30900F, 0F, 0F));

		PartDefinition bone7 = root.addOrReplaceChild("bone7", CubeListBuilder.create()
				.texOffs(140, 144).addBox(-1F, 4F, -8F, 4F, 5F, 5F)
				.texOffs(140, 60).addBox(-1F, -2F, -3F, 4F, 11F, 5F)
				.texOffs(58, 105).addBox(-1F, 4F, -12F, 1F, 1F, 4F)
				.texOffs(58, 110).addBox(-1F, 6F, -12F, 1F, 1F, 4F)
				.texOffs(152, 0).addBox(-1F, 8F, -12F, 1F, 1F, 4F),
				PartPose.offsetAndRotation(-10F, 7.22354F, -16.89778F, 1.30900F, 0F, 0F));

		PartDefinition bone8 = root.addOrReplaceChild("bone8", CubeListBuilder.create()
				.texOffs(171, 43).addBox(-5F, -7F, 2F, 10F, 12F, 25F)
				.texOffs(1, 96).addBox(-2F, -12F, 2F, 4F, 5F, 25F),
				PartPose.offsetAndRotation(0F, 2.31596F, 8.12061F, -0.34907F, 0F, 0F));

		PartDefinition bone9 = root.addOrReplaceChild("bone9", CubeListBuilder.create()
				.texOffs(92, 120).addBox(-3F, -4F, -5F, 6F, 14F, 10F),
				PartPose.offset(8F, 2F, 5F));

		PartDefinition bone10 = root.addOrReplaceChild("bone10", CubeListBuilder.create()
				.texOffs(124, 120).addBox(-3F, -5F, -5F, 6F, 14F, 10F),
				PartPose.offset(-8F, 3F, 5F));

		PartDefinition bone12 = root.addOrReplaceChild("bone12", CubeListBuilder.create(),
				PartPose.offset(8F, 12F, 9F));
		bone12.addOrReplaceChild("bone12_cube0", CubeListBuilder.create()
				.texOffs(66, 143).addBox(-3F, -7F, -2F, 4F, 13F, 4F),
				PartPose.offsetAndRotation(1F, 5F, -3F, -0.56723F, 0F, 0F));

		PartDefinition bone13 = root.addOrReplaceChild("bone13", CubeListBuilder.create(),
				PartPose.offset(-8F, 12F, 8F));
		bone13.addOrReplaceChild("bone13_cube0", CubeListBuilder.create()
				.texOffs(106, 144).addBox(-19F, -7F, -2F, 4F, 13F, 4F),
				PartPose.offsetAndRotation(17F, 5F, -2F, -0.56723F, 0F, 0F));

		PartDefinition bone14 = root.addOrReplaceChild("bone14", CubeListBuilder.create()
				.texOffs(70, 85).addBox(-2F, 4F, -2F, 4F, 10F, 25F)
				.texOffs(96, 0).addBox(-2F, 0F, -2F, 4F, 4F, 25F),
				PartPose.offsetAndRotation(0F, 2.60141F, 38.90743F, -0.30543F, 0F, 0F));

		return LayerDefinition.create(mesh, 256, 256);
	}

	@Override
	public void setupAnim(SpinosaurusRenderState state) {
		super.setupAnim(state);

		// Laufbewegung (dafuer gibt es keine Blockbench-Animation)
		float amount = Math.min(state.walkAnimationSpeed, 1.0F);
		float swing = Mth.cos(state.walkAnimationPos * 0.5F) * 0.45F * amount;
		swingLeg(this.bone9, this.bone12, this.bone4, swing);
		swingLeg(this.bone10, this.bone13, this.bone5, -swing);
		this.bone14.yRot += Mth.sin(state.walkAnimationPos * 0.25F) * 0.15F * amount;

		this.stand.apply(state.standAnimationState, state.ageInTicks);
		this.roar.apply(state.roarAnimationState, state.ageInTicks);
		this.attack.apply(state.attackAnimationState, state.ageInTicks);
	}

	/** Die Beinteile sind eigene Bones, deshalb drehen sie sich gemeinsam um die Huefte. */
	private static void swingLeg(ModelPart thigh, ModelPart shin, ModelPart foot, float angle) {
		float hipY = thigh.y;
		float hipZ = thigh.z;
		thigh.xRot += angle;
		shin.xRot += angle;
		orbit(shin, hipY, hipZ, angle);
		orbit(foot, hipY, hipZ, angle);
	}

	private static void orbit(ModelPart part, float pivotY, float pivotZ, float angle) {
		float y = part.y - pivotY;
		float z = part.z - pivotZ;
		float cos = Mth.cos(angle);
		float sin = Mth.sin(angle);
		part.y = pivotY + y * cos - z * sin;
		part.z = pivotZ + y * sin + z * cos;
	}
}
