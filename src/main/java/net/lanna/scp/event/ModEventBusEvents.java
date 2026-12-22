package net.lanna.scp.event;

import net.lanna.scp.SCP;
import net.lanna.scp.entity.ModEntities;
import net.lanna.scp.entity.custom.*;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SCP.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEventBusEvents {
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.MANYVOICES.get(), ManyVoicesEntity.createAttributes().build());
        event.put(ModEntities.PLAGUE.get(), PlagueEntity.createAttributes().build());
        event.put(ModEntities.SHYGUY.get(), ShyGuyEntity.createAttributes().build());
        event.put(ModEntities.SHYGUYRAGE.get(), ShyGuyRageEntity.createAttributes().build());
        event.put(ModEntities.SHYGUYCHASE.get(), ShyGuyChaseEntity.createAttributes().build());
        event.put(ModEntities.STATUE.get(), StatueEntity.createAttributes().build());
        event.put(ModEntities.OLDMAN.get(), OldManEntity.createAttributes().build());
        event.put(ModEntities.MAYNARD.get(), MaynardEntity.createAttributes().build());
        event.put(ModEntities.SCIENTIST.get(), ScientistEntity.createAttributes().build());
        event.put(ModEntities.SCIENTISTDEAD.get(), ScientistDeadEntity.createAttributes().build());
        event.put(ModEntities.JANITOR.get(), JanitorEntity.createAttributes().build());
        event.put(ModEntities.JANITORDEAD.get(), JanitorDeadEntity.createAttributes().build());
        event.put(ModEntities.OFFICER.get(), OfficerEntity.createAttributes().build());
        event.put(ModEntities.GUARD.get(), GuardEntity.createAttributes().build());
        event.put(ModEntities.GUARDDEAD.get(), GuardDeadEntity.createAttributes().build());
        event.put(ModEntities.DCLASS.get(), DClassEntity.createAttributes().build());
        event.put(ModEntities.DCLASSDEAD.get(), DClassDeadEntity.createAttributes().build());
        event.put(ModEntities.DCLASSW.get(), DClassWEntity.createAttributes().build());
        event.put(ModEntities.DCLASSWDEAD.get(), DClassWDeadEntity.createAttributes().build());
    }
}
