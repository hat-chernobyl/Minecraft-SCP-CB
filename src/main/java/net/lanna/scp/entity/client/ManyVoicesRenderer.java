package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lanna.scp.SCP;
import net.lanna.scp.entity.custom.ManyVoicesEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ManyVoicesRenderer extends MobRenderer<ManyVoicesEntity, ManyVoicesModel<ManyVoicesEntity>> {
    public ManyVoicesRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new ManyVoicesModel<>(pContext.bakeLayer(ModModelLayers.MANYVOICES_LAYER)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(ManyVoicesEntity manyVoicesEntity) {
        return new ResourceLocation(SCP.MODID, "textures/entity/scp939.png");
    }

    @Override
    public void render(ManyVoicesEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
