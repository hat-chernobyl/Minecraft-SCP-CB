package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lanna.scp.SCP;
import net.lanna.scp.entity.custom.GuardEntity;
import net.lanna.scp.entity.custom.ScientistEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ScientistRenderer extends MobRenderer<ScientistEntity, ScientistModel<ScientistEntity>> {
    public ScientistRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new ScientistModel<>(pContext.bakeLayer(ModModelLayers.SCIENTIST_LAYER)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(ScientistEntity scientistEntity) {
        return new ResourceLocation(SCP.MODID, "textures/entity/scientist.png");
    }

    @Override
    public void render(ScientistEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
