package net.lanna.scp.item;

import net.lanna.scp.SCP;
import net.lanna.scp.item.custom.UsableItem;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, SCP.MODID);

    //standard items
    public static final RegistryObject<Item> KEYCARD1 = ITEMS.register("keycard1",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> KEYCARD2 = ITEMS.register("keycard2",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> KEYCARD3 = ITEMS.register("keycard3",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> KEYCARD4 = ITEMS.register("keycard4",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> KEYCARD5 = ITEMS.register("keycard5",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> NAV = ITEMS.register("nav",
            () -> new UsableItem<>(new Item.Properties().durability(25), EntityType.PIG, 7));
    public static final RegistryObject<Item> NAVULT = ITEMS.register("navult",
            () -> new UsableItem<>(new Item.Properties().durability(25), EntityType.PIG, 7));
    public static final RegistryObject<Item> RADIO = ITEMS.register("radio",
            () -> new UsableItem<>(new Item.Properties().durability(25), EntityType.PIG, 7));
    public static final RegistryObject<Item> DOC = ITEMS.register("doc",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> HAZMAT = ITEMS.register("hazmat",
            () -> new UsableItem<>(new Item.Properties().durability(25), EntityType.PIG, 7));
    public static final RegistryObject<Item> MEDKIT = ITEMS.register("medkit",
            () -> new UsableItem<>(new Item.Properties().durability(25), EntityType.PIG, 7));
    public static final RegistryObject<Item> SMEDKIT = ITEMS.register("smedkit",
            () -> new UsableItem<>(new Item.Properties().durability(25), EntityType.PIG, 7));
    public static final RegistryObject<Item> BMEDKIT = ITEMS.register("bmedkit",
            () -> new UsableItem<>(new Item.Properties().durability(25), EntityType.PIG, 7));
    public static final RegistryObject<Item> BULVEST = ITEMS.register("bulvest",
            () -> new UsableItem<>(new Item.Properties().durability(25), EntityType.PIG, 7));
    public static final RegistryObject<Item> BATTERY = ITEMS.register("battery",
            () -> new UsableItem<>(new Item.Properties().durability(25), EntityType.PIG, 7));
    public static final RegistryObject<Item> MCARD = ITEMS.register("mcard",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> BADGE = ITEMS.register("badge",
            () -> new UsableItem<>(new Item.Properties().durability(25), EntityType.PIG, 7));
    public static final RegistryObject<Item> WALLET = ITEMS.register("wallet",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CLIPBOARD = ITEMS.register("clipboard",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PCARD = ITEMS.register("pcard",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> COIN = ITEMS.register("coin",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> HAND = ITEMS.register("hand",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> BHAND = ITEMS.register("bhand",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SCP148 = ITEMS.register("scp148",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SCP513 = ITEMS.register("scp513",
            () -> new UsableItem<>(new Item.Properties().durability(25), EntityType.PIG, 7));
    public static final RegistryObject<Item> SCP714 = ITEMS.register("scp714",
            () -> new UsableItem<>(new Item.Properties().durability(25), EntityType.PIG, 7));
    public static final RegistryObject<Item> SCP860 = ITEMS.register("scp860",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SCP1025 = ITEMS.register("scp1025",
            () -> new UsableItem<>(new Item.Properties().durability(25), EntityType.PIG, 7));
    public static final RegistryObject<Item> SCP1123 = ITEMS.register("scp1123",
            () -> new UsableItem<>(new Item.Properties().durability(25), EntityType.PIG, 7));
    public static final RegistryObject<Item> SCP427 = ITEMS.register("scp427",
            () -> new UsableItem<>(new Item.Properties().durability(25), EntityType.PIG, 7));
    public static final RegistryObject<Item> SCP500 = ITEMS.register("scp500",
            () -> new UsableItem<>(new Item.Properties().durability(25), EntityType.PIG, 7));

    //wearables
    public static final RegistryObject<Item> GASMASKI = ITEMS.register("gasmaski",
            () -> new ArmorItem(ModArmorMaterials.GASMASK, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> SGASMASKI = ITEMS.register("sgasmaski",
            () -> new ArmorItem(ModArmorMaterials.SGASMASK, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> SCP1499I = ITEMS.register("gasmask1499i",
            () -> new ArmorItem(ModArmorMaterials.RUSSIANGASMASK, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> NVGI = ITEMS.register("nvgi",
            () -> new ArmorItem(ModArmorMaterials.NVG, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> NVGREDI = ITEMS.register("nvgredi",
            () -> new ArmorItem(ModArmorMaterials.NVGRED, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> NVGBLUEI = ITEMS.register("nvgbluei",
            () -> new ArmorItem(ModArmorMaterials.NVGBLUE, ArmorItem.Type.HELMET, new Item.Properties()));

    //achievements!!!
    public static final RegistryObject<Item> ACH008 = ITEMS.register("ach008",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH012 = ITEMS.register("ach012",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH035 = ITEMS.register("ach035",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH049 = ITEMS.register("ach049",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH055 = ITEMS.register("ach055",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH079 = ITEMS.register("ach079",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH096 = ITEMS.register("ach096",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH106 = ITEMS.register("ach106",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH148 = ITEMS.register("ach148",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH205 = ITEMS.register("ach205",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH294 = ITEMS.register("ach294",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH372 = ITEMS.register("ach372",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH420 = ITEMS.register("ach420",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH427 = ITEMS.register("ach427",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH500 = ITEMS.register("ach500",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH513 = ITEMS.register("ach513",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH714 = ITEMS.register("ach714",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH789 = ITEMS.register("ach789",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH860 = ITEMS.register("ach860",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH895 = ITEMS.register("ach895",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH914 = ITEMS.register("ach914",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH939 = ITEMS.register("ach939",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH966 = ITEMS.register("ach966",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH970 = ITEMS.register("ach970",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH1025 = ITEMS.register("ach1025",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH1048 = ITEMS.register("ach1048",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH1123 = ITEMS.register("ach1123",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH1162 = ITEMS.register("ach1162",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACH1499 = ITEMS.register("ach1499",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACHCONSOLE = ITEMS.register("achconsole",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACHHARP = ITEMS.register("achharp",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACHKETER = ITEMS.register("achketer",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACHMAYNARD = ITEMS.register("achmaynard",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACHOMNI = ITEMS.register("achomni",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACHPD = ITEMS.register("achpd",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACHSNAV = ITEMS.register("achsnav",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ACHTESLA = ITEMS.register("achtesla",
            () -> new Item(new Item.Properties()));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
