package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lanna.scp.SCP;
import net.lanna.scp.entity.custom.ShyGuyEntity;
import net.lanna.scp.entity.custom.StatueEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ShyGuyRenderer extends MobRenderer<ShyGuyEntity, ShyGuyModel<ShyGuyEntity>> {
    public ShyGuyRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new ShyGuyModel<>(pContext.bakeLayer(ModModelLayers.SHYGUY_LAYER)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(ShyGuyEntity shyGuyEntity) {
        return new ResourceLocation(SCP.MODID, "textures/entity/scp096.png");
    }

    @Override
    public void render(ShyGuyEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
