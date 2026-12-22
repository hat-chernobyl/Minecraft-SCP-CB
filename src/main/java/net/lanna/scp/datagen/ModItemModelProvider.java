package net.lanna.scp.datagen;

import net.lanna.scp.SCP;
import net.lanna.scp.block.ModBlocks;
import net.lanna.scp.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, SCP.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        simpleItem(ModItems.KEYCARD1);
        simpleItem(ModItems.KEYCARD2);
        simpleItem(ModItems.KEYCARD3);
        simpleItem(ModItems.KEYCARD4);
        simpleItem(ModItems.KEYCARD5);
        simpleItem(ModItems.GASMASKI);
        simpleItem(ModItems.SGASMASKI);
        simpleItem(ModItems.NVGI);
        simpleItem(ModItems.NVGREDI);
        simpleItem(ModItems.NVGBLUEI);
        simpleItem(ModItems.NAV);
        simpleItem(ModItems.NAVULT);
        simpleItem(ModItems.RADIO);
        simpleItem(ModItems.DOC);
        simpleItem(ModItems.HAZMAT);
        simpleItem(ModItems.MEDKIT);
        simpleItem(ModItems.SMEDKIT);
        simpleItem(ModItems.BMEDKIT);
        simpleItem(ModItems.BULVEST);
        simpleItem(ModItems.BATTERY);
        simpleItem(ModItems.COIN);
        simpleItem(ModItems.MCARD);
        simpleItem(ModItems.BADGE);
        simpleItem(ModItems.WALLET);
        simpleItem(ModItems.CLIPBOARD);
        simpleItem(ModItems.PCARD);
        simpleItem(ModItems.HAND);
        simpleItem(ModItems.BHAND);
        simpleItem(ModItems.SCP148);
        simpleItem(ModItems.SCP513);
        simpleItem(ModItems.SCP714);
        simpleItem(ModItems.SCP860);
        simpleItem(ModItems.SCP1499I);
        simpleItem(ModItems.SCP1025);
        simpleItem(ModItems.SCP1123);
        simpleItem(ModItems.SCP427);
        simpleItem(ModItems.SCP500);

        //achievements!!11!!11
        simpleItem(ModItems.ACH008);
        simpleItem(ModItems.ACH012);
        simpleItem(ModItems.ACH035);
        simpleItem(ModItems.ACH049);
        simpleItem(ModItems.ACH055);
        simpleItem(ModItems.ACH079);
        simpleItem(ModItems.ACH096);
        simpleItem(ModItems.ACH106);
        simpleItem(ModItems.ACH148);
        simpleItem(ModItems.ACH205);
        simpleItem(ModItems.ACH294);
        simpleItem(ModItems.ACH372);
        simpleItem(ModItems.ACH420);
        simpleItem(ModItems.ACH427);
        simpleItem(ModItems.ACH500);
        simpleItem(ModItems.ACH513);
        simpleItem(ModItems.ACH714);
        simpleItem(ModItems.ACH789);
        simpleItem(ModItems.ACH860);
        simpleItem(ModItems.ACH895);
        simpleItem(ModItems.ACH914);
        simpleItem(ModItems.ACH939);
        simpleItem(ModItems.ACH966);
        simpleItem(ModItems.ACH970);
        simpleItem(ModItems.ACH1025);
        simpleItem(ModItems.ACH1048);
        simpleItem(ModItems.ACH1123);
        simpleItem(ModItems.ACH1162);
        simpleItem(ModItems.ACH1499);
        simpleItem(ModItems.ACHCONSOLE);
        simpleItem(ModItems.ACHHARP);
        simpleItem(ModItems.ACHKETER);
        simpleItem(ModItems.ACHMAYNARD);
        simpleItem(ModItems.ACHOMNI);
        simpleItem(ModItems.ACHPD);
        simpleItem(ModItems.ACHSNAV);
        simpleItem(ModItems.ACHTESLA);

        evenSimplerPropBlockItem(ModBlocks.HCZWALL);
        evenSimplerPropBlockItem(ModBlocks.HCZWALLCORNER);
        evenSimplerPropBlockItem(ModBlocks.HCZWALLTOP);
        evenSimplerPropBlockItem(ModBlocks.HCZWALLCORNERTOP);
        evenSimplerBlockItem(ModBlocks.SBUTTON);
        evenSimplerBlockItem(ModBlocks.KBUTTON);
        evenSimplerBlockItem(ModBlocks.CBUTTON);
        evenSimplerBlockItem(ModBlocks.HBUTTON);
        evenSimplerBlockItem(ModBlocks.SCPLEVER);
        evenSimplerBlockItem(ModBlocks.METALGRATE);
        evenSimplerBlockItem(ModBlocks.SCP012HOLD);
        evenSimplerBlockItem(ModBlocks.LIGHT);
        evenSimplerBlockItem(ModBlocks.LIGHTDIM);
        evenSimplerBlockItem(ModBlocks.LIGHT_OFF);
        evenSimplerBlockItem(ModBlocks.LAMP);
        evenSimplerBlockItem(ModBlocks.LAMPDIM);
        evenSimplerBlockItem(ModBlocks.LAMP_OFF);
        evenSimplerBlockItem(ModBlocks.FLOODLAMP);
        evenSimplerBlockItem(ModBlocks.FLOODLAMP_OFF);
        evenSimplerPropBlockItem(ModBlocks.SCP079);
        evenSimplerPropBlockItem(ModBlocks.SCP079FACE);
        evenSimplerPropBlockItem(ModBlocks.SCP079X);
        evenSimplerBlockItem(ModBlocks.CABINET);
        evenSimplerBlockItem(ModBlocks.SCP012);
        evenSimplerBlockItem(ModBlocks.CAMERA);
        evenSimplerBlockItem(ModBlocks.DESK);
        evenSimplerPropBlockItem(ModBlocks.COMPUTER);
        evenSimplerPropBlockItem(ModBlocks.CCTV);
        evenSimplerPropBlockItem(ModBlocks.LOCKDOWNLCZON);
        evenSimplerPropBlockItem(ModBlocks.LOCKDOWNLCZOOFF);
        evenSimplerPropBlockItem(ModBlocks.LOCKER1);
        evenSimplerPropBlockItem(ModBlocks.LOCKER2);
        evenSimplerPropBlockItem(ModBlocks.FEMUR1);
        evenSimplerPropBlockItem(ModBlocks.FEMUR2);
        evenSimplerPropBlockItem(ModBlocks.FEMUR3);
        evenSimplerPropBlockItem(ModBlocks.FEMUR4);
        evenSimplerPropBlockItem(ModBlocks.FEMUR5);

        simpleBlockItem(ModBlocks.LABEL173);
        simpleBlockItem(ModBlocks.LABEL914);
        simpleBlockItem(ModBlocks.LABEL012);
        simpleBlockItem(ModBlocks.LABEL079);
        simpleBlockItem(ModBlocks.LABEL008);
        simpleBlockItem(ModBlocks.LABEL035);
        simpleBlockItem(ModBlocks.LABEL049);
        simpleBlockItem(ModBlocks.LABEL106);
        simpleBlockItem(ModBlocks.LABEL205);
        simpleBlockItem(ModBlocks.LABEL372);
        simpleBlockItem(ModBlocks.LABEL1123);
        simpleBlockItem(ModBlocks.LABEL966);
        simpleBlockItem(ModBlocks.LABEL513);
        simpleBlockItem(ModBlocks.LABEL895);
        simpleBlockItem(ModBlocks.LABELMEDBAY);

        simpleBlockItem(ModBlocks.WARNINGTES);
        simpleBlockItem(ModBlocks.PANELWARNING);
        simpleBlockItem(ModBlocks.AUTHPERS);
        simpleBlockItem(ModBlocks.INTAKE);
        simpleBlockItem(ModBlocks.OUTPUT);
        simpleBlockItem(ModBlocks.VENT_BLOCK);
        simpleBlockItem(ModBlocks.ELECTRICITY);
        simpleBlockItem(ModBlocks.SCPSTOR1);
        simpleBlockItem(ModBlocks.SCPSTOR2);
        simpleBlockItem(ModBlocks.SIGN427);
        simpleBlockItem(ModBlocks.SIGN500);
        simpleBlockItem(ModBlocks.SIGN714);
        simpleBlockItem(ModBlocks.SIGN860);
        simpleBlockItem(ModBlocks.SIGN1025);
        simpleBlockItem(ModBlocks.SIGN1162);
        simpleBlockItem(ModBlocks.SIGN1499);
        simpleBlockItem(ModBlocks.CHAMBER2BLABEL);
        simpleBlockItem(ModBlocks.ENTRANCELABEL);
        simpleBlockItem(ModBlocks.HEAVYLABEL);
        simpleBlockItem(ModBlocks.LIGHTLABEL);
        simpleBlockItem(ModBlocks.LCZLOCK);
        simpleBlockItem(ModBlocks.HCZLOCK);
        simpleBlockItem(ModBlocks.INFOCEN);
        simpleBlockItem(ModBlocks.TIMERLABEL);
        simpleBlockItem(ModBlocks.NOCAM);
        simpleBlockItem(ModBlocks.PIZZA);
        simpleBlockItem(ModBlocks.REPORT);
        simpleBlockItem(ModBlocks.SURV);
        simpleBlockItem(ModBlocks.ONOFF);
        simpleBlockItem(ModBlocks.FEMUR);
        simpleBlockItem(ModBlocks.MAGNET);
        simpleBlockItem(ModBlocks.MAINTUN);
        simpleBlockItem(ModBlocks.SEC2);
        simpleBlockItem(ModBlocks.SEC3);
        simpleBlockItem(ModBlocks.SOUNDTRAN);
        simpleBlockItem(ModBlocks.STORAGE3C);
        simpleBlockItem(ModBlocks.STORAGE3E);
        simpleBlockItem(ModBlocks.CHAMBER049);
        simpleBlockItem(ModBlocks.STORAGE3E);

        //dor

        evenSimplerBDoorBlockItem(ModBlocks.BDOOR_SL);
        evenSimplerBDoorBlockItem(ModBlocks.BDOOR_SR);
        evenSimplerBDoorBlockItem(ModBlocks.BDOOR_BR);
        evenSimplerBDoorBlockItem(ModBlocks.BDOOR_BM);
        evenSimplerBDoorBlockItem(ModBlocks.BDOOR_BL);
        evenSimplerBDoorBlockItem(ModBlocks.BDOOR_MR);
        evenSimplerBDoorBlockItem(ModBlocks.BDOOR_MM);
        evenSimplerBDoorBlockItem(ModBlocks.BDOOR_ML);
        evenSimplerBDoorBlockItem(ModBlocks.BDOOR_TR);
        evenSimplerBDoorBlockItem(ModBlocks.BDOOR_TM);
        evenSimplerBDoorBlockItem(ModBlocks.BDOOR_TL);


        simpleBlockItem(ModBlocks.DOOR860);
        simpleBlockItem(ModBlocks.SCP008);
        simpleBlockItem(ModBlocks.SDOOR);
        simpleBlockItem(ModBlocks.SDOORT);
        simpleBlockItem(ModBlocks.SDOORB);
        simpleBlockItem(ModBlocks.HDOORT);
        simpleBlockItem(ModBlocks.HDOORB);
        simpleBlockItem(ModBlocks.BLOODGLASS);

        simpleBlockItem(ModBlocks.SKDOOR);
        simpleBlockItem(ModBlocks.HDOOR);
        simpleBlockItem(ModBlocks.HKDOOR);
        simpleBlockItem(ModBlocks.CDOOR);
        //stairs
        evenSimplerBlockItem(ModBlocks.LCZ3_STAIRS);
        evenSimplerBlockItem(ModBlocks.TILE_FLOOR_STAIRS);
        evenSimplerBlockItem(ModBlocks.WHITEWALL2_STAIRS);
        evenSimplerBlockItem(ModBlocks.CONCRETE_STAIRS);
        evenSimplerBlockItem(ModBlocks.METAL1_DARK_STAIRS);
        evenSimplerBlockItem(ModBlocks.METAL1_STAIRS);
        evenSimplerBlockItem(ModBlocks.METAL2_STAIRS);
        //slabs
        evenSimplerBlockItem(ModBlocks.LCZ3_SLAB);
        evenSimplerBlockItem(ModBlocks.TILE_FLOOR_SLAB);
        evenSimplerBlockItem(ModBlocks.WHITEWALL2_SLAB);
        evenSimplerBlockItem(ModBlocks.CONCRETE_SLAB);
        evenSimplerBlockItem(ModBlocks.METAL1_DARK_SLAB);
        evenSimplerBlockItem(ModBlocks.METAL1_SLAB);
        evenSimplerBlockItem(ModBlocks.METAL2_SLAB);
        evenSimplerBlockItem(ModBlocks.CORROSION_SLAB);
        //fence
        fenceItem(ModBlocks.METAL1_DARK_RAIL, ModBlocks.METAL1_DARK);
        fenceItem(ModBlocks.METAL1_RAIL, ModBlocks.METAL1);
        //walls
        wallItem(ModBlocks.WHITEWALL2_WALL, ModBlocks.WHITEWALL2);
        //trapdoors
        trapdoorItem(ModBlocks.VENT);



    }
    private ItemModelBuilder simpleItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(SCP.MODID, "item/" + item.getId().getPath()));
    }
    public void evenSimplerBlockItem(RegistryObject<Block> block) {
        this.withExistingParent(SCP.MODID + ":" + ForgeRegistries.BLOCKS.getKey(block.get()).getPath(),
                modLoc("block/" + ForgeRegistries.BLOCKS.getKey(block.get()).getPath()));
    }

    public void evenSimplerPropBlockItem(RegistryObject<Block> block) {
        this.withExistingParent(SCP.MODID + ":" + ForgeRegistries.BLOCKS.getKey(block.get()).getPath(),
                modLoc("block/props/" + ForgeRegistries.BLOCKS.getKey(block.get()).getPath()));
    }

    public void evenSimplerBDoorBlockItem(RegistryObject<Block> block) {
        this.withExistingParent(SCP.MODID + ":" + ForgeRegistries.BLOCKS.getKey(block.get()).getPath(),
                modLoc("block/doors/bdoor/" + ForgeRegistries.BLOCKS.getKey(block.get()).getPath()));
    }

    public void trapdoorItem(RegistryObject<Block> block) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(),
                modLoc("block/" + ForgeRegistries.BLOCKS.getKey(block.get()).getPath() + "_bottom"));
    }

    public void fenceItem(RegistryObject<Block> block, RegistryObject<Block> baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/fence_inventory"))
                .texture("texture",  new ResourceLocation(SCP.MODID, "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }

    public void buttonItem(RegistryObject<Block> block, RegistryObject<Block> baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/button_inventory"))
                .texture("texture",  new ResourceLocation(SCP.MODID, "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }

    public void wallItem(RegistryObject<Block> block, RegistryObject<Block> baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/wall_inventory"))
                .texture("wall",  new ResourceLocation(SCP.MODID, "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }
    private ItemModelBuilder simpleBlockItem(RegistryObject<Block> item) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(SCP.MODID,"item/" + item.getId().getPath()));
    }
}
