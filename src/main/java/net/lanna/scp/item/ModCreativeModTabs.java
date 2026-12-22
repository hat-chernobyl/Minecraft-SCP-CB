package net.lanna.scp.item;

import net.lanna.scp.SCP;
import net.lanna.scp.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModTabs extends CreativeModeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SCP.MODID);

    public static final RegistryObject<CreativeModeTab> SCP_ITEMS = CREATIVE_MODE_TABS.register("scp_items",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.KEYCARD5.get()))
                    .title(Component.translatable("creativetab.scp_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.KEYCARD1.get());
                        output.accept(ModItems.KEYCARD2.get());
                        output.accept(ModItems.KEYCARD3.get());
                        output.accept(ModItems.KEYCARD4.get());
                        output.accept(ModItems.KEYCARD5.get());
                        output.accept(ModItems.GASMASKI.get());
                        output.accept(ModItems.SGASMASKI.get());
                        output.accept(ModItems.NVGI.get());
                        output.accept(ModItems.NVGREDI.get());
                        output.accept(ModItems.NVGBLUEI.get());
                        output.accept(ModItems.NAV.get());
                        output.accept(ModItems.NAVULT.get());
                        output.accept(ModItems.RADIO.get());
                        output.accept(ModItems.MEDKIT.get());
                        output.accept(ModItems.SMEDKIT.get());
                        output.accept(ModItems.BMEDKIT.get());
                        output.accept(ModItems.DOC.get());
                        output.accept(ModItems.HAZMAT.get());
                        output.accept(ModItems.BULVEST.get());
                        output.accept(ModItems.MCARD.get());
                        output.accept(ModItems.BADGE.get());
                        output.accept(ModItems.WALLET.get());
                        output.accept(ModItems.CLIPBOARD.get());
                        output.accept(ModItems.PCARD.get());
                        output.accept(ModItems.BATTERY.get());
                        output.accept(ModItems.COIN.get());
                        output.accept(ModItems.HAND.get());
                        output.accept(ModItems.BHAND.get());
                        output.accept(ModItems.SCP148.get());
                        output.accept(ModItems.SCP513.get());
                        output.accept(ModItems.SCP714.get());
                        output.accept(ModItems.SCP860.get());
                        output.accept(ModItems.SCP1025.get());
                        output.accept(ModItems.SCP1499I.get());
                        output.accept(ModItems.SCP1123.get());
                        output.accept(ModItems.SCP427.get());
                        output.accept(ModItems.SCP500.get());
                        output.accept(ModBlocks.SCP008.get());
                        output.accept(ModBlocks.SCP079.get());
                        output.accept(ModBlocks.SCP079FACE.get());
                        output.accept(ModBlocks.SCP079X.get());
                    })
                    .build());

    public static final RegistryObject<CreativeModeTab> SCP_BLOCKS = CREATIVE_MODE_TABS.register("scp_blocks",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.TILE_FLOOR.get()))
                    .title(Component.translatable("creativetab.scp_blocks"))
                    .displayItems((itemDisplayParameters, output) -> {
                        //items
                        output.accept(ModBlocks.VENT.get());
                        output.accept(ModBlocks.METALGRATE.get());
                        output.accept(ModBlocks.WARNINGFLOOR.get());
                        output.accept(ModBlocks.VENT_BLOCK.get());
                        output.accept(ModBlocks.HCZWALL.get());
                        output.accept(ModBlocks.HCZWALLCORNER.get());
                        output.accept(ModBlocks.HCZWALLTOP.get());
                        output.accept(ModBlocks.HCZWALLCORNERTOP.get());
                        output.accept(ModBlocks.TILE_FLOOR.get());
                        output.accept(ModBlocks.TILE_FLOOR_STAIRS.get());
                        output.accept(ModBlocks.TILE_FLOOR_SLAB.get());
                        output.accept(ModBlocks.LCZ1.get());
                        output.accept(ModBlocks.LCZ2.get());
                        output.accept(ModBlocks.LCZ3_STAIRS.get());
                        output.accept(ModBlocks.LCZ3_SLAB.get());
                        output.accept(ModBlocks.LCZ3_VENT.get());
                        output.accept(ModBlocks.LCZ3.get());
                        output.accept(ModBlocks.LCZ4.get());
                        output.accept(ModBlocks.EZ1.get());
                        output.accept(ModBlocks.EZ2.get());
                        output.accept(ModBlocks.CONCRETEMOSS1.get());
                        output.accept(ModBlocks.CONCRETEMOSS2.get());
                        output.accept(ModBlocks.CONCRETEMOSS3.get());
                        output.accept(ModBlocks.MB.get());
                        output.accept(ModBlocks.WHITEWALL1.get());
                        output.accept(ModBlocks.WHITEWALL2.get());
                        output.accept(ModBlocks.WHITEWALL2_STAIRS.get());
                        output.accept(ModBlocks.WHITEWALL2_SLAB.get());
                        output.accept(ModBlocks.WHITEWALL2_WALL.get());
                        output.accept(ModBlocks.WHITEWALL3.get());
                        output.accept(ModBlocks.CTWALL1.get());
                        output.accept(ModBlocks.CTWALL2.get());
                        output.accept(ModBlocks.CABINET.get());
                        output.accept(ModBlocks.CONCRETE.get());
                        output.accept(ModBlocks.CONCRETE2.get());
                        output.accept(ModBlocks.CONCRETE3.get());
                        output.accept(ModBlocks.CONCRETE_STAIRS.get());
                        output.accept(ModBlocks.CONCRETE_SLAB.get());
                        output.accept(ModBlocks.CEILING1.get());
                        output.accept(ModBlocks.CEILING2.get());
                        output.accept(ModBlocks.METALPANELS1.get());
                        output.accept(ModBlocks.METALPANELS2.get());
                        output.accept(ModBlocks.METALPANELS3.get());
                        output.accept(ModBlocks.METAL1_RED1.get());
                        output.accept(ModBlocks.METAL1_RED2.get());
                        output.accept(ModBlocks.METAL1_RED3.get());
                        output.accept(ModBlocks.METAL1_DARK.get());
                        output.accept(ModBlocks.METAL1_DARK_STAIRS.get());
                        output.accept(ModBlocks.METAL1_DARK_SLAB.get());
                        output.accept(ModBlocks.METAL1_DARK_RAIL.get());
                        output.accept(ModBlocks.METAL1.get());
                        output.accept(ModBlocks.METAL1_STAIRS.get());
                        output.accept(ModBlocks.METAL1_SLAB.get());
                        output.accept(ModBlocks.METAL1_RAIL.get());
                        output.accept(ModBlocks.METAL2.get());
                        output.accept(ModBlocks.METAL2_STAIRS.get());
                        output.accept(ModBlocks.METAL2_SLAB.get());
                        output.accept(ModBlocks.MONITER.get());
                        output.accept(ModBlocks.DESK.get());
                        output.accept(ModBlocks.COMPUTER.get());
                        output.accept(ModBlocks.CCTV.get());
                        output.accept(ModBlocks.LOCKDOWNLCZON.get());
                        output.accept(ModBlocks.LOCKDOWNLCZOOFF.get());
                        output.accept(ModBlocks.FEMUR1.get());
                        output.accept(ModBlocks.FEMUR2.get());
                        output.accept(ModBlocks.FEMUR3.get());
                        output.accept(ModBlocks.FEMUR4.get());
                        output.accept(ModBlocks.FEMUR5.get());
                        output.accept(ModBlocks.LOCKER1.get());
                        output.accept(ModBlocks.LOCKER2.get());
                        output.accept(ModBlocks.KEYBOARD.get());
                        output.accept(ModBlocks.PANELTOP.get());
                        output.accept(ModBlocks.ELECPANEL.get());
                        output.accept(ModBlocks.ELECPANEL2.get());
                        output.accept(ModBlocks.ELECTRICITY.get());
                        output.accept(ModBlocks.TREE860.get());
                        output.accept(ModBlocks.FORESTFLOOR.get());
                        output.accept(ModBlocks.FORESTPATH.get());
                        output.accept(ModBlocks.CORROSION.get());
                        output.accept(ModBlocks.CORROSION_SLAB.get());
                        output.accept(ModBlocks.PDFLOOR.get());
                        output.accept(ModBlocks.PDMOSS.get());
                        output.accept(ModBlocks.PDMOSSRED.get());
                        output.accept(ModBlocks.PDWALL1.get());
                        output.accept(ModBlocks.PDWALL2.get());
                        output.accept(ModBlocks.PDWALL3.get());
                        output.accept(ModBlocks.SCP012.get());
                        output.accept(ModBlocks.SCP012HOLD.get());
                    })
                    .build());

    public static final RegistryObject<CreativeModeTab> SCP_LABELS = CREATIVE_MODE_TABS.register("scp_labels",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.LABEL173.get()))
                    .title(Component.translatable("creativetab.scp_labels"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.LABEL173.get());
                        output.accept(ModBlocks.LABEL914.get());
                        output.accept(ModBlocks.LABEL012.get());
                        output.accept(ModBlocks.LABEL079.get());
                        output.accept(ModBlocks.LABEL008.get());
                        output.accept(ModBlocks.LABEL035.get());
                        output.accept(ModBlocks.LABEL049.get());
                        output.accept(ModBlocks.LABEL106.get());
                        output.accept(ModBlocks.LABEL205.get());
                        output.accept(ModBlocks.LABEL372.get());
                        output.accept(ModBlocks.LABEL1123.get());
                        output.accept(ModBlocks.LABEL966.get());
                        output.accept(ModBlocks.LABEL513.get());
                        output.accept(ModBlocks.LABEL895.get());
                        output.accept(ModBlocks.LABELMEDBAY.get());
                    })
                    .build());

    public static final RegistryObject<CreativeModeTab> SCP_PROPS = CREATIVE_MODE_TABS.register("scp_props",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.SDOOR.get()))
                    .title(Component.translatable("creativetab.scp_props"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.SDOORT.get());
                        output.accept(ModBlocks.SDOORB.get());
                        output.accept(ModBlocks.HDOORT.get());
                        output.accept(ModBlocks.HDOORB.get());
                        output.accept(ModBlocks.DOOR860.get());
                        output.accept(ModBlocks.SDOOR.get());
                        output.accept(ModBlocks.SKDOOR.get());
                        output.accept(ModBlocks.HDOOR.get());
                        output.accept(ModBlocks.HKDOOR.get());
                        output.accept(ModBlocks.CDOOR.get());
                        output.accept(ModBlocks.SBUTTON.get());
                        output.accept(ModBlocks.KBUTTON.get());
                        output.accept(ModBlocks.CBUTTON.get());
                        output.accept(ModBlocks.HBUTTON.get());
                        output.accept(ModBlocks.SCPLEVER.get());
                        output.accept(ModBlocks.BLOOD.get());
                        output.accept(ModBlocks.BLOODGLASS.get());
                        output.accept(ModBlocks.CAMERA.get());
                        output.accept(ModBlocks.LIGHT.get());
                        output.accept(ModBlocks.LIGHTDIM.get());
                        output.accept(ModBlocks.LIGHT_OFF.get());
                        output.accept(ModBlocks.LAMP.get());
                        output.accept(ModBlocks.LAMPDIM.get());
                        output.accept(ModBlocks.LAMP_OFF.get());
                        output.accept(ModBlocks.FLOODLAMP.get());
                        output.accept(ModBlocks.FLOODLAMP_OFF.get());
                        output.accept(ModBlocks.WARNINGTES.get());
                        output.accept(ModBlocks.PANELWARNING.get());
                        output.accept(ModBlocks.AUTHPERS.get());
                        output.accept(ModBlocks.TIMERLABEL.get());
                        output.accept(ModBlocks.INTAKE.get());
                        output.accept(ModBlocks.OUTPUT.get());
                        output.accept(ModBlocks.SCPSTOR1.get());
                        output.accept(ModBlocks.SCPSTOR2.get());
                        output.accept(ModBlocks.SIGN427.get());
                        output.accept(ModBlocks.SIGN500.get());
                        output.accept(ModBlocks.SIGN714.get());
                        output.accept(ModBlocks.SIGN860.get());
                        output.accept(ModBlocks.SIGN1025.get());
                        output.accept(ModBlocks.SIGN1162.get());
                        output.accept(ModBlocks.SIGN1499.get());
                        output.accept(ModBlocks.CHAMBER049.get());
                        output.accept(ModBlocks.CHAMBER2BLABEL.get());
                        output.accept(ModBlocks.ENTRANCELABEL.get());
                        output.accept(ModBlocks.HEAVYLABEL.get());
                        output.accept(ModBlocks.LIGHTLABEL.get());
                        output.accept(ModBlocks.LCZLOCK.get());
                        output.accept(ModBlocks.HCZLOCK.get());
                        output.accept(ModBlocks.INFOCEN.get());
                        output.accept(ModBlocks.NOCAM.get());
                        output.accept(ModBlocks.PIZZA.get());
                        output.accept(ModBlocks.REPORT.get());
                        output.accept(ModBlocks.SURV.get());
                        output.accept(ModBlocks.ONOFF.get());
                        output.accept(ModBlocks.FEMUR.get());
                        output.accept(ModBlocks.MAGNET.get());
                        output.accept(ModBlocks.MAINTUN.get());
                        output.accept(ModBlocks.SEC2.get());
                        output.accept(ModBlocks.SEC3.get());
                        output.accept(ModBlocks.SOUNDTRAN.get());
                        output.accept(ModBlocks.STORAGE3C.get());
                        output.accept(ModBlocks.STORAGE3E.get());
                        output.accept(ModBlocks.BDOOR_BL.get());
                        output.accept(ModBlocks.BDOOR_BM.get());
                        output.accept(ModBlocks.BDOOR_BR.get());
                        output.accept(ModBlocks.BDOOR_ML.get());
                        output.accept(ModBlocks.BDOOR_MM.get());
                        output.accept(ModBlocks.BDOOR_MR.get());
                        output.accept(ModBlocks.BDOOR_TL.get());
                        output.accept(ModBlocks.BDOOR_TM.get());
                        output.accept(ModBlocks.BDOOR_TR.get());
                        output.accept(ModBlocks.BDOOR_SL.get());
                        output.accept(ModBlocks.BDOOR_SR.get());
                    })
                    .build());

    protected ModCreativeModTabs(Builder builder) {
        super(builder);
    }

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
