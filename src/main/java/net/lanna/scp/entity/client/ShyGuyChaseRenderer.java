package net.lanna.scp.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lanna.scp.SCP;
import net.lanna.scp.entity.custom.ShyGuyChaseEntity;
import net.lanna.scp.entity.custom.ShyGuyRageEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ShyGuyChaseRenderer extends MobRenderer<ShyGuyChaseEntity, ShyGuyChaseModel<ShyGuyChaseEntity>> {
    public ShyGuyChaseRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new ShyGuyChaseModel<>(pContext.bakeLayer(ModModelLayers.SHYGUYCHASE_LAYER)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(ShyGuyChaseEntity shyGuyChaseEntity) {
        return new ResourceLocation(SCP.MODID, "textures/entity/scp096chase.png");
    }

    @Override
    public void render(ShyGuyChaseEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
