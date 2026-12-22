package net.lanna.scp.event;

import net.lanna.scp.SCP;
import net.lanna.scp.entity.client.*;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SCP.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value =Dist.CLIENT)
public class ModEventBusClientEvents {
    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModModelLayers.MANYVOICES_LAYER, ManyVoicesModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.PLAGUE_LAYER, PlagueModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.SHYGUY_LAYER, ShyGuyModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.SHYGUYRAGE_LAYER, ShyGuyRageModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.SHYGUYCHASE_LAYER, ShyGuyChaseModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.STATUE_LAYER, StatueModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.OLDMAN_LAYER, OldManModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.MAYNARD_LAYER, MaynardModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.SCIENTIST_LAYER, ScientistModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.SCIENTISTDEAD_LAYER, ScientistDeadModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.JANITOR_LAYER, JanitorModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.JANITORDEAD_LAYER, JanitorDeadModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.OFFICER_LAYER, OfficerModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.GUARD_LAYER, GuardModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.GUARDDEAD_LAYER, GuardDeadModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.DCLASS_LAYER, DClassModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.DCLASSDEAD_LAYER, DClassDeadModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.DCLASSW_LAYER, DClassWModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.DCLASSWDEAD_LAYER, DClassWDeadModel::createBodyLayer);
    }

}
