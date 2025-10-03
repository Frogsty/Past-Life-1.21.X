package com.Frogsty.PastLife;

import com.Frogsty.PastLife.block.ModBlocks;
import com.Frogsty.PastLife.entity.ModEntities;
import com.Frogsty.PastLife.entity.client.DuneCatRenderer;
import com.Frogsty.PastLife.entity.client.GoldenSpearEntityRenderer;
import com.Frogsty.PastLife.entity.client.MummyRenderer;
import com.Frogsty.PastLife.entity.client.ScarabRenderer;
import com.Frogsty.PastLife.item.ModCreativeModeTabs;
import com.Frogsty.PastLife.item.ModItems;
import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(PastLife.MOD_ID)
public class PastLife {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "pastlife";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    public PastLife() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);

        ModCreativeModeTabs.register(modEventBus);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModEntities.register(modEventBus);


        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ForgeConfigSpec so that Forge can create and load the config file for us
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    public static ResourceLocation res(String s) {
        return null;
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
    }
    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            //VOLT FORGE
            event.accept(ModItems.PEBBLES_PILE);


            //RIVER DELTAS
            event.accept(ModItems.STEEL_INGOT);
            event.accept(ModItems.BUZZ_ROD);


            //LEGACY OF THE PHARAOH
            event.accept(ModItems.CHRONICLE_OF_THE_PAST);
            event.accept(ModItems.ANCIENT_BANDAGE);
            event.accept(ModItems.MUMMY_FISH);
            event.accept(ModItems.SCARAB);
            event.accept(ModItems.SCARAB_GEM);
            event.accept(ModItems.SOUL);
            event.accept(ModItems.GOLDEN_MOON);
            event.accept(ModItems.GOLDEN_KHOPESH);
        }

        if(event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {



            //VOLT FORGE
            event.accept(ModBlocks.STEEL_BLOCK);
            event.accept(ModBlocks.STEEL_GRATES);
            event.accept(ModBlocks.CHISELED_STEEL);
            event.accept(ModBlocks.TEMPERES_GLASS);
            event.accept(ModBlocks.STEEL_PILLAR);
            event.accept(ModBlocks.CUT_STEEL);
            event.accept(ModBlocks.GABBRO);
            event.accept(ModBlocks.POLISHED_GABBRO);
            event.accept(ModBlocks.GABBRO_BRICKS);
            event.accept(ModBlocks.GABBRO_SLAB);
            event.accept(ModBlocks.POLISHED_GABBRO_SLAB);
            event.accept(ModBlocks.GABBRO_BRICKS_SLAB);
            event.accept(ModBlocks.GABBRO_STAIRS);
            event.accept(ModBlocks.POLISHED_GABBRO_STAIRS);
            event.accept(ModBlocks.GABBRO_BRICKS_STAIRS);
            event.accept(ModBlocks.CHISELED_GABBRO);
            event.accept(ModBlocks.CHISELED_GABBRO_BRICKS);


            //RIVER DELTAS
            event.accept(ModBlocks.PEBBLES_BLOCK);
            event.accept(ModBlocks.GINKO_LOG);
            event.accept(ModBlocks.STRIPPED_GINKO_LOG);
            event.accept(ModBlocks.GINKO_WOOD);
            event.accept(ModBlocks.STRIPPED_GINKO_WOOD);
            event.accept(ModBlocks.GINKO_PLANKS);
            event.accept(ModBlocks.GINKO_LEAVES);
            event.accept(ModBlocks.GINKO_SAPLING);


            //LEGACY OF THE PHARAOH
            event.accept(ModBlocks.DATE_LOG);
            event.accept(ModBlocks.STRIPPED_DATE_LOG);
            event.accept(ModBlocks.DATE_WOOD);
            event.accept(ModBlocks.STRIPPED_DATE_WOOD);
            event.accept(ModBlocks.DATE_PLANKS);
            event.accept(ModBlocks.DATE_LEAVES);
            event.accept(ModBlocks.DATE_SAPLING);
            event.accept(ModBlocks.DATE_STAIRS);
            event.accept(ModBlocks.DATE_SLAB);
            event.accept(ModBlocks.DATE_DOOR);
            event.accept(ModBlocks.DATE_TRAPDOOR);
            event.accept(ModBlocks.DATE_BUTTON);
            event.accept(ModBlocks.DATE_PRESSURE_PLATE);
            event.accept(ModBlocks.DATE_FENCE);
            event.accept(ModBlocks.DATE_FENCE_GATE);



        }
    }
    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }
    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {
            EntityRenderers.register(ModEntities.SCARAB.get(), ScarabRenderer::new);
            EntityRenderers.register(ModEntities.DUNE_CAT.get(), DuneCatRenderer::new);
            EntityRenderers.register(ModEntities.MUMMY.get(), MummyRenderer::new);
            EntityRenderers.register(ModEntities.GOLDEN_SPEAR.get(), GoldenSpearEntityRenderer::new);
            // Some client setup code
            LOGGER.info("HELLO FROM CLIENT SETUP");
            LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
        }
    }
}