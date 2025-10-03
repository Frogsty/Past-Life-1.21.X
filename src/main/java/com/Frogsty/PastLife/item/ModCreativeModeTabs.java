package com.Frogsty.PastLife.item;

import com.Frogsty.PastLife.PastLife;
import com.Frogsty.PastLife.block.ModBlocks;
import com.Frogsty.PastLife.entity.ModEntities;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.EventBus;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, PastLife.MOD_ID);




    public static final RegistryObject<CreativeModeTab> UNDEAD_PYRAMID_TAB = CREATIVE_MODE_TABS.register("undead_pyramid_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.SCARAB_GEM.get()))
                    .title(Component.translatable("creativetab.pastlife.undead_pyramid"))
                    .displayItems((itemDisplayParameters, output)-> {

                        output.accept(ModItems.SCARAB_SPAWN_EGG.get());
                        output.accept(ModItems.MUMMY_SPAWN_EGG.get());
                        output.accept(ModItems.GOLDEN_MOON.get());
                        output.accept(ModItems.GOLDEN_SICKLE.get());
                        output.accept(ModItems.GOLDEN_KHOPESH.get());
                        output.accept(ModItems.GOLDEN_SPEAR.get());
                        output.accept(ModItems.ANCIENT_AXE.get());
                        output.accept(ModItems.DUNE_STAFF.get());
                        output.accept(ModItems.CHRONICLE_OF_THE_PAST.get());
                        output.accept(ModItems.SCARAB.get());

                        output.accept(ModItems.DUNE_CAT_SPAWN_EGG.get());
                        output.accept(ModItems.MUMMY_FISH.get());

                        output.accept(ModItems.ANCIENT_BANDAGE.get());

                        output.accept(ModItems.SOUL.get());
                        output.accept(ModItems.SCARAB_GEM.get());

                        output.accept(ModBlocks.DATE_LOG.get());
                        output.accept(ModBlocks.DATE_WOOD.get());
                        output.accept(ModBlocks.STRIPPED_DATE_LOG.get());
                        output.accept(ModBlocks.STRIPPED_DATE_WOOD.get());
                        output.accept(ModBlocks.DATE_PLANKS.get());
                        output.accept(ModBlocks.DATE_STAIRS.get());
                        output.accept(ModBlocks.DATE_SLAB.get());
                        output.accept(ModBlocks.DATE_DOOR.get());
                        output.accept(ModBlocks.DATE_TRAPDOOR.get());
                        output.accept(ModBlocks.DATE_FENCE.get());
                        output.accept(ModBlocks.DATE_FENCE_GATE.get());
                        output.accept(ModBlocks.DATE_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.DATE_BUTTON.get());
                        output.accept(ModBlocks.DATE_LEAVES.get());
                        output.accept(ModBlocks.DATE_SAPLING.get());



                    }).build());
public static final RegistryObject<CreativeModeTab> VOLTFORGE_TAB = CREATIVE_MODE_TABS.register("voltforge_tab",
() -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.STEEL_INGOT.get()))
        .title(Component.translatable("creativetab.pastlife.voltforge"))
        .displayItems((itemDisplayParameters, output)-> {
            output.accept(ModItems.STEEL_INGOT.get());

            output.accept(ModBlocks.STEEL_BLOCK.get());
            output.accept(ModBlocks.CHISELED_STEEL.get());
            output.accept(ModBlocks.CUT_STEEL.get());
            output.accept(ModBlocks.STEEL_PILLAR.get());
            output.accept(ModBlocks.STEEL_GRATES.get());

            output.accept(ModBlocks.GABBRO.get());
            output.accept(ModBlocks.CHISELED_GABBRO.get());
            output.accept(ModBlocks.GABBRO_STAIRS.get());
            output.accept(ModBlocks.GABBRO_SLAB.get());
            output.accept(ModBlocks.POLISHED_GABBRO.get());
            output.accept(ModBlocks.POLISHED_GABBRO_STAIRS.get());
            output.accept(ModBlocks.POLISHED_GABBRO_SLAB.get());
            output.accept(ModBlocks.GABBRO_BRICKS.get());
            output.accept(ModBlocks.CHISELED_GABBRO_BRICKS.get());
            output.accept(ModBlocks.GABBRO_BRICKS_STAIRS.get());
            output.accept(ModBlocks.GABBRO_BRICKS_SLAB.get());

            output.accept(ModItems.BUZZ_ROD.get());






        }).build());
public static final RegistryObject<CreativeModeTab> RIVER_DELTAS_TAB = CREATIVE_MODE_TABS.register("river_deltas_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.GINKO_SAPLING.get()))
                    .title(Component.translatable("creativetab.pastlife.river_deltas"))
                    .displayItems((itemDisplayParameters, output)-> {

                        output.accept(ModItems.PEBBLES_PILE.get());
                        output.accept(ModBlocks.PEBBLES_BLOCK.get());

                        output.accept(ModBlocks.GINKO_LOG.get());
                        output.accept(ModBlocks.STRIPPED_GINKO_LOG.get());
                        output.accept(ModBlocks.GINKO_WOOD.get());
                        output.accept(ModBlocks.STRIPPED_GINKO_WOOD.get());
                        output.accept(ModBlocks.GINKO_PLANKS.get());
                        output.accept(ModBlocks.GINKO_LEAVES.get());
                        output.accept(ModBlocks.GINKO_SAPLING.get());




                    }).build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
