package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lanna.scp.SCP;
import net.lanna.scp.entity.custom.ShyGuyEntity;
import net.lanna.scp.entity.custom.ShyGuyRageEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ShyGuyRageRenderer extends MobRenderer<ShyGuyRageEntity, ShyGuyRageModel<ShyGuyRageEntity>> {
    public ShyGuyRageRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new ShyGuyRageModel<>(pContext.bakeLayer(ModModelLayers.SHYGUYRAGE_LAYER)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(ShyGuyRageEntity shyGuyRageEntity) {
        return new ResourceLocation(SCP.MODID, "textures/entity/scp096rage.png");
    }

    @Override
    public void render(ShyGuyRageEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
