package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lanna.scp.SCP;
import net.lanna.scp.entity.custom.DClassEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class DClassRenderer extends MobRenderer<DClassEntity, DClassModel<DClassEntity>> {
    public DClassRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new DClassModel<>(pContext.bakeLayer(ModModelLayers.DCLASS_LAYER)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(DClassEntity dcLassEntity) {
        return new ResourceLocation(SCP.MODID, "textures/entity/dclass.png");
    }

    @Override
    public void render(DClassEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
