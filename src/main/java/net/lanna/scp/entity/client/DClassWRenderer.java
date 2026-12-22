package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lanna.scp.SCP;
import net.lanna.scp.entity.custom.DClassWEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class DClassWRenderer extends MobRenderer<DClassWEntity, DClassWModel<DClassWEntity>> {
    public DClassWRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new DClassWModel<>(pContext.bakeLayer(ModModelLayers.DCLASSW_LAYER)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(DClassWEntity dcLassWEntity) {
        return new ResourceLocation(SCP.MODID, "textures/entity/dclassw.png");
    }

    @Override
    public void render(DClassWEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
