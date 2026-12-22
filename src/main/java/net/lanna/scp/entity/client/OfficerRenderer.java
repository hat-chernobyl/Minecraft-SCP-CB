package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lanna.scp.SCP;
import net.lanna.scp.entity.custom.OfficerEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class OfficerRenderer extends MobRenderer<OfficerEntity, OfficerModel<OfficerEntity>> {
    public OfficerRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new OfficerModel<>(pContext.bakeLayer(ModModelLayers.OFFICER_LAYER)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(OfficerEntity officerEntity) {
        return new ResourceLocation(SCP.MODID, "textures/entity/officer.png");
    }

    @Override
    public void render(OfficerEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
