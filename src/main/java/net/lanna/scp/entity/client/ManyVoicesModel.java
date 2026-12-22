package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class ManyVoicesModel<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart ManyVoices;

    public ManyVoicesModel(ModelPart root) {
        this.ManyVoices = root.getChild("ManyVoices");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition ManyVoices = partdefinition.addOrReplaceChild("ManyVoices", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition Head = ManyVoices.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offset(6.0F, 1.0F, -32.7468F));

        PartDefinition MouthT = Head.addOrReplaceChild("MouthT", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition MouthT_r1 = MouthT.addOrReplaceChild("MouthT_r1", CubeListBuilder.create().texOffs(60, 64).addBox(-14.0F, -20.0F, -10.0F, 16.0F, 6.0F, 28.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1309F, 0.0F, 0.0F));

        PartDefinition MouthB = Head.addOrReplaceChild("MouthB", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition MouthB_r1 = MouthB.addOrReplaceChild("MouthB_r1", CubeListBuilder.create().texOffs(0, 58).addBox(-14.0F, -12.0F, -8.0F, 16.0F, 6.0F, 28.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2618F, 0.0F, 0.0F));

        PartDefinition Body = ManyVoices.addOrReplaceChild("Body", CubeListBuilder.create(), PartPose.offset(0.0F, 2.0F, 0.0F));

        PartDefinition Body_r1 = Body.addOrReplaceChild("Body_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-9.0F, -20.0F, -20.0F, 18.0F, 12.0F, 46.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1745F, 0.0F, 0.0F));

        PartDefinition LeftArm = ManyVoices.addOrReplaceChild("LeftArm", CubeListBuilder.create(), PartPose.offset(0.0F, 2.0F, 0.0F));

        PartDefinition Arm1L = LeftArm.addOrReplaceChild("Arm1L", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Arm1_r1 = Arm1L.addOrReplaceChild("Arm1_r1", CubeListBuilder.create().texOffs(120, 66).addBox(-4.0F, -20.0F, -2.0F, 24.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2945F, 0.5542F, 0.4738F));

        PartDefinition Arm2L = LeftArm.addOrReplaceChild("Arm2L", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Arm2_r1 = Arm2L.addOrReplaceChild("Arm2_r1", CubeListBuilder.create().texOffs(120, 50).addBox(10.499F, -18.001F, 10.999F, 24.002F, 8.002F, 8.002F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.6493F, 1.3963F, 0.9215F));

        PartDefinition RightArm = ManyVoices.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offset(0.0F, 2.0F, 0.0F));

        PartDefinition Arm1R = RightArm.addOrReplaceChild("Arm1R", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Arm1_r2 = Arm1R.addOrReplaceChild("Arm1_r2", CubeListBuilder.create().texOffs(64, 116).addBox(-20.0F, -20.0F, -2.0F, 24.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2945F, -0.5542F, -0.4738F));

        PartDefinition Arm2R = RightArm.addOrReplaceChild("Arm2R", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Arm2_r2 = Arm2R.addOrReplaceChild("Arm2_r2", CubeListBuilder.create().texOffs(0, 110).addBox(-35.001F, -18.501F, 10.999F, 24.002F, 8.002F, 8.002F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.6493F, -1.3963F, -0.9215F));

        PartDefinition LeftLeg = ManyVoices.addOrReplaceChild("LeftLeg", CubeListBuilder.create(), PartPose.offset(0.0F, 6.0F, 0.0F));

        PartDefinition Leg1L = LeftLeg.addOrReplaceChild("Leg1L", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Leg1_r1 = Leg1L.addOrReplaceChild("Leg1_r1", CubeListBuilder.create().texOffs(68, 98).addBox(-19.0F, -20.0F, 9.0F, 24.0F, 8.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.6447F, 1.097F, -0.486F));

        PartDefinition Leg2L = LeftLeg.addOrReplaceChild("Leg2L", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Leg2_r1 = Leg2L.addOrReplaceChild("Leg2_r1", CubeListBuilder.create().texOffs(0, 92).addBox(-36.501F, -20.001F, 3.499F, 24.002F, 8.002F, 10.002F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.6704F, 0.8727F, -2.618F));

        PartDefinition RightLeg = ManyVoices.addOrReplaceChild("RightLeg", CubeListBuilder.create(), PartPose.offset(0.0F, 6.0F, 0.0F));

        PartDefinition Leg1R = RightLeg.addOrReplaceChild("Leg1R", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Leg1_r2 = Leg1R.addOrReplaceChild("Leg1_r2", CubeListBuilder.create().texOffs(82, 18).addBox(-5.0F, -20.0F, 9.0F, 24.0F, 8.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.6447F, -1.097F, 0.486F));

        PartDefinition Leg2R = RightLeg.addOrReplaceChild("Leg2R", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Leg2_r2 = Leg2R.addOrReplaceChild("Leg2_r2", CubeListBuilder.create().texOffs(82, 0).addBox(12.999F, -20.001F, 2.999F, 24.002F, 8.002F, 10.002F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.6824F, -0.9038F, 2.6674F));

        PartDefinition Spikes = ManyVoices.addOrReplaceChild("Spikes", CubeListBuilder.create(), PartPose.offset(0.0F, 2.0F, 0.0F));

        PartDefinition Five_r1 = Spikes.addOrReplaceChild("Five_r1", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, -27.0F, 10.0F, 0.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

        PartDefinition Four_r1 = Spikes.addOrReplaceChild("Four_r1", CubeListBuilder.create().texOffs(4, 0).addBox(0.0F, -28.0F, 4.0F, 0.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3054F, 0.0F, 0.0F));

        PartDefinition Three_r1 = Spikes.addOrReplaceChild("Three_r1", CubeListBuilder.create().texOffs(8, 0).addBox(0.0F, -30.0F, 0.0F, 0.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1309F, 0.0F, 0.0F));

        PartDefinition Two_r1 = Spikes.addOrReplaceChild("Two_r1", CubeListBuilder.create().texOffs(0, 10).addBox(0.0F, -30.0F, -6.0F, 0.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0436F, 0.0F, 0.0F));

        PartDefinition One_r1 = Spikes.addOrReplaceChild("One_r1", CubeListBuilder.create().texOffs(4, 10).addBox(0.0F, -30.0F, -10.0F, 0.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0873F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 256, 256);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        ManyVoices.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public ModelPart root() {
        return ManyVoices;
    }
}