package com.Frogsty.PastLife.item;

import com.Frogsty.PastLife.PastLife;
import com.Frogsty.PastLife.entity.ModEntities;
import com.Frogsty.PastLife.item.custom.GoldenSpearItem;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.awt.*;
import java.util.List;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, PastLife.MOD_ID);

    public static final RegistryObject<Item> ANCIENT_BANDAGE =ITEMS.register("ancient_bandage",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> MUMMY_FISH =ITEMS.register("mummy_fish",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SCARAB =ITEMS.register("scarab",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SCARAB_GEM =ITEMS.register("scarab_gem",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SOUL =ITEMS.register("soul",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CHRONICLE_OF_THE_PAST =ITEMS.register("chronicle_of_the_past",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GOLDEN_MOON =ITEMS.register("golden_moon",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GOLDEN_SICKLE =ITEMS.register("golden_sickle",
            () -> new Item(new Item.Properties().stacksTo(1).durability(250)));
    public static final RegistryObject<Item> GOLDEN_SPEAR =ITEMS.register("golden_spear",
            () -> new GoldenSpearItem(new Item.Properties().stacksTo(1).durability(250)));
    public static final RegistryObject<Item> ANCIENT_AXE =ITEMS.register("ancient_axe",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<SwordItem> GOLDEN_KHOPESH =ITEMS.register("golden_khopesh",
            () -> new SwordItem(Tiers.GOLD, new Item.Properties().stacksTo(1).attributes(SwordItem.createAttributes(Tiers.GOLD, 4, -1.8F)).durability(Tiers.GOLD.getUses())));
    public static final RegistryObject<Item> DUNE_STAFF =ITEMS.register("dune_staff",
            () -> new Item(new Item.Properties().stacksTo(1)));




public static final RegistryObject<Item> PEBBLES_PILE =ITEMS.register("pebbles_pile",
        () -> new Item(new Item.Properties()));

public static final RegistryObject<Item> STEEL_INGOT =ITEMS.register("steel_ingot",
        () -> new Item(new Item.Properties()));
public static final RegistryObject<Item> BUZZ_ROD =ITEMS.register("buzz_rod",
        () -> new Item(new Item.Properties()));

public static final RegistryObject<Item> SCARAB_SPAWN_EGG = ITEMS.register("scarab_spawn_egg",
        () -> new ForgeSpawnEggItem(ModEntities.SCARAB, 0x262421, 0x35312f, new Item.Properties()));
    public static final RegistryObject<Item> DUNE_CAT_SPAWN_EGG = ITEMS.register("dune_cat_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.DUNE_CAT, 0x080e37, 0xfbc816, new Item.Properties()));
    public static final RegistryObject<Item> MUMMY_SPAWN_EGG = ITEMS.register("mummy_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.MUMMY, 0xc9ad70, 0x5d5543, new Item.Properties()));

    public static void register(IEventBus eventBus) { ITEMS.register(eventBus);}
}
