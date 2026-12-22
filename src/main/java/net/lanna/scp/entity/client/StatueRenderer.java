package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lanna.scp.SCP;
import net.lanna.scp.entity.custom.StatueEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class StatueRenderer extends MobRenderer<StatueEntity, StatueModel<StatueEntity>> {
    public StatueRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new StatueModel<>(pContext.bakeLayer(ModModelLayers.STATUE_LAYER)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(StatueEntity statueEntity) {
        return new ResourceLocation(SCP.MODID, "textures/entity/scp173.png");
    }

    @Override
    public void render(StatueEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
