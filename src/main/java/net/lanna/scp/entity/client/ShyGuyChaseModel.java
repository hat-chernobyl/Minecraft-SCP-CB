package net.lanna.scp.entity.client;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.lanna.scp.entity.animations.ModAnimatonDefinitions;
import net.lanna.scp.entity.custom.ShyGuyChaseEntity;
import net.lanna.scp.entity.custom.ShyGuyEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class ShyGuyChaseModel<T extends Entity> extends HierarchicalModel<T> {
	private final ModelPart ShyGuy;
	private final ModelPart Head;

	public ShyGuyChaseModel(ModelPart root) {
		this.ShyGuy = root.getChild("ShyGuy");
		this.Head = ShyGuy.getChild("Head");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition ShyGuy = partdefinition.addOrReplaceChild("ShyGuy", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition Head = ShyGuy.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -33.11F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.51F, 0.0F));

		PartDefinition Body = ShyGuy.addOrReplaceChild("Body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r1 = Body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(24, 0).addBox(-3.0F, -26.32F, -1.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 16).addBox(-5.0F, -24.81F, -1.5F, 8.0F, 9.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.51F, 0.0F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r2 = Body.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(26, 16).addBox(-4.5F, -17.09F, 1.5F, 7.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(21, 25).addBox(-5.0F, -14.2301F, 1.0F, 8.0F, 4.0F, 5.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, -6.51F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition ArmL = ShyGuy.addOrReplaceChild("ArmL", CubeListBuilder.create(), PartPose.offset(4.0F, -30.0F, 0.0F));

		PartDefinition ArmL2 = ArmL.addOrReplaceChild("ArmL2", CubeListBuilder.create(), PartPose.offset(-4.0F, 23.49F, 0.0F));

		PartDefinition cube_r3 = ArmL2.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(40, 0).addBox(-7.0F, -15.6501F, -2.5F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(10.0F, -18.535F, -24.0F, -1.6581F, 0.0F, 0.0F));

		PartDefinition ArmL1 = ArmL.addOrReplaceChild("ArmL1", CubeListBuilder.create(), PartPose.offset(-4.0F, 23.49F, 0.0F));

		PartDefinition cube_r4 = ArmL1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(40, 34).addBox(-7.0F, -24.02F, 6.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.0F, -18.535F, -24.0F, -1.0908F, 0.0F, 0.0F));

		PartDefinition ArmR = ShyGuy.addOrReplaceChild("ArmR", CubeListBuilder.create(), PartPose.offset(-4.0F, -30.0F, 0.0F));

		PartDefinition ArmR2 = ArmR.addOrReplaceChild("ArmR2", CubeListBuilder.create(), PartPose.offset(4.0F, 23.955F, -1.0F));

		PartDefinition cube_r5 = ArmR2.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(8, 42).addBox(-7.0F, -15.6501F, -2.25F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, -19.0F, -22.0F, -1.6144F, 0.0F, 0.0F));

		PartDefinition ArmR1 = ArmR.addOrReplaceChild("ArmR1", CubeListBuilder.create(), PartPose.offset(4.0F, 30.0F, 0.0F));

		PartDefinition cube_r6 = ArmR1.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 42).addBox(-7.0F, -24.02F, 6.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -25.045F, -23.0F, -1.0472F, 0.0F, 0.0F));

		PartDefinition LegL = ShyGuy.addOrReplaceChild("LegL", CubeListBuilder.create(), PartPose.offset(1.5F, -17.0F, 0.0F));

		PartDefinition LegL1 = LegL.addOrReplaceChild("LegL1", CubeListBuilder.create(), PartPose.offset(-1.5F, 17.0F, 0.0F));

		PartDefinition cube_r7 = LegL1.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(10, 30).addBox(0.0F, -10.0F, -6.0F, 3.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.51F, 1.75F, -0.3927F, 0.0F, 0.0F));

		PartDefinition LegL2 = LegL.addOrReplaceChild("LegL2", CubeListBuilder.create(), PartPose.offset(-1.5F, 17.0F, 0.0F));

		PartDefinition cube_r8 = LegL2.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 30).addBox(0.0F, -3.7226F, -4.25F, 3.0F, 10.0F, 2.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, -6.51F, 1.75F, 0.3491F, 0.0F, 0.0F));

		PartDefinition LegR = ShyGuy.addOrReplaceChild("LegR", CubeListBuilder.create(), PartPose.offset(-1.5F, -17.0F, 0.0F));

		PartDefinition LegR1 = LegR.addOrReplaceChild("LegR1", CubeListBuilder.create(), PartPose.offset(1.5F, 17.0F, 0.0F));

		PartDefinition cube_r9 = LegR1.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(30, 34).addBox(0.0F, -10.0F, -6.0F, 3.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -7.51F, 3.75F, -0.1745F, 0.0F, 0.0F));

		PartDefinition LegR2 = LegR.addOrReplaceChild("LegR2", CubeListBuilder.create(), PartPose.offset(1.5F, 17.0F, 0.0F));

		PartDefinition cube_r10 = LegR2.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(20, 34).addBox(0.0F, -3.7226F, -4.25F, 3.0F, 10.0F, 2.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(-5.0F, -7.51F, 3.75F, 0.5672F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		this.applyHeadRotation(netHeadYaw, headPitch, ageInTicks);

		this.animateWalk(ModAnimatonDefinitions.SHYGUYCHASE_RUN, limbSwing, limbSwingAmount, 2f, 2.5f);
		this.animate(((ShyGuyChaseEntity) entity).idleAnimationState, ModAnimatonDefinitions.SHYGUYCHASE_IDLE, ageInTicks, 1f);
	}

	private void applyHeadRotation(float pNetHeadYaw, float pHeadPitch, float pAgeInTicks) {
		pNetHeadYaw = Mth.clamp(pNetHeadYaw, -30.0F, 30.0F);
		pHeadPitch = Mth.clamp(pHeadPitch, -25.0F, 45.0F);

		this.Head.yRot = pNetHeadYaw * ((float)Math.PI / 180F);
		this.Head.xRot = pHeadPitch * ((float)Math.PI / 180F);
	}

	@Override
	public ModelPart root() {
		return ShyGuy;
	}
}