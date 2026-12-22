package net.lanna.scp.sound;

import net.lanna.scp.SCP;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.common.util.ForgeSoundType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, SCP.MODID);

    //special lil thing for doors uwu

    public static final RegistryObject<SoundEvent> DOOR_BLOCK_BREAK = registerSoundEvents("door_block_break");
    public static final RegistryObject<SoundEvent> DOOR_BLOCK_STEP = registerSoundEvents("door_block_step");
    public static final RegistryObject<SoundEvent> DOOR_BLOCK_FALL = registerSoundEvents("door_block_fall");
    public static final RegistryObject<SoundEvent> DOOR_BLOCK_PLACE = registerSoundEvents("door_block_place");
    public static final RegistryObject<SoundEvent> DOOR_BLOCK_HIT = registerSoundEvents("door_block_hit");

    public static final ForgeSoundType DOOR_BLOCK_SOUNDS = new ForgeSoundType(1f,1f,
            ModSounds.DOOR_BLOCK_BREAK, ModSounds.DOOR_BLOCK_STEP, ModSounds.DOOR_BLOCK_FALL, ModSounds.DOOR_BLOCK_PLACE, ModSounds.DOOR_BLOCK_HIT);

    //general blocks like floors and concrete

    public static final RegistryObject<SoundEvent> GENERAL_BLOCK_BREAK = registerSoundEvents("general_block_break");
    public static final RegistryObject<SoundEvent> GENERAL_BLOCK_STEP = registerSoundEvents("general_block_step");
    public static final RegistryObject<SoundEvent> GENERAL_BLOCK_FALL = registerSoundEvents("general_block_fall");
    public static final RegistryObject<SoundEvent> GENERAL_BLOCK_PLACE = registerSoundEvents("general_block_place");
    public static final RegistryObject<SoundEvent> GENERAL_BLOCK_HIT = registerSoundEvents("general_block_hit");

    public static final ForgeSoundType GENERAL_BLOCK_SOUNDS = new ForgeSoundType(1f,1f,
            ModSounds.GENERAL_BLOCK_BREAK, ModSounds.GENERAL_BLOCK_STEP, ModSounds.GENERAL_BLOCK_FALL, ModSounds.GENERAL_BLOCK_PLACE, ModSounds.GENERAL_BLOCK_HIT);

    //metal blocks

    public static final RegistryObject<SoundEvent> METAL_BLOCK_BREAK = registerSoundEvents("metal_block_break");
    public static final RegistryObject<SoundEvent> METAL_BLOCK_STEP = registerSoundEvents("metal_block_step");
    public static final RegistryObject<SoundEvent> METAL_BLOCK_FALL = registerSoundEvents("metal_block_fall");
    public static final RegistryObject<SoundEvent> METAL_BLOCK_PLACE = registerSoundEvents("metal_block_place");
    public static final RegistryObject<SoundEvent> METAL_BLOCK_HIT = registerSoundEvents("metal_block_hit");

    public static final ForgeSoundType METAL_BLOCK_SOUNDS = new ForgeSoundType(1f,1f,
            ModSounds.METAL_BLOCK_BREAK, ModSounds.METAL_BLOCK_STEP, ModSounds.METAL_BLOCK_FALL, ModSounds.METAL_BLOCK_PLACE, ModSounds.METAL_BLOCK_HIT);

    //pd blocks

    public static final RegistryObject<SoundEvent> PD_BLOCK_BREAK = registerSoundEvents("pd_block_break");
    public static final RegistryObject<SoundEvent> PD_BLOCK_STEP = registerSoundEvents("pd_block_step");
    public static final RegistryObject<SoundEvent> PD_BLOCK_FALL = registerSoundEvents("pd_block_fall");
    public static final RegistryObject<SoundEvent> PD_BLOCK_PLACE = registerSoundEvents("pd_block_place");
    public static final RegistryObject<SoundEvent> PD_BLOCK_HIT = registerSoundEvents("pd_block_hit");

    public static final ForgeSoundType PD_BLOCK_SOUNDS = new ForgeSoundType(1f,1f,
            ModSounds.PD_BLOCK_BREAK, ModSounds.PD_BLOCK_STEP, ModSounds.PD_BLOCK_FALL, ModSounds.PD_BLOCK_PLACE, ModSounds.PD_BLOCK_HIT);

    //forest blocks

    public static final RegistryObject<SoundEvent> FOREST_BLOCK_BREAK = registerSoundEvents("forest_block_break");
    public static final RegistryObject<SoundEvent> FOREST_BLOCK_STEP = registerSoundEvents("forest_block_step");
    public static final RegistryObject<SoundEvent> FOREST_BLOCK_FALL = registerSoundEvents("forest_block_fall");
    public static final RegistryObject<SoundEvent> FOREST_BLOCK_PLACE = registerSoundEvents("forest_block_place");
    public static final RegistryObject<SoundEvent> FOREST_BLOCK_HIT = registerSoundEvents("forest_block_hit");

    public static final ForgeSoundType FOREST_BLOCK_SOUNDS = new ForgeSoundType(1f,1f,
            ModSounds.FOREST_BLOCK_BREAK, ModSounds.FOREST_BLOCK_STEP, ModSounds.FOREST_BLOCK_FALL, ModSounds.FOREST_BLOCK_PLACE, ModSounds.FOREST_BLOCK_HIT);

    //other stuff yehayeha
    public static final RegistryObject<SoundEvent> SDOOR_OPEN = registerSoundEvents("sdoor_open");
    public static final RegistryObject<SoundEvent> SDOOR_CLOSE = registerSoundEvents("sdoor_close");
    public static final RegistryObject<SoundEvent> HDOOR_OPEN = registerSoundEvents("hdoor_open");
    public static final RegistryObject<SoundEvent> HDOOR_CLOSE = registerSoundEvents("hdoor_close");
    public static final RegistryObject<SoundEvent> VENT_OPEN = registerSoundEvents("vent_open");
    public static final RegistryObject<SoundEvent> VENT_CLOSE = registerSoundEvents("vent_close");
    public static final RegistryObject<SoundEvent> SBUTTON_CLICK_OFF = registerSoundEvents("sbutton_click_off");
    public static final RegistryObject<SoundEvent> SBUTTON_CLICK_ON = registerSoundEvents("sbutton_click_on");
    public static final RegistryObject<SoundEvent> SCPLEVER_PULL = registerSoundEvents("scplever_pull");
    public static final RegistryObject<SoundEvent> PLATE_OFF = registerSoundEvents("plate_off");
    public static final RegistryObject<SoundEvent> PLATE_ON = registerSoundEvents("plate_on");
    public static final RegistryObject<SoundEvent> SHOOT = registerSoundEvents("shoot");
    public static final RegistryObject<SoundEvent> PUTON = registerSoundEvents("puton");

    public static final RegistryObject<SoundEvent> SILENCE = registerSoundEvents("silence");

    //scp173
    public static final RegistryObject<SoundEvent> STATUE_AMBIENT = registerSoundEvents("statue_ambient");
    public static final RegistryObject<SoundEvent> STATUE_HURT = registerSoundEvents("statue_hurt");
    public static final RegistryObject<SoundEvent> STATUE_DEATH = registerSoundEvents("statue_death");
    public static final RegistryObject<SoundEvent> STATUE_STEP = registerSoundEvents("statue_step");
    public static final RegistryObject<SoundEvent> STATUE_ATTACK = registerSoundEvents("statue_attack");

    //scp106
    public static final RegistryObject<SoundEvent> OLDMAN_HURT = registerSoundEvents("oldman_hurt");
    public static final RegistryObject<SoundEvent> OLDMAN_DEATH = registerSoundEvents("oldman_death");
    public static final RegistryObject<SoundEvent> OLDMAN_STEP = registerSoundEvents("oldman_step");

    //scp049
    public static final RegistryObject<SoundEvent> PLAGUE_STEP = registerSoundEvents("plague_step");

    public static final RegistryObject<SoundEvent> SCP_STEP = registerSoundEvents("scp_step");


    private static RegistryObject<SoundEvent> registerSoundEvents(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(SCP.MODID, name)));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}
