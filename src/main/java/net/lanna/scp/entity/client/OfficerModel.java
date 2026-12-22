package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.lanna.scp.entity.animations.ModAnimatonDefinitions;
import net.lanna.scp.entity.custom.DClassEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

	public class OfficerModel<T extends Entity> extends HierarchicalModel<T> {
		private final ModelPart Hat;
		private final ModelPart Body;
		private final ModelPart Head;
		private final ModelPart Arms;
		private final ModelPart Legs;

		public OfficerModel(ModelPart root) {
			this.Hat = root.getChild("Hat");
			this.Body = root.getChild("Body");
			this.Head = root.getChild("Head");
			this.Arms = root.getChild("Arms");
			this.Legs = root.getChild("Legs");
		}

		public static LayerDefinition createBodyLayer() {
			MeshDefinition meshdefinition = new MeshDefinition();
			PartDefinition partdefinition = meshdefinition.getRoot();

			PartDefinition Hat = partdefinition.addOrReplaceChild("Hat", CubeListBuilder.create().texOffs(0, 44).addBox(-5.0F, -8.0F, -5.5F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.001F))
					.texOffs(0, 16).addBox(-5.0F, -10.0F, -3.5F, 10.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

			PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

			PartDefinition Body_r1 = Body.addOrReplaceChild("Body_r1", CubeListBuilder.create().texOffs(0, 28).addBox(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));

			PartDefinition Head = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

			PartDefinition Head_r1 = Head.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -32.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));

			PartDefinition Arms = partdefinition.addOrReplaceChild("Arms", CubeListBuilder.create(), PartPose.offset(-5.0F, 2.0F, 0.0F));

			PartDefinition Left_r1 = Arms.addOrReplaceChild("Left_r1", CubeListBuilder.create().texOffs(24, 28).addBox(-8.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, 22.0F, 0.0F, 0.0F, 0.0F, 0.0F));

			PartDefinition Right_r1 = Arms.addOrReplaceChild("Right_r1", CubeListBuilder.create().texOffs(40, 32).addBox(4.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, 22.0F, 0.0F, 0.0F, 0.0F, 0.0F));

			PartDefinition Legs = partdefinition.addOrReplaceChild("Legs", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

			PartDefinition Right_r2 = Legs.addOrReplaceChild("Right_r2", CubeListBuilder.create().texOffs(40, 16).addBox(-4.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
					.texOffs(32, 0).addBox(0.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));

			return LayerDefinition.create(meshdefinition, 64, 64);
		}

		@Override
		public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

		}

		@Override
		public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
			Hat.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
			Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
			Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
			Arms.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
			Legs.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		}

		@Override
		public ModelPart root() {
			return null;
		}
	}