package net.lanna.scp.block;

import net.lanna.scp.SCP;
import net.lanna.scp.block.custom.*;
import net.lanna.scp.item.ModItems;
import net.lanna.scp.sound.ModSounds;
import net.lanna.scp.world.level.block.state.properties.ModBlockSetType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
        DeferredRegister.create(ForgeRegistries.BLOCKS, SCP.MODID);
//

    public static final RegistryObject<Block> TEST = registerBlock("test",
            () -> new Save(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> TILE_FLOOR = registerBlock("tile_floor",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LCZ1 = registerBlock("lcz1",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LCZ2 = registerBlock("lcz2",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LCZ3 = registerBlock("lcz3",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LCZ3_VENT = registerBlock("lcz3_vent",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LCZ4 = registerBlock("lcz4",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> EZ1 = registerBlock("ez1",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> EZ2 = registerBlock("ez2",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> CONCRETEMOSS1 = registerBlock("concretemoss1",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> CONCRETEMOSS2 = registerBlock("concretemoss2",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> CONCRETEMOSS3 = registerBlock("concretemoss3",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> MB = registerBlock("mb",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> WHITEWALL1 = registerBlock("whitewall1",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> WHITEWALL2 = registerBlock("whitewall2",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> WHITEWALL3 = registerBlock("whitewall3",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> CONCRETE = registerBlock("concrete",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> CONCRETE2 = registerBlock("concrete2",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> CONCRETE3 = registerBlock("concrete3",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> CEILING1 = registerBlock("ceiling1",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> CEILING2 = registerBlock("ceiling2",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> METAL1_RED1 = registerBlock("metal1_red1",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> METAL1_RED2 = registerBlock("metal1_red2",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> METAL1_RED3 = registerBlock("metal1_red3",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> METAL1_DARK = registerBlock("metal1_dark",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> METAL1 = registerBlock("metal1",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> METAL2 = registerBlock("metal2",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> METALPANELS1 = registerBlock("metalpanels1",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> METALPANELS2 = registerBlock("metalpanels2",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> METALPANELS3 = registerBlock("metalpanels3",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> MONITER = registerBlock("moniter",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> VENT_BLOCK = registerBlock("vent_block",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noCollission().sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> KEYBOARD = registerBlock("keyboard",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> PANELTOP = registerBlock("paneltop",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> ELECPANEL = registerBlock("elecpanel",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> ELECPANEL2 = registerBlock("elecpanel2",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> WARNINGFLOOR = registerBlock("warningfloor",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> CTWALL1 = registerBlock("ctwall1",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> CTWALL2 = registerBlock("ctwall2",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> METALGRATE = registerBlock("metalgrate",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS).noOcclusion()));
    public static final RegistryObject<Block> BLOOD = registerBlock("blood",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> BLOODGLASS = registerBlock("bloodglass",
            () -> new SlideDoorBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS).noOcclusion()));

    //spefcial blocks :DDDD
        //not blocks
    public static final RegistryObject<Block> SBUTTON = registerBlock("sbutton",
            () -> new SCPButton(BlockBehaviour.Properties.copy(Blocks.STONE_BUTTON).sound(ModSounds.GENERAL_BLOCK_SOUNDS),
                    ModBlockSetType.STANDARD.get(), 25, true));
    public static final RegistryObject<Block> KBUTTON = registerBlock("kbutton",
            () -> new SCPButton(BlockBehaviour.Properties.copy(Blocks.STONE_BUTTON).sound(ModSounds.GENERAL_BLOCK_SOUNDS),
                    ModBlockSetType.KEYCARD.get(), 35, true));
    public static final RegistryObject<Block> CBUTTON = registerBlock("cbutton",
            () -> new SCPButton(BlockBehaviour.Properties.copy(Blocks.STONE_BUTTON).sound(ModSounds.GENERAL_BLOCK_SOUNDS),
                    ModBlockSetType.KEYCARD.get(), 35, true));
    public static final RegistryObject<Block> HBUTTON = registerBlock("hbutton",
            () -> new SCPButton(BlockBehaviour.Properties.copy(Blocks.STONE_BUTTON).sound(ModSounds.GENERAL_BLOCK_SOUNDS),
                    ModBlockSetType.KEYCARD.get(), 35, true));
    public static final RegistryObject<Block> SCPLEVER = registerBlock("scplever",
            () -> new SCPLever(BlockBehaviour.Properties.copy(Blocks.LEVER).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> VENT = registerBlock("vent",
            () -> new TrapDoorBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS).noOcclusion(), ModBlockSetType.SPECIAL.get()));
    public static final RegistryObject<Block> ELECTRICITY = registerBlock("electricity",
            () -> new BDoorMBlock(BlockBehaviour.Properties.copy(Blocks.LANTERN).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    //block variations
    public static final RegistryObject<Block> SDOORT = registerBlock("sdoort",
            () -> new SlideDoorBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> SDOORB = registerBlock("sdoorb",
            () -> new SlideDoorBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> HDOORT = registerBlock("hdoort",
            () -> new SlideDoorBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> HDOORB = registerBlock("hdoorb",
            () -> new SlideDoorBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));

    public static final RegistryObject<Block> BDOOR_SL = registerBlock("bdoor_sl",
            () -> new BDoorSBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> BDOOR_SR = registerBlock("bdoor_sr",
            () -> new BDoorSBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> BDOOR_BL = registerBlock("bdoor_bl",
            () -> new BDoorMBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> BDOOR_BM = registerBlock("bdoor_bm",
            () -> new BDoorMBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> BDOOR_BR = registerBlock("bdoor_br",
            () -> new BDoorMBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> BDOOR_ML = registerBlock("bdoor_ml",
            () -> new BDoorMBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> BDOOR_MM = registerBlock("bdoor_mm",
            () -> new BDoorMBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> BDOOR_MR = registerBlock("bdoor_mr",
            () -> new BDoorMBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> BDOOR_TL = registerBlock("bdoor_tl",
            () -> new BDoorMBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> BDOOR_TM = registerBlock("bdoor_tm",
            () -> new BDoorMBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> BDOOR_TR = registerBlock("bdoor_tr",
            () -> new BDoorMBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));

    public static final RegistryObject<Block> CABINET = registerBlock("cabinet",
            () -> new HorizontalBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> CAMERA = registerBlock("camera",
            () -> new HorizontalBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> DESK = registerBlock("desk",
            () -> new HorizontalBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> COMPUTER = registerBlock("computer",
            () -> new HorizontalBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noCollission().noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
        public static final RegistryObject<Block> CCTV = registerBlock("cctv",
            () -> new CCTVBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LOCKDOWNLCZON = registerBlock("lockdownlczon",
            () -> new CCTVBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LOCKDOWNLCZOOFF = registerBlock("lockdownlczoff",
            () -> new CCTVBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LOCKER1 = registerBlock("locker1",
            () -> new CCTVBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LOCKER2 = registerBlock("locker2",
            () -> new CCTVBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> FEMUR1 = registerBlock("femur1",
            () -> new CCTVBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> FEMUR2 = registerBlock("femur2",
            () -> new CCTVBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> FEMUR3 = registerBlock("femur3",
            () -> new CCTVBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> FEMUR4 = registerBlock("femur4",
            () -> new CCTVBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> FEMUR5 = registerBlock("femur5",
            () -> new CCTVBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));

    //yes
    public static final RegistryObject<Block> DOOR860 = registerBlock("door860",
            () -> new DoorKey(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.DOOR_BLOCK_SOUNDS), ModBlockSetType.KEY.get()));
    public static final RegistryObject<Block> SCP008 = registerBlock("scp008",
            () -> new Plague(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.DOOR_BLOCK_SOUNDS), ModBlockSetType.KEY.get()));
    public static final RegistryObject<Block> SDOOR = registerBlock("sdoor",
            () -> new SlideDoor(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.DOOR_BLOCK_SOUNDS), ModBlockSetType.STANDARD.get()));
    public static final RegistryObject<Block> SKDOOR = registerBlock("skdoor",
            () -> new SlideDoor(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.DOOR_BLOCK_SOUNDS), ModBlockSetType.SPECIAL.get()));
    public static final RegistryObject<Block> HDOOR = registerBlock("hdoor",
            () -> new SlideDoor(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.DOOR_BLOCK_SOUNDS), ModBlockSetType.HEAVY.get()));
    public static final RegistryObject<Block> HKDOOR = registerBlock("hkdoor",
                () -> new SlideDoor(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.DOOR_BLOCK_SOUNDS), ModBlockSetType.SPECIAL.get()));
    public static final RegistryObject<Block> CDOOR = registerBlock("cdoor",
            () -> new SlideDoor(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS), ModBlockSetType.SPECIAL.get()));
    public static final RegistryObject<Block> LIGHT = registerBlock("light",
            () -> new Light(BlockBehaviour.Properties.copy(Blocks.LANTERN).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LIGHTDIM = registerBlock("lightdim",
            () -> new Light(BlockBehaviour.Properties.copy(Blocks.LANTERN).sound(ModSounds.GENERAL_BLOCK_SOUNDS).lightLevel((defaultBlockState) -> 9)));
    public static final RegistryObject<Block> LIGHT_OFF = registerBlock("light_off",
            () -> new Light(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LAMP = registerBlock("lamp",
            () -> new Lamp(BlockBehaviour.Properties.copy(Blocks.LANTERN).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LAMPDIM = registerBlock("lampdim",
            () -> new Lamp(BlockBehaviour.Properties.copy(Blocks.LANTERN).sound(ModSounds.GENERAL_BLOCK_SOUNDS).lightLevel((defaultBlockState) -> 9)));
    public static final RegistryObject<Block> LAMP_OFF = registerBlock("lamp_off",
            () -> new Lamp(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> FLOODLAMP = registerBlock("floodlamp",
            () -> new HorizontalBlock(BlockBehaviour.Properties.copy(Blocks.LANTERN).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> FLOODLAMP_OFF = registerBlock("floodlamp_off",
            () -> new HorizontalBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> SCP079 = registerBlock("scp079",
            () -> new HorizontalBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> SCP079FACE = registerBlock("scp079face",
            () -> new HorizontalBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> SCP079X = registerBlock("scp079x",
            () -> new HorizontalBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));

    public static final RegistryObject<Block> LABEL173 = registerBlock("label173",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LABEL914 = registerBlock("label914",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LABEL205 = registerBlock("label205",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LABEL035 = registerBlock("label035",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LABEL049 = registerBlock("label049",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LABEL106 = registerBlock("label106",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LABEL372 = registerBlock("label372",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LABEL513 = registerBlock("label513",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LABEL895 = registerBlock("label895",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LABEL966 = registerBlock("label966",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LABEL1123 = registerBlock("label1123",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LABEL079 = registerBlock("label079",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LABEL012 = registerBlock("label012",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LABEL008 = registerBlock("label008",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LABELMEDBAY = registerBlock("labelmedbay",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));

    public static final RegistryObject<Block> HCZWALL = registerBlock("hczwall",
            () -> new HCZWallBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> HCZWALLCORNER = registerBlock("hczwallcorner",
            () -> new HCZWallCornerBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> HCZWALLTOP = registerBlock("hczwalltop",
            () -> new HCZWallTopBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> HCZWALLCORNERTOP = registerBlock("hczwallcornertop",
            () -> new HCZWallCornerTopBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> WARNINGTES = registerBlock("warningtes",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> PANELWARNING = registerBlock("panelwarning",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> AUTHPERS = registerBlock("authpers",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> INTAKE = registerBlock("intake",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> OUTPUT = registerBlock("output",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> SIGN427 = registerBlock("sign427",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> SIGN500 = registerBlock("sign500",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> SIGN714 = registerBlock("sign714",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> SIGN860 = registerBlock("sign860",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> SIGN1025 = registerBlock("sign1025",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> SIGN1162 = registerBlock("sign1162",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> SIGN1499 = registerBlock("sign1499",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> SCPSTOR1 = registerBlock("scpstor1",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> SCPSTOR2 = registerBlock("scpstor2",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> TIMERLABEL = registerBlock("timerlabel",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> CHAMBER2BLABEL = registerBlock("chamber2blabel",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> ENTRANCELABEL = registerBlock("entrancelabel",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> HEAVYLABEL = registerBlock("heavylabel",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LIGHTLABEL = registerBlock("lightlabel",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LCZLOCK = registerBlock("lczlock",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> HCZLOCK = registerBlock("hczlock",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> INFOCEN = registerBlock("infocen",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> NOCAM = registerBlock("nocam",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> PIZZA = registerBlock("pizza",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> REPORT = registerBlock("report",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> SURV = registerBlock("surv",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> ONOFF = registerBlock("onoff",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> FEMUR = registerBlock("femur",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> MAGNET = registerBlock("magnet",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> MAINTUN = registerBlock("maintun",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> SEC2 = registerBlock("sec2",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> SEC3 = registerBlock("sec3",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> SOUNDTRAN = registerBlock("soundtran",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> STORAGE3C = registerBlock("storage3c",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> STORAGE3E = registerBlock("storage3e",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> CHAMBER049 = registerBlock("chamber049",
            () -> new LabelBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.GENERAL_BLOCK_SOUNDS)));



    //block
    public static final RegistryObject<Block> TILE_FLOOR_STAIRS = registerBlock("tile_floor_stairs",
            () -> new StairBlock(() -> ModBlocks.TILE_FLOOR.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LCZ3_STAIRS = registerBlock("lcz3_stairs",
            () -> new StairBlock(() -> ModBlocks.LCZ3.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> LCZ3_SLAB = registerBlock("lcz3_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> TILE_FLOOR_SLAB = registerBlock("tile_floor_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> WHITEWALL2_STAIRS = registerBlock("whitewall2_stairs",
            () -> new StairBlock(() -> ModBlocks.WHITEWALL2.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> WHITEWALL2_SLAB = registerBlock("whitewall2_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> WHITEWALL2_WALL = registerBlock("whitewall2_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> CONCRETE_STAIRS = registerBlock("concrete_stairs",
            () -> new StairBlock(() -> ModBlocks.CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> CONCRETE_SLAB = registerBlock("concrete_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.GENERAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> METAL1_DARK_STAIRS = registerBlock("metal1_dark_stairs",
            () -> new StairBlock(() -> ModBlocks.METAL1_DARK.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> METAL1_DARK_SLAB = registerBlock("metal1_dark_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> METAL1_DARK_RAIL = registerBlock("metal1_dark_rail",
            () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> METAL1_STAIRS = registerBlock("metal1_stairs",
            () -> new StairBlock(() -> ModBlocks.METAL1.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> METAL1_SLAB = registerBlock("metal1_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> METAL1_RAIL = registerBlock("metal1_rail",
            () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> METAL2_STAIRS = registerBlock("metal2_stairs",
            () -> new StairBlock(() -> ModBlocks.METAL2.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> METAL2_SLAB = registerBlock("metal2_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> CORROSION_SLAB = registerBlock("corrosion_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.SOUL_SAND).sound(ModSounds.PD_BLOCK_SOUNDS)));

    //scp blocks?
    public static final RegistryObject<Block> SCP012 = registerBlock("scp012",
            () -> new HorizontalBlock(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion().sound(ModSounds.METAL_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> SCP012HOLD = registerBlock("scp012hold",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.METAL_BLOCK_SOUNDS).noOcclusion()));
    public static final RegistryObject<Block> LUKA = registerBlock("luka",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.FOREST_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> CORROSION = registerBlock("corrosion",
            () -> new SoulSandBlock(BlockBehaviour.Properties.copy(Blocks.SOUL_SAND).sound(ModSounds.PD_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> PDFLOOR = registerBlock("pdfloor",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.PD_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> PDMOSS = registerBlock("pdmoss",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.PD_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> PDMOSSRED = registerBlock("pdmossred",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.PD_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> PDWALL1 = registerBlock("pdwall1",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.PD_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> PDWALL2 = registerBlock("pdwall2",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.PD_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> PDWALL3 = registerBlock("pdwall3",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.PD_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> FORESTFLOOR = registerBlock("forestfloor",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.FOREST_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> FORESTPATH = registerBlock("forestpath",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(ModSounds.FOREST_BLOCK_SOUNDS)));
    public static final RegistryObject<Block> TREE860 = registerBlock("tree860",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BLACK_CONCRETE).sound(SoundType.WOOD)));
//


    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static<T extends Block>RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));

    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }

}
