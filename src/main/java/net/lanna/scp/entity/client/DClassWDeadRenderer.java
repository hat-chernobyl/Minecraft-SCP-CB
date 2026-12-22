package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lanna.scp.SCP;
import net.lanna.scp.entity.custom.DClassWDeadEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class DClassWDeadRenderer extends MobRenderer<DClassWDeadEntity, DClassWDeadModel<DClassWDeadEntity>> {
    public DClassWDeadRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new DClassWDeadModel<>(pContext.bakeLayer(ModModelLayers.DCLASSWDEAD_LAYER)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(DClassWDeadEntity dcLassWDeadEntity) {
        return new ResourceLocation(SCP.MODID, "textures/entity/dclassw.png");
    }

    @Override
    public void render(DClassWDeadEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
