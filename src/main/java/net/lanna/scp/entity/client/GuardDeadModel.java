package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class GuardDeadModel<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart Gun;
    private final ModelPart Body;
    private final ModelPart Head;
    private final ModelPart Sleves;
    private final ModelPart Arms;
    private final ModelPart Legs;

    public GuardDeadModel(ModelPart root) {
        this.Gun = root.getChild("Gun");
        this.Body = root.getChild("Body");
        this.Head = root.getChild("Head");
        this.Sleves = root.getChild("Sleves");
        this.Arms = root.getChild("Arms");
        this.Legs = root.getChild("Legs");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Gun = partdefinition.addOrReplaceChild("Gun", CubeListBuilder.create(), PartPose.offsetAndRotation(13.0F, 27.0F, -20.5F, 0.2117F, -0.7614F, -0.348F));

        PartDefinition Thing_r1 = Gun.addOrReplaceChild("Thing_r1", CubeListBuilder.create().texOffs(56, 0).addBox(-5.9914F, -11.1305F, -4.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(28, 57).addBox(-6.9914F, -9.1305F, -4.0F, 8.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(48, 57).addBox(1.0086F, -9.1305F, -4.0F, 7.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0F, -4.0F, 0.0F, -1.5708F, 0.0F, -2.8798F));

        PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Body_r1 = Body.addOrReplaceChild("Body_r1", CubeListBuilder.create().texOffs(0, 26).addBox(-4.0F, -16.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(40, 39).addBox(4.0F, -16.0F, -3.0F, 0.0F, 12.0F, 6.0F, new CubeDeformation(0.001F))
                .texOffs(16, 43).addBox(-4.0F, -16.0F, -3.0F, 0.0F, 12.0F, 6.0F, new CubeDeformation(0.001F))
                .texOffs(44, 16).addBox(-4.0F, -16.0F, -3.0F, 8.0F, 12.0F, 0.0F, new CubeDeformation(0.002F))
                .texOffs(52, 45).addBox(-4.0F, -16.0F, 3.0F, 8.0F, 12.0F, 0.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.0F, 24.0F, -11.5F, -1.5708F, 0.0F, -3.1416F));

        PartDefinition Head = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, -2.5744F));

        PartDefinition Head_r1 = Head.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -25.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.002F))
                .texOffs(24, 0).addBox(-5.0F, -25.0F, -5.0F, 0.0F, 7.0F, 10.0F, new CubeDeformation(0.002F))
                .texOffs(24, 16).addBox(5.0F, -25.0F, -5.0F, 0.0F, 7.0F, 10.0F, new CubeDeformation(0.002F))
                .texOffs(56, 28).addBox(-5.0F, -25.0F, 5.0F, 10.0F, 7.0F, 0.0F, new CubeDeformation(0.002F))
                .texOffs(56, 35).addBox(-5.0F, -25.0F, -5.0F, 10.0F, 7.0F, 0.0F, new CubeDeformation(0.002F))
                .texOffs(0, 10).addBox(-4.0F, -24.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -11.5F, -1.5708F, 0.0F, -3.1416F));

        PartDefinition Sleves = partdefinition.addOrReplaceChild("Sleves", CubeListBuilder.create(), PartPose.offset(-5.0F, 2.0F, 0.0F));

        PartDefinition Left_r1 = Sleves.addOrReplaceChild("Left_r1", CubeListBuilder.create().texOffs(12, 36).addBox(9.0F, -17.0F, -3.0F, 0.0F, 4.0F, 6.0F, new CubeDeformation(0.002F))
                .texOffs(0, 4).addBox(4.0F, -17.0F, -3.0F, 5.0F, 4.0F, 0.0F, new CubeDeformation(0.002F))
                .texOffs(28, 49).addBox(4.0F, -17.0F, 3.0F, 5.0F, 4.0F, 0.0F, new CubeDeformation(0.002F))
                .texOffs(24, 0).addBox(4.0F, -17.0F, -3.0F, 5.0F, 0.0F, 6.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(5.0F, 22.0F, -11.5F, -1.5708F, 0.0F, -3.1416F));

        PartDefinition Right_r1 = Sleves.addOrReplaceChild("Right_r1", CubeListBuilder.create().texOffs(30, 0).addBox(-9.0F, -17.0F, -2.0F, 0.0F, 4.0F, 6.0F, new CubeDeformation(0.002F))
                .texOffs(0, 0).addBox(-9.0F, -17.0F, -2.0F, 5.0F, 4.0F, 0.0F, new CubeDeformation(0.002F))
                .texOffs(28, 53).addBox(-9.0F, -17.0F, 4.0F, 5.0F, 4.0F, 0.0F, new CubeDeformation(0.002F))
                .texOffs(26, 17).addBox(-9.0F, -17.0F, -2.0F, 5.0F, 0.0F, 6.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(5.0F, 22.0F, -11.5F, -1.5272F, 0.0F, -3.1416F));

        PartDefinition Arms = partdefinition.addOrReplaceChild("Arms", CubeListBuilder.create(), PartPose.offset(-5.0F, 2.0F, 0.0F));

        PartDefinition Left_r2 = Arms.addOrReplaceChild("Left_r2", CubeListBuilder.create().texOffs(44, 0).addBox(-13.0F, -11.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, 22.0F, -11.5F, -1.5708F, 0.3927F, 0.0F));

        PartDefinition Right_r2 = Arms.addOrReplaceChild("Right_r2", CubeListBuilder.create().texOffs(0, 42).addBox(8.0F, -14.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, 22.0F, -11.5F, -1.5708F, -0.3054F, 0.0F));

        PartDefinition Legs = partdefinition.addOrReplaceChild("Legs", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition Right_r3 = Legs.addOrReplaceChild("Right_r3", CubeListBuilder.create().texOffs(24, 33).addBox(-4.75F, -4.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -11.5F, -1.5708F, 0.2618F, -3.1416F));

        PartDefinition Left_r3 = Legs.addOrReplaceChild("Left_r3", CubeListBuilder.create().texOffs(40, 29).addBox(0.5F, -4.25F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -11.5F, -1.5708F, -0.1309F, -3.1416F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        Gun.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        Sleves.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        Arms.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        Legs.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public ModelPart root() {
        return null;
    }
}