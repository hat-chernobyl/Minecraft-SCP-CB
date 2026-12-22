package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lanna.scp.SCP;
import net.lanna.scp.entity.custom.DClassDeadEntity;
import net.lanna.scp.entity.custom.JanitorDeadEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class JanitorDeadRenderer extends MobRenderer<JanitorDeadEntity, JanitorDeadModel<JanitorDeadEntity>> {
    public JanitorDeadRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new JanitorDeadModel<>(pContext.bakeLayer(ModModelLayers.JANITORDEAD_LAYER)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(JanitorDeadEntity janitorDeadEntity) {
        return new ResourceLocation(SCP.MODID, "textures/entity/janitor.png");
    }

    @Override
    public void render(JanitorDeadEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
