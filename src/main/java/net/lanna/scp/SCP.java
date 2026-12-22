package net.lanna.scp;

import com.mojang.logging.LogUtils;
import net.lanna.scp.block.ModBlocks;
import net.lanna.scp.entity.ModEntities;
import net.lanna.scp.entity.client.*;
import net.lanna.scp.item.ModCreativeModTabs;
import net.lanna.scp.item.ModItems;
import net.lanna.scp.sound.ModSounds;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.ForgeRegistries;
import org.slf4j.Logger;

@Mod(SCP.MODID)
public class SCP
{
    public static final String MODID = "scp";
    private static final Logger LOGGER = LogUtils.getLogger();

    public SCP() {

        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModCreativeModTabs.register(modEventBus);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModSounds.register(modEventBus);
        ModEntities.register(modEventBus);

        modEventBus.addListener(this::commonSetup);

        MinecraftForge.EVENT_BUS.register(this);

        modEventBus.addListener(this::addCreative);

    }

    private void commonSetup(final FMLCommonSetupEvent event) {

        LOGGER.info("HELLO FROM COMMON SETUP");
        LOGGER.info("DIRT BLOCK >> {}", ForgeRegistries.BLOCKS.getKey(Blocks.DIRT));}

    private void addCreative(BuildCreativeModeTabContentsEvent event) {

    }
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }


    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            EntityRenderers.register(ModEntities.MANYVOICES.get(), ManyVoicesRenderer::new);
            EntityRenderers.register(ModEntities.SHYGUY.get(), ShyGuyRenderer::new);
            EntityRenderers.register(ModEntities.SHYGUYRAGE.get(), ShyGuyRageRenderer::new);
            EntityRenderers.register(ModEntities.SHYGUYCHASE.get(), ShyGuyChaseRenderer::new);
            EntityRenderers.register(ModEntities.PLAGUE.get(), PlagueRenderer::new);
            EntityRenderers.register(ModEntities.STATUE.get(), StatueRenderer::new);
            EntityRenderers.register(ModEntities.OLDMAN.get(), OldManRenderer::new);
            EntityRenderers.register(ModEntities.MAYNARD.get(), MaynardRenderer::new);
            EntityRenderers.register(ModEntities.SCIENTIST.get(), ScientistRenderer::new);
            EntityRenderers.register(ModEntities.SCIENTISTDEAD.get(), ScientistDeadRenderer::new);
            EntityRenderers.register(ModEntities.JANITOR.get(), JanitorRenderer::new);
            EntityRenderers.register(ModEntities.JANITORDEAD.get(), JanitorDeadRenderer::new);
            EntityRenderers.register(ModEntities.GUARD.get(), GuardRenderer::new);
            EntityRenderers.register(ModEntities.OFFICER.get(), OfficerRenderer::new);
            EntityRenderers.register(ModEntities.GUARDDEAD.get(), GuardDeadRenderer::new);
            EntityRenderers.register(ModEntities.DCLASS.get(), DClassRenderer::new);
            EntityRenderers.register(ModEntities.DCLASSDEAD.get(), DClassDeadRenderer::new);
            EntityRenderers.register(ModEntities.DCLASSW.get(), DClassWRenderer::new);
            EntityRenderers.register(ModEntities.DCLASSWDEAD.get(), DClassWDeadRenderer::new);
        }
    }
}
