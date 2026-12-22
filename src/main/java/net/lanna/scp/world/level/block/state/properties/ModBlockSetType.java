package net.lanna.scp.world.level.block.state.properties;

import com.google.common.base.Suppliers;
import net.lanna.scp.SCP;
import net.lanna.scp.sound.ModSounds;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;

import java.util.function.Supplier;

public class ModBlockSetType {

    public static ResourceLocation parseLocation(final String name) {
        return new ResourceLocation(name);
    }

    public static ResourceLocation location(final String name) {
        return parseLocation(SCP.MODID + ":" + name);
    }

    public static <T> ResourceKey<T> register(final ResourceKey<Registry<T>> registry, final String name) {
        return ResourceKey.create(registry, location(name));
    }

    public static BlockSetType registerBlockSetType(final String name, final boolean canOpenByHand, final SoundType defaultSound, final SoundEvent doorCloseSound, final SoundEvent doorOpenSound, final SoundEvent trapdoorCloseSound, final SoundEvent trapdoorOpenSound, final SoundEvent pressurePlateClickOffSound, final SoundEvent pressurePlateClickOnSound, final SoundEvent buttonClickOffSound, final SoundEvent buttonClickOnSound) {
        return BlockSetType.register(new BlockSetType(location(name).toString(),
                canOpenByHand,
                defaultSound,
                doorCloseSound, doorOpenSound,
                trapdoorCloseSound, trapdoorOpenSound,
                pressurePlateClickOffSound, pressurePlateClickOnSound,
                buttonClickOffSound, buttonClickOnSound)
        );
    }

    public static final Supplier<BlockSetType> KEY = Suppliers.memoize(() -> registerBlockSetType
            ("general", true, ModSounds.DOOR_BLOCK_SOUNDS,
                    ModSounds.SILENCE.get(), ModSounds.SILENCE.get(), ModSounds.SILENCE.get(), ModSounds.SILENCE.get(),
                    ModSounds.SILENCE.get(), ModSounds.SILENCE.get(), ModSounds.SILENCE.get(), ModSounds.SILENCE.get()));
    public static final Supplier<BlockSetType> STANDARD = Suppliers.memoize(() -> registerBlockSetType
            ("general", true, ModSounds.DOOR_BLOCK_SOUNDS,
                    ModSounds.SDOOR_CLOSE.get(), ModSounds.SDOOR_OPEN.get(), ModSounds.VENT_CLOSE.get(), ModSounds.VENT_OPEN.get(),
                    ModSounds.PLATE_OFF.get(), ModSounds.PLATE_ON.get(), ModSounds.SBUTTON_CLICK_OFF.get(), ModSounds.SBUTTON_CLICK_ON.get()));
    public static final Supplier<BlockSetType> HEAVY = Suppliers.memoize(() -> registerBlockSetType
            ("general", true, ModSounds.GENERAL_BLOCK_SOUNDS,
                    ModSounds.HDOOR_CLOSE.get(), ModSounds.HDOOR_OPEN.get(), ModSounds.VENT_CLOSE.get(), ModSounds.VENT_OPEN.get(),
                    ModSounds.PLATE_OFF.get(), ModSounds.PLATE_ON.get(), ModSounds.SBUTTON_CLICK_OFF.get(), ModSounds.SBUTTON_CLICK_ON.get()));
    public static final Supplier<BlockSetType> KEYCARD = Suppliers.memoize(() -> registerBlockSetType
            ("general", true, ModSounds.GENERAL_BLOCK_SOUNDS,
                    ModSounds.SDOOR_CLOSE.get(), ModSounds.SDOOR_OPEN.get(), ModSounds.VENT_CLOSE.get(), ModSounds.VENT_OPEN.get(),
                    ModSounds.PLATE_OFF.get(), ModSounds.PLATE_ON.get(), ModSounds.SILENCE.get(), ModSounds.SILENCE.get()));
    public static final Supplier<BlockSetType> SPECIAL = Suppliers.memoize(() -> registerBlockSetType
            ("general", false, ModSounds.DOOR_BLOCK_SOUNDS,
                    ModSounds.SDOOR_CLOSE.get(), ModSounds.SDOOR_OPEN.get(), ModSounds.VENT_CLOSE.get(), ModSounds.VENT_OPEN.get(),
                    ModSounds.PLATE_OFF.get(), ModSounds.PLATE_ON.get(), ModSounds.SBUTTON_CLICK_OFF.get(), ModSounds.SBUTTON_CLICK_ON.get()));

}
