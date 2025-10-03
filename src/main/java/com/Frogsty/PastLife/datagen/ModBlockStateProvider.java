package com.Frogsty.PastLife.datagen;

import com.Frogsty.PastLife.PastLife;
import com.Frogsty.PastLife.block.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.*;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.resources.ResourceLocation;



public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, PastLife.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        logBlock(ModBlocks.DATE_LOG.get());
        axisBlock(ModBlocks.DATE_WOOD.get(), blockTexture(ModBlocks.DATE_LOG.get()), blockTexture(ModBlocks.DATE_LOG.get()));
        logBlock(ModBlocks.STRIPPED_DATE_LOG.get());
        axisBlock(ModBlocks.STRIPPED_DATE_WOOD.get(), blockTexture(ModBlocks.STRIPPED_DATE_LOG.get()), blockTexture(ModBlocks.STRIPPED_GINKO_LOG.get()));
        blockItem(ModBlocks.DATE_LOG);
        blockItem(ModBlocks.STRIPPED_DATE_LOG);
        blockItem(ModBlocks.DATE_WOOD);
        blockItem(ModBlocks.STRIPPED_DATE_WOOD);
        blockWithItem(ModBlocks.DATE_PLANKS);
        leavesBlock(ModBlocks.DATE_LEAVES);
        saplingBlock(ModBlocks.DATE_SAPLING);
        stairsBlock(ModBlocks.DATE_STAIRS.get(), blockTexture(ModBlocks.DATE_PLANKS.get()));
        blockItem(ModBlocks.DATE_STAIRS);
        slabBlock(ModBlocks.DATE_SLAB.get(), blockTexture(ModBlocks.DATE_PLANKS.get()), blockTexture(ModBlocks.DATE_PLANKS.get()));
        blockItem(ModBlocks.DATE_SLAB);
        doorBlockWithRenderType(ModBlocks.DATE_DOOR.get(), modLoc("block/date_palm_door_lower"), modLoc("block/date_palm_door_upper"), "cutout");
        trapdoorBlockWithRenderType(ModBlocks.DATE_TRAPDOOR.get(), modLoc("block/date_palm_trapdoor"),true, "cutout");
        blockItem(ModBlocks.DATE_TRAPDOOR, "_bottom");
        buttonBlock(ModBlocks.DATE_BUTTON.get(), blockTexture(ModBlocks.DATE_PLANKS.get()));
        pressurePlateBlock(ModBlocks.DATE_PRESSURE_PLATE.get(), blockTexture(ModBlocks.DATE_PLANKS.get()));
        blockItem(ModBlocks.DATE_PRESSURE_PLATE);
        fenceBlock(ModBlocks.DATE_FENCE.get(), blockTexture(ModBlocks.DATE_PLANKS.get()));
        fenceGateBlock(ModBlocks.DATE_FENCE_GATE.get(), blockTexture(ModBlocks.DATE_PLANKS.get()));
        blockItem(ModBlocks.DATE_FENCE_GATE);




      blockWithItem(ModBlocks.PEBBLES_BLOCK);



      simpleBlockWithItem(ModBlocks.GABBRO.get(), models().cubeAll(blockTexture(ModBlocks.GABBRO.get()).getPath(),
                blockTexture(ModBlocks.GABBRO.get())));
      blockWithItem(ModBlocks.POLISHED_GABBRO);
      blockWithItem(ModBlocks.GABBRO_BRICKS);
      stairsBlock(ModBlocks.GABBRO_STAIRS.get(), blockTexture(ModBlocks.GABBRO.get()));
      stairsBlock(ModBlocks.POLISHED_GABBRO_STAIRS.get(), blockTexture(ModBlocks.POLISHED_GABBRO.get()));
      stairsBlock(ModBlocks.GABBRO_BRICKS_STAIRS.get(), blockTexture(ModBlocks.GABBRO_BRICKS.get()));
      blockItem(ModBlocks.GABBRO_STAIRS);
      blockItem(ModBlocks.POLISHED_GABBRO_STAIRS);
      blockItem(ModBlocks.GABBRO_BRICKS_STAIRS);
      slabBlock(ModBlocks.GABBRO_SLAB.get(), blockTexture(ModBlocks.GABBRO.get()), blockTexture(ModBlocks.GABBRO.get()));
      slabBlock(ModBlocks.POLISHED_GABBRO_SLAB.get(), blockTexture(ModBlocks.POLISHED_GABBRO.get()), blockTexture(ModBlocks.POLISHED_GABBRO.get()));
      slabBlock(ModBlocks.GABBRO_BRICKS_SLAB.get(), blockTexture(ModBlocks.GABBRO_BRICKS.get()), blockTexture(ModBlocks.GABBRO_BRICKS.get()));
      blockItem(ModBlocks.GABBRO_SLAB);
      blockItem(ModBlocks.POLISHED_GABBRO_SLAB);
      blockItem(ModBlocks.GABBRO_BRICKS_SLAB);
      blockWithItem(ModBlocks.STEEL_BLOCK);
      blockWithItem(ModBlocks.CHISELED_STEEL);
      simpleBlockWithItem(ModBlocks.STEEL_GRATES.get(), models().cubeAll(blockTexture(ModBlocks.STEEL_GRATES.get()).getPath(),
                blockTexture(ModBlocks.STEEL_GRATES.get())).renderType("cutout"));
      stairsBlock(ModBlocks.STEEL_STAIRS.get(), blockTexture(ModBlocks.CUT_STEEL.get()));
      slabBlock(ModBlocks.STEEL_SLAB.get(), blockTexture(ModBlocks.CUT_STEEL.get()), blockTexture(ModBlocks.CUT_STEEL.get()));
      doorBlockWithRenderType(ModBlocks.STEEL_DOOR.get(), modLoc("block/door_bottom"), modLoc("block/door_up"),"cutout");
      trapdoorBlockWithRenderType(ModBlocks.STEEL_TRAPDOOR.get(), modLoc("block/trapdoor"), true, "cutout");
      blockItem(ModBlocks.STEEL_STAIRS);
      blockItem(ModBlocks.STEEL_SLAB);
      blockItem(ModBlocks.STEEL_TRAPDOOR, "bottom");
      simpleBlockWithItem(ModBlocks.TEMPERES_GLASS.get(), models().cubeAll(blockTexture(ModBlocks.TEMPERES_GLASS.get()).getPath(),
                blockTexture(ModBlocks.TEMPERES_GLASS.get())).renderType("cutout"));
      axisBlock(ModBlocks.STEEL_PILLAR.get(), blockTexture(ModBlocks.STEEL_PILLAR.get()), blockTexture(ModBlocks.CHISELED_STEEL.get()));



      logBlock(ModBlocks.GINKO_LOG.get());
      axisBlock(ModBlocks.GINKO_WOOD.get(), blockTexture(ModBlocks.GINKO_LOG.get()), blockTexture(ModBlocks.GINKO_LOG.get()));
      logBlock(ModBlocks.STRIPPED_GINKO_LOG.get());
      axisBlock(ModBlocks.STRIPPED_GINKO_WOOD.get(), blockTexture(ModBlocks.STRIPPED_GINKO_LOG.get()), blockTexture(ModBlocks.STRIPPED_GINKO_LOG.get()));
      blockItem(ModBlocks.GINKO_LOG);
      blockItem(ModBlocks.STRIPPED_GINKO_LOG);
      blockItem(ModBlocks.GINKO_WOOD);
      blockItem(ModBlocks.STRIPPED_GINKO_WOOD);
      blockWithItem(ModBlocks.GINKO_PLANKS);
      leavesBlock(ModBlocks.GINKO_LEAVES);
      saplingBlock(ModBlocks.GINKO_SAPLING);



    }
    private void saplingBlock(RegistryObject<Block> blockRegistryObject){
        simpleBlock(blockRegistryObject.get(),
                models().cross(ForgeRegistries.BLOCKS.getKey(blockRegistryObject.get()).getPath(), blockTexture(blockRegistryObject.get())).renderType("cutout"));
    }
    private void leavesBlock(RegistryObject<Block> blockRegistryObject){
        simpleBlockWithItem(blockRegistryObject.get(),
                models().singleTexture(ForgeRegistries.BLOCKS.getKey(blockRegistryObject.get()).getPath(), ResourceLocation.parse("minecraft:block/leaves"),
                "all", blockTexture(blockRegistryObject.get())).renderType("cutout"));
    }

    private void blockWithItem(RegistryObject<Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }

    private void blockItem(RegistryObject<? extends Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));

    }
    private void blockItem(RegistryObject<? extends Block> blockRegistryObject, String appendix) {
        simpleBlockItem(blockRegistryObject.get(), new ModelFile.UncheckedModelFile("pastlife:block/" +
                ForgeRegistries.BLOCKS.getKey(blockRegistryObject.get()).getPath() + appendix));
    }


}
