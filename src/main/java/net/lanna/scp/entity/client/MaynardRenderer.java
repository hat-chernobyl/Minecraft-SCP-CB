package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lanna.scp.SCP;
import net.lanna.scp.entity.custom.MaynardEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class MaynardRenderer extends MobRenderer<MaynardEntity, MaynardModel<MaynardEntity>> {
    public MaynardRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new MaynardModel<>(pContext.bakeLayer(ModModelLayers.MAYNARD_LAYER)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(MaynardEntity MaynardEntity) {
        return new ResourceLocation(SCP.MODID, "textures/entity/maynard.png");
    }

    @Override
    public void render(MaynardEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
