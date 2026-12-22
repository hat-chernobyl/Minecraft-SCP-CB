package net.lanna.scp.entity.client;// Made with Blockbench 4.9.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class ShyGuyRageModel<T extends Entity> extends HierarchicalModel<T> {
	private final ModelPart ShyGuyRage;

	public ShyGuyRageModel(ModelPart root) {
		this.ShyGuyRage = root.getChild("ShyGuyRage");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition ShyGuyRage = partdefinition.addOrReplaceChild("ShyGuyRage", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition Head = ShyGuyRage.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offset(0.0F, -6.51F, 0.0F));

		PartDefinition Head_r1 = Head.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -30.11F, 8.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 5.6F, 1.0472F, 0.0F, 0.0F));

		PartDefinition Body = ShyGuyRage.addOrReplaceChild("Body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r1 = Body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(24, 0).addBox(-3.0F, -26.32F, -1.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 16).addBox(-5.0F, -24.81F, -1.5F, 8.0F, 9.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.51F, 5.6F, 0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r2 = Body.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(26, 16).addBox(-4.5F, -17.09F, 0.25F, 7.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.51F, 6.0F, 0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r3 = Body.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(21, 25).addBox(-5.0F, -14.2301F, 1.0F, 8.0F, 4.0F, 5.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, -4.51F, 5.6F, 0.7418F, 0.0F, 0.0F));

		PartDefinition ArmL = ShyGuyRage.addOrReplaceChild("ArmL", CubeListBuilder.create(), PartPose.offset(4.0F, -30.0F, 0.0F));

		PartDefinition ArmL2 = ArmL.addOrReplaceChild("ArmL2", CubeListBuilder.create(), PartPose.offset(-4.0F, 23.49F, 0.0F));

		PartDefinition cube_r4 = ArmL2.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(40, 0).addBox(-3.5F, 14.3499F, 4.5F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(10.0F, 2.465F, 4.6F, -2.6965F, -0.2618F, -0.4014F));

		PartDefinition ArmL1 = ArmL.addOrReplaceChild("ArmL1", CubeListBuilder.create(), PartPose.offset(-4.0F, 23.49F, 0.0F));

		PartDefinition cube_r5 = ArmL1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(40, 34).addBox(-3.5F, -22.02F, -11.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.0F, 2.465F, 4.6F, 0.0436F, -0.2618F, -0.4014F));

		PartDefinition ArmR = ShyGuyRage.addOrReplaceChild("ArmR", CubeListBuilder.create(), PartPose.offset(-4.0F, -30.0F, 0.0F));

		PartDefinition ArmR2 = ArmR.addOrReplaceChild("ArmR2", CubeListBuilder.create(), PartPose.offset(4.0F, 23.955F, -1.0F));

		PartDefinition cube_r6 = ArmR2.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(8, 42).addBox(-3.0F, 2.3366F, 10.1393F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(-9.0F, -12.0F, 5.6F, -2.7053F, -0.2618F, 0.4014F));

		PartDefinition ArmR1 = ArmR.addOrReplaceChild("ArmR1", CubeListBuilder.create(), PartPose.offset(4.0F, 30.0F, 0.0F));

		PartDefinition cube_r7 = ArmR1.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 42).addBox(-16.0F, -18.02F, -8.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.045F, 4.6F, 0.0322F, -0.268F, 0.4031F));

		PartDefinition LegL = ShyGuyRage.addOrReplaceChild("LegL", CubeListBuilder.create(), PartPose.offset(1.5F, -17.0F, 0.0F));

		PartDefinition LegL1 = LegL.addOrReplaceChild("LegL1", CubeListBuilder.create(), PartPose.offset(-1.5F, 17.0F, 0.0F));

		PartDefinition cube_r8 = LegL1.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(10, 30).addBox(0.0F, -10.0F, -6.0F, 3.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.51F, 1.35F, -0.6109F, 0.0F, 0.0F));

		PartDefinition LegL2 = LegL.addOrReplaceChild("LegL2", CubeListBuilder.create(), PartPose.offset(-1.5F, 17.0F, 0.0F));

		PartDefinition cube_r9 = LegL2.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(0, 30).addBox(0.0F, -4.2226F, -3.75F, 3.0F, 10.0F, 2.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, -6.51F, 1.75F, 0.6109F, 0.0F, 0.0F));

		PartDefinition LegR = ShyGuyRage.addOrReplaceChild("LegR", CubeListBuilder.create(), PartPose.offset(-1.5F, -17.0F, 0.0F));

		PartDefinition LegR1 = LegR.addOrReplaceChild("LegR1", CubeListBuilder.create(), PartPose.offset(1.5F, 17.0F, 0.0F));

		PartDefinition cube_r10 = LegR1.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(30, 34).addBox(0.0F, -10.0F, -6.0F, 3.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -4.51F, 1.35F, -0.6109F, 0.0F, 0.0F));

		PartDefinition LegR2 = LegR.addOrReplaceChild("LegR2", CubeListBuilder.create(), PartPose.offset(1.5F, 17.0F, 0.0F));

		PartDefinition cube_r11 = LegR2.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(20, 34).addBox(0.0F, -3.7226F, -4.25F, 3.0F, 10.0F, 2.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(-5.0F, -6.51F, 1.75F, 0.3491F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		ShyGuyRage.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart root() {
		return null;
	}
}