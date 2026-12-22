package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lanna.scp.SCP;
import net.lanna.scp.entity.custom.OldManEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class OldManRenderer extends MobRenderer<OldManEntity, OldManModel<OldManEntity>> {
    public OldManRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new OldManModel<>(pContext.bakeLayer(ModModelLayers.OLDMAN_LAYER)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(OldManEntity OldManEntity) {
        return new ResourceLocation(SCP.MODID, "textures/entity/scp106.png");
    }

    @Override
    public void render(OldManEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
