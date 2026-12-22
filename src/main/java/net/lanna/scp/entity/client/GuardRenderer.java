package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lanna.scp.SCP;
import net.lanna.scp.entity.custom.GuardEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class GuardRenderer extends MobRenderer<GuardEntity, GuardModel<GuardEntity>> {
    public GuardRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new GuardModel<>(pContext.bakeLayer(ModModelLayers.GUARD_LAYER)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(GuardEntity guardEntity) {
        return new ResourceLocation(SCP.MODID, "textures/entity/guard.png");
    }

    @Override
    public void render(GuardEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
