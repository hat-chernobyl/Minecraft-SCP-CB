package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lanna.scp.SCP;
import net.lanna.scp.entity.custom.JanitorDeadEntity;
import net.lanna.scp.entity.custom.ScientistDeadEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ScientistDeadRenderer extends MobRenderer<ScientistDeadEntity, ScientistDeadModel<ScientistDeadEntity>> {
    public ScientistDeadRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new ScientistDeadModel<>(pContext.bakeLayer(ModModelLayers.SCIENTISTDEAD_LAYER)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(ScientistDeadEntity scientistDeadEntity) {
        return new ResourceLocation(SCP.MODID, "textures/entity/scientist.png");
    }

    @Override
    public void render(ScientistDeadEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
