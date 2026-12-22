package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lanna.scp.SCP;
import net.lanna.scp.entity.custom.DClassEntity;
import net.lanna.scp.entity.custom.JanitorEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class JanitorRenderer extends MobRenderer<JanitorEntity, JanitorModel<JanitorEntity>> {
    public JanitorRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new JanitorModel<>(pContext.bakeLayer(ModModelLayers.JANITOR_LAYER)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(JanitorEntity janitorEntity) {
        return new ResourceLocation(SCP.MODID, "textures/entity/janitor.png");
    }

    @Override
    public void render(JanitorEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
