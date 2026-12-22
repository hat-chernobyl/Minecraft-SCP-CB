package net.lanna.scp.entity.client;// Made with Blockbench 4.9.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

import net.lanna.scp.entity.animations.ModAnimatonDefinitions;
import net.lanna.scp.entity.custom.OldManEntity;
import net.lanna.scp.entity.custom.PlagueEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class PlagueModel<T extends Entity> extends HierarchicalModel<T> {
	private final ModelPart Plague;
	private final ModelPart Head;

	public PlagueModel(ModelPart root) {
		this.Plague = root.getChild("Plague");
		this.Head = Plague.getChild("Head");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Plague = partdefinition.addOrReplaceChild("Plague", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition Body = Plague.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(38, 14).addBox(8.0F, 0.0F, -3.0F, 0.0F, 4.0F, 6.0F, new CubeDeformation(0.001F))
				.texOffs(12, 34).addBox(-8.0F, 0.0F, -3.0F, 0.0F, 4.0F, 6.0F, new CubeDeformation(0.001F))
				.texOffs(40, 45).addBox(3.0F, 0.0F, -3.0F, 5.0F, 4.0F, 0.0F, new CubeDeformation(0.001F))
				.texOffs(0, 0).addBox(-1.0F, 0.0F, -3.0F, 4.0F, 3.0F, 0.0F, new CubeDeformation(0.001F))
				.texOffs(26, 44).addBox(-8.0F, 0.0F, -3.0F, 7.0F, 4.0F, 0.0F, new CubeDeformation(0.001F))
				.texOffs(20, 24).addBox(-8.0F, 0.0F, 3.0F, 16.0F, 4.0F, 0.0F, new CubeDeformation(0.001F))
				.texOffs(0, 18).addBox(-8.0F, 0.0F, -3.0F, 16.0F, 0.0F, 6.0F, new CubeDeformation(0.001F)), PartPose.offset(0.0F, -24.0F, 0.0F));

		PartDefinition Body_r1 = Body.addOrReplaceChild("Body_r1", CubeListBuilder.create().texOffs(0, 24).addBox(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));

		PartDefinition Head = Plague.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(29, 0).addBox(-2.5F, -3.0F, -5.0F, 5.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(38, 16).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 4.0F, 0.0F, new CubeDeformation(0.001F))
				.texOffs(40, 44).addBox(-3.5F, -8.0F, -4.0F, 7.0F, 1.0F, 0.0F, new CubeDeformation(0.001F))
				.texOffs(30, 49).addBox(-3.0F, -3.0F, -4.0F, 6.0F, 1.0F, 0.0F, new CubeDeformation(0.001F)), PartPose.offset(0.0F, -24.0F, 0.0F));

		PartDefinition cube_r1 = Head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(18, 46).addBox(-1.5F, -26.0F, -4.5F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Head_r1 = Head.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -33.0F, -4.0F, 10.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));

		PartDefinition LeftArm = Plague.addOrReplaceChild("LeftArm", CubeListBuilder.create(), PartPose.offset(-5.0F, -22.0F, 0.0F));

		PartDefinition Left_r1 = LeftArm.addOrReplaceChild("Left_r1", CubeListBuilder.create().texOffs(40, 28).addBox(-8.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, 22.0F, 0.0F, 0.0F, 0.0F, 0.0F));

		PartDefinition LeftLeg = Plague.addOrReplaceChild("LeftLeg", CubeListBuilder.create(), PartPose.offset(0.0F, -12.0F, 0.0F));

		PartDefinition Left_r2 = LeftLeg.addOrReplaceChild("Left_r2", CubeListBuilder.create().texOffs(0, 40).addBox(0.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));

		PartDefinition RightLeg = Plague.addOrReplaceChild("RightLeg", CubeListBuilder.create(), PartPose.offset(0.0F, -12.0F, 0.0F));

		PartDefinition Right_r1 = RightLeg.addOrReplaceChild("Right_r1", CubeListBuilder.create().texOffs(38, 0).addBox(-4.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));

		PartDefinition RightArm = Plague.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offset(6.0F, -24.0F, 0.0F));

		PartDefinition Right_r2 = RightArm.addOrReplaceChild("Right_r2", CubeListBuilder.create().texOffs(24, 28).addBox(4.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		this.applyHeadRotation(netHeadYaw, headPitch, ageInTicks);

		this.animateWalk(ModAnimatonDefinitions.PLAGUE_WALK, limbSwing, limbSwingAmount, 2f, 2.5f);
		this.animate(((PlagueEntity) entity).idleAnimationState, ModAnimatonDefinitions.PLAGUE_IDLE, ageInTicks, 1f);
	}

	private void applyHeadRotation(float pNetHeadYaw, float pHeadPitch, float pAgeInTicks) {
		pNetHeadYaw = Mth.clamp(pNetHeadYaw, -30.0F, 30.0F);
		pHeadPitch = Mth.clamp(pHeadPitch, -25.0F, 45.0F);

		this.Head.yRot = pNetHeadYaw * ((float)Math.PI / 180F);
		this.Head.xRot = pHeadPitch * ((float)Math.PI / 180F);
	}

	@Override
	public ModelPart root() {
		return Plague;
	}
}