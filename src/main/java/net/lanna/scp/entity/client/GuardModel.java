package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.lanna.scp.entity.animations.ModAnimatonDefinitions;
import net.lanna.scp.entity.custom.GuardEntity;
import net.lanna.scp.entity.custom.OldManEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class GuardModel<T extends Entity> extends HierarchicalModel<T> {
	private final ModelPart Guard;
	private final ModelPart Head;

	public GuardModel(ModelPart root) {
		this.Guard = root.getChild("Guard");
		this.Head = Guard.getChild("Head");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Guard = partdefinition.addOrReplaceChild("Guard", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition Arms = Guard.addOrReplaceChild("Arms", CubeListBuilder.create(), PartPose.offset(-5.0F, -22.0F, 0.0F));

		PartDefinition Left_r1 = Arms.addOrReplaceChild("Left_r1", CubeListBuilder.create().texOffs(44, 0).addBox(-2.0F, -21.0F, 10.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, 22.0F, 0.0F, -2.618F, 0.0F, 2.8798F));

		PartDefinition Right_r1 = Arms.addOrReplaceChild("Right_r1", CubeListBuilder.create().texOffs(0, 42).addBox(-7.0F, -23.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, 22.0F, 0.0F, -2.8362F, 0.0F, -3.098F));

		PartDefinition RightLeg = Guard.addOrReplaceChild("RightLeg", CubeListBuilder.create(), PartPose.offset(0.0F, -12.0F, 0.0F));

		PartDefinition Right_r2 = RightLeg.addOrReplaceChild("Right_r2", CubeListBuilder.create().texOffs(40, 29).addBox(0.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, -3.1416F, 0.0F, 3.1416F));

		PartDefinition LeftLeg = Guard.addOrReplaceChild("LeftLeg", CubeListBuilder.create(), PartPose.offset(0.0F, -12.0F, 0.0F));

		PartDefinition Left_r2 = LeftLeg.addOrReplaceChild("Left_r2", CubeListBuilder.create().texOffs(24, 33).addBox(-4.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, -3.1416F, 0.0F, 3.1416F));

		PartDefinition Gun = Guard.addOrReplaceChild("Gun", CubeListBuilder.create(), PartPose.offsetAndRotation(3.0F, 2.0F, -4.0F, 0.0F, 0.0F, -0.1309F));

		PartDefinition Thing_r1 = Gun.addOrReplaceChild("Thing_r1", CubeListBuilder.create().texOffs(56, 0).addBox(-5.9914F, -19.1305F, 0.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(28, 57).addBox(-6.9914F, -17.1305F, 0.0F, 8.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(48, 57).addBox(1.0086F, -17.1305F, 0.0F, 7.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -2.0F, 0.0F, -3.1416F, 0.0F, -2.8798F));

		PartDefinition Body = Guard.addOrReplaceChild("Body", CubeListBuilder.create(), PartPose.offset(0.0F, -24.0F, 0.0F));

		PartDefinition Body_r1 = Body.addOrReplaceChild("Body_r1", CubeListBuilder.create().texOffs(0, 26).addBox(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(40, 39).addBox(4.0F, -24.0F, -3.0F, 0.0F, 12.0F, 6.0F, new CubeDeformation(0.001F))
				.texOffs(16, 43).addBox(-4.0F, -24.0F, -3.0F, 0.0F, 12.0F, 6.0F, new CubeDeformation(0.001F))
				.texOffs(44, 16).addBox(-4.0F, -24.0F, -3.0F, 8.0F, 12.0F, 0.0F, new CubeDeformation(0.002F))
				.texOffs(52, 45).addBox(-4.0F, -24.0F, 3.0F, 8.0F, 12.0F, 0.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, -3.1416F, 0.0F, 3.1416F));

		PartDefinition Head = Guard.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offset(0.0F, -24.0F, 0.0F));

		PartDefinition Head_r1 = Head.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -33.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.002F))
				.texOffs(24, 0).addBox(-5.0F, -33.0F, -5.0F, 0.0F, 7.0F, 10.0F, new CubeDeformation(0.002F))
				.texOffs(24, 16).addBox(5.0F, -33.0F, -5.0F, 0.0F, 7.0F, 10.0F, new CubeDeformation(0.002F))
				.texOffs(56, 28).addBox(-5.0F, -33.0F, 5.0F, 10.0F, 7.0F, 0.0F, new CubeDeformation(0.002F))
				.texOffs(56, 35).addBox(-5.0F, -33.0F, -5.0F, 10.0F, 7.0F, 0.0F, new CubeDeformation(0.002F))
				.texOffs(0, 10).addBox(-4.0F, -32.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, -3.1416F, 0.0F, 3.1416F));

		PartDefinition Sleves = Guard.addOrReplaceChild("Sleves", CubeListBuilder.create(), PartPose.offset(-5.0F, -22.0F, 0.0F));

		PartDefinition Left_r3 = Sleves.addOrReplaceChild("Left_r3", CubeListBuilder.create().texOffs(12, 36).addBox(9.0F, -25.0F, -3.0F, 0.0F, 4.0F, 6.0F, new CubeDeformation(0.002F))
				.texOffs(0, 4).addBox(4.0F, -25.0F, -3.0F, 5.0F, 4.0F, 0.0F, new CubeDeformation(0.002F))
				.texOffs(28, 49).addBox(4.0F, -25.0F, 3.0F, 5.0F, 4.0F, 0.0F, new CubeDeformation(0.002F))
				.texOffs(24, 0).addBox(4.0F, -25.0F, -3.0F, 5.0F, 0.0F, 6.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(5.0F, 22.0F, 0.0F, -3.1416F, 0.0F, 3.1416F));

		PartDefinition Right_r3 = Sleves.addOrReplaceChild("Right_r3", CubeListBuilder.create().texOffs(30, 0).addBox(-9.0F, -25.0F, -2.0F, 0.0F, 4.0F, 6.0F, new CubeDeformation(0.002F))
				.texOffs(0, 0).addBox(-9.0F, -25.0F, -2.0F, 5.0F, 4.0F, 0.0F, new CubeDeformation(0.002F))
				.texOffs(28, 53).addBox(-9.0F, -25.0F, 4.0F, 5.0F, 4.0F, 0.0F, new CubeDeformation(0.002F))
				.texOffs(26, 17).addBox(-9.0F, -25.0F, -2.0F, 5.0F, 0.0F, 6.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(5.0F, 22.0F, 0.0F, -3.098F, 0.0F, -3.1416F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		this.applyHeadRotation(netHeadYaw, headPitch, ageInTicks);

		this.animateWalk(ModAnimatonDefinitions.GUARD_WALK, limbSwing, limbSwingAmount, 2f, 2.5f);
		this.animate(((GuardEntity) entity).idleAnimationState, ModAnimatonDefinitions.GUARD_IDLE, ageInTicks, 1f);
	}

	private void applyHeadRotation(float pNetHeadYaw, float pHeadPitch, float pAgeInTicks) {
		pNetHeadYaw = Mth.clamp(pNetHeadYaw, -30.0F, 30.0F);
		pHeadPitch = Mth.clamp(pHeadPitch, -25.0F, 45.0F);

		this.Head.yRot = pNetHeadYaw * ((float)Math.PI / 180F);
		this.Head.xRot = pHeadPitch * ((float)Math.PI / 180F);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Guard.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart root() {
		return Guard;
	}
}