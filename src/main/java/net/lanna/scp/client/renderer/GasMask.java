package net.lanna.scp.client.renderer;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE)
public class GasMask {

    private static final ResourceLocation GASMASK_OVERLAY = new ResourceLocation("scp", "textures/misc/gasmask.png");

    @SubscribeEvent
    public static void onRenderOverlay(RenderGuiOverlayEvent.Pre event) {
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;

        if (player != null && player.getItemBySlot(EquipmentSlot.HEAD).getItem().toString().contains("gasmask")) {
            renderOverlay(event.getGuiGraphics());
        }
    }

    private static void renderOverlay(GuiGraphics guiGraphics) {
        Minecraft minecraft = Minecraft.getInstance();
        int screenWidth = minecraft.getWindow().getGuiScaledWidth();
        int screenHeight = minecraft.getWindow().getGuiScaledHeight();

        RenderSystem.enableBlend();

        RenderSystem.setShaderTexture(0, GASMASK_OVERLAY);
        RenderSystem.blendFunc(770, 771);

        guiGraphics.blit(GASMASK_OVERLAY, 0, 0, screenWidth, screenHeight, 0, 0, 256, 256, 256, 256);

        RenderSystem.disableBlend();
    }
}