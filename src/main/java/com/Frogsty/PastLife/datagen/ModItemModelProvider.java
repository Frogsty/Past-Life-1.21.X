package com.Frogsty.PastLife.datagen;

import com.Frogsty.PastLife.PastLife;
import com.Frogsty.PastLife.block.ModBlocks;
import com.Frogsty.PastLife.item.ModItems;
import com.google.common.reflect.ClassPath;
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
        super(output, PastLife.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.CHRONICLE_OF_THE_PAST.get());
        basicItem(ModItems.GOLDEN_MOON.get());
        basicItem(ModItems.ANCIENT_BANDAGE.get());
        basicItem(ModItems.MUMMY_FISH.get());
        basicItem(ModItems.SCARAB.get());
        basicItem(ModItems.SCARAB_GEM.get());
        basicItem(ModItems.SOUL.get());
        basicItem(ModItems.GOLDEN_KHOPESH.get());
        saplingItem(ModBlocks.DATE_SAPLING);
        simpleBlockItem(ModBlocks.DATE_DOOR);
        buttonItem(ModBlocks.DATE_BUTTON, ModBlocks.DATE_PLANKS);
        fenceItem(ModBlocks.DATE_FENCE, ModBlocks.DATE_PLANKS);

        basicItem(ModItems.PEBBLES_PILE.get());
        basicItem(ModItems.STEEL_INGOT.get());
        basicItem(ModItems.BUZZ_ROD.get());

        saplingItem(ModBlocks.GINKO_SAPLING);

        withExistingParent(ModItems.SCARAB_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
        withExistingParent(ModItems.DUNE_CAT_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
        withExistingParent(ModItems.MUMMY_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));



    }
    private ItemModelBuilder saplingItem(RegistryObject<Block> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(PastLife.MOD_ID,"block/" + item.getId().getPath()));
    }
    private ItemModelBuilder simpleBlockItem(RegistryObject<? extends Block> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(PastLife.MOD_ID,"item/" + item.getId().getPath()));


    }
    public void buttonItem(RegistryObject<? extends Block> block, RegistryObject<Block> baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/button_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(PastLife.MOD_ID,
                        "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }

    public void fenceItem(RegistryObject<? extends Block> block, RegistryObject<Block> baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/fence_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(PastLife.MOD_ID,
                        "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }
}
