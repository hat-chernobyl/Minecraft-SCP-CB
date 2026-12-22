package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lanna.scp.SCP;
import net.lanna.scp.entity.custom.DClassDeadEntity;
import net.lanna.scp.entity.custom.DClassEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class DClassDeadRenderer extends MobRenderer<DClassDeadEntity, DClassDeadModel<DClassDeadEntity>> {
    public DClassDeadRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new DClassDeadModel<>(pContext.bakeLayer(ModModelLayers.DCLASSDEAD_LAYER)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(DClassDeadEntity dcLassDeadEntity) {
        return new ResourceLocation(SCP.MODID, "textures/entity/dclass.png");
    }

    @Override
    public void render(DClassDeadEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
