package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lanna.scp.SCP;
import net.lanna.scp.entity.custom.GuardDeadEntity;
import net.lanna.scp.entity.custom.GuardEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class GuardDeadRenderer extends MobRenderer<GuardDeadEntity, GuardDeadModel<GuardDeadEntity>> {
    public GuardDeadRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new GuardDeadModel<>(pContext.bakeLayer(ModModelLayers.GUARDDEAD_LAYER)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(GuardDeadEntity guardDeadEntity) {
        return new ResourceLocation(SCP.MODID, "textures/entity/guard.png");
    }

    @Override
    public void render(GuardDeadEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
