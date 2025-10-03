package com.Frogsty.PastLife.datagen;

import com.Frogsty.PastLife.PastLife;
import com.Frogsty.PastLife.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> completableFuture,
                              CompletableFuture<TagLookup<Block>> lookupCompletableFuture, @Nullable ExistingFileHelper existingFileHelper) {
        super(packOutput, completableFuture, lookupCompletableFuture, PastLife.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        tag(ItemTags.LOGS_THAT_BURN)
                .add(ModBlocks.DATE_LOG.get().asItem())
                .add(ModBlocks.DATE_WOOD.get().asItem())
                .add(ModBlocks.STRIPPED_DATE_LOG.get().asItem())
                .add(ModBlocks.STRIPPED_DATE_WOOD.get().asItem());
        tag(ItemTags.PLANKS)
                .add(ModBlocks.DATE_PLANKS.get().asItem());
    }
}
