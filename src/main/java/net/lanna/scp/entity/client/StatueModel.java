package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class StatueModel<T extends Entity> extends HierarchicalModel<T> {
	private final ModelPart Arms;
	private final ModelPart Body;
	private final ModelPart Legs;
	private final ModelPart Head;

	public StatueModel(ModelPart root) {
		this.Arms = root.getChild("Arms");
		this.Body = root.getChild("Body");
		this.Legs = root.getChild("Legs");
		this.Head = root.getChild("Head");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Arms = partdefinition.addOrReplaceChild("Arms", CubeListBuilder.create(), PartPose.offset(5.0F, 18.0F, -1.0F));

		PartDefinition Arms_r1 = Arms.addOrReplaceChild("Arms_r1", CubeListBuilder.create().texOffs(0, 42).addBox(-4.5F, -2.0F, 0.25F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -12.35F, -7.0F, -0.2616F, -0.0113F, -0.0421F));

		PartDefinition Arms_r2 = Arms.addOrReplaceChild("Arms_r2", CubeListBuilder.create().texOffs(12, 43).addBox(-4.5F, -1.75F, 0.25F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -12.35F, -7.0F, -0.2616F, 0.0113F, 0.0421F));

		PartDefinition Arms_r3 = Arms.addOrReplaceChild("Arms_r3", CubeListBuilder.create().texOffs(28, 32).addBox(-4.5F, -2.0F, 0.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(38, 38).addBox(4.5F, -2.0F, 0.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -11.1F, -3.0F, 0.3054F, 0.0F, 0.0F));

		PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 16).addBox(-8.5F, -16.31F, -2.5F, 7.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, 18.0F, -1.0F));

		PartDefinition Body_r1 = Body.addOrReplaceChild("Body_r1", CubeListBuilder.create().texOffs(24, 10).addBox(-6.5F, -6.0F, -0.7F, 7.0F, 6.0F, 6.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(-2.0F, -3.0F, -1.0F, 0.1309F, 0.0F, 0.0F));

		PartDefinition Legs = partdefinition.addOrReplaceChild("Legs", CubeListBuilder.create().texOffs(24, 40).addBox(-3.5F, -9.91F, -1.75F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(39, 28).addBox(0.5F, -9.82F, -1.75F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition Legs_r1 = Legs.addOrReplaceChild("Legs_r1", CubeListBuilder.create().texOffs(0, 31).addBox(-4.5F, -6.0F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.01F))
		.texOffs(14, 32).addBox(-8.5F, -6.0F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(5.0F, 0.65F, 0.75F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Head = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(21, 26).addBox(-3.0F, -25.9F, -3.0F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(38, 22).addBox(-2.5F, -26.9F, -2.5F, 5.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 26.75F, 0.0F));

		PartDefinition Head_r1 = Head.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(0, 0).addBox(1.0F, -1.5F, 1.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 3).addBox(5.0F, -1.5F, 1.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -29.0F, -6.0F, -0.0436F, 0.0F, 0.0F));

		PartDefinition Head_r2 = Head.addOrReplaceChild("Head_r2", CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, -2.0F, 1.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 19).addBox(-6.0F, -2.0F, 1.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -32.0F, -6.0F, -0.0436F, 0.0F, 0.0F));

		PartDefinition Head_r3 = Head.addOrReplaceChild("Head_r3", CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F, -8.9F, 0.0F, 8.0F, 9.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -27.0F, -4.0F, -0.0436F, 0.0F, 0.0F));

		PartDefinition Head_r4 = Head.addOrReplaceChild("Head_r4", CubeListBuilder.create().texOffs(23, 0).addBox(-7.5F, -0.9F, 0.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -36.0F, -3.0F, -0.0436F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Arms.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		Legs.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart root() {
		return null;
	}
}