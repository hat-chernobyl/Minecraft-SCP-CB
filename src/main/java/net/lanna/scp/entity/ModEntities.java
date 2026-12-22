package net.lanna.scp.entity;

import net.lanna.scp.SCP;
import net.lanna.scp.entity.custom.*;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, SCP.MODID);

    public static final RegistryObject<EntityType<ManyVoicesEntity>> MANYVOICES =
            ENTITY_TYPES.register("manyvoices", () -> EntityType.Builder.of(ManyVoicesEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F).build("manyvoices"));

    public static final RegistryObject<EntityType<ShyGuyEntity>> SHYGUY =
            ENTITY_TYPES.register("shyguy", () -> EntityType.Builder.of(ShyGuyEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F).build("shyguy"));

    public static final RegistryObject<EntityType<ShyGuyRageEntity>> SHYGUYRAGE =
            ENTITY_TYPES.register("shyguyrage", () -> EntityType.Builder.of(ShyGuyRageEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F).build("shyguyrage"));

    public static final RegistryObject<EntityType<ShyGuyChaseEntity>> SHYGUYCHASE =
            ENTITY_TYPES.register("shyguychase", () -> EntityType.Builder.of(ShyGuyChaseEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F).build("shyguychase"));

    public static final RegistryObject<EntityType<StatueEntity>> STATUE =
            ENTITY_TYPES.register("statue", () -> EntityType.Builder.of(StatueEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F).build("statue"));

    public static final RegistryObject<EntityType<PlagueEntity>> PLAGUE =
            ENTITY_TYPES.register("plague", () -> EntityType.Builder.of(PlagueEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F).build("plague"));

    public static final RegistryObject<EntityType<OldManEntity>> OLDMAN =
            ENTITY_TYPES.register("oldman", () -> EntityType.Builder.of(OldManEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F).build("oldman"));

    public static final RegistryObject<EntityType<MaynardEntity>> MAYNARD =
            ENTITY_TYPES.register("maynard", () -> EntityType.Builder.of(MaynardEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.95F).build("maynard"));
    public static final RegistryObject<EntityType<ScientistEntity>> SCIENTIST =
            ENTITY_TYPES.register("scientist", () -> EntityType.Builder.of(ScientistEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.95F).build("scientist"));
    public static final RegistryObject<EntityType<ScientistDeadEntity>> SCIENTISTDEAD =
            ENTITY_TYPES.register("scientistdead", () -> EntityType.Builder.of(ScientistDeadEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.95F).build("scientistdead"));
    public static final RegistryObject<EntityType<JanitorEntity>> JANITOR =
            ENTITY_TYPES.register("janitor", () -> EntityType.Builder.of(JanitorEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.95F).build("janitor"));
    public static final RegistryObject<EntityType<JanitorDeadEntity>> JANITORDEAD =
            ENTITY_TYPES.register("janitordead", () -> EntityType.Builder.of(JanitorDeadEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.95F).build("janitordead"));
    public static final RegistryObject<EntityType<GuardEntity>> GUARD =
            ENTITY_TYPES.register("guard", () -> EntityType.Builder.of(GuardEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.95F).build("guard"));
    public static final RegistryObject<EntityType<OfficerEntity>> OFFICER =
            ENTITY_TYPES.register("officer", () -> EntityType.Builder.of(OfficerEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.95F).build("officer"));
    public static final RegistryObject<EntityType<GuardDeadEntity>> GUARDDEAD =
            ENTITY_TYPES.register("guarddead", () -> EntityType.Builder.of(GuardDeadEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.95F).build("guarddead"));

    public static final RegistryObject<EntityType<DClassEntity>> DCLASS =
            ENTITY_TYPES.register("dclass", () -> EntityType.Builder.of(DClassEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.95F).build("dclass"));
    public static final RegistryObject<EntityType<DClassDeadEntity>> DCLASSDEAD =
            ENTITY_TYPES.register("dclassdead", () -> EntityType.Builder.of(DClassDeadEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.95F).build("dclassdead"));
    public static final RegistryObject<EntityType<DClassWEntity>> DCLASSW =
            ENTITY_TYPES.register("dclassw", () -> EntityType.Builder.of(DClassWEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.95F).build("dclassw"));
    public static final RegistryObject<EntityType<DClassWDeadEntity>> DCLASSWDEAD =
            ENTITY_TYPES.register("dclasswdead", () -> EntityType.Builder.of(DClassWDeadEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.95F).build("dclasswdead"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
