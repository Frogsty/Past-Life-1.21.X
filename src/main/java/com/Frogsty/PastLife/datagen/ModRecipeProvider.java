package com.Frogsty.PastLife.datagen;

import com.Frogsty.PastLife.block.ModBlocks;
import com.Frogsty.PastLife.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {

    public ModRecipeProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pRegistries) {
        super(pOutput, pRegistries);
    }

    @Override
    protected void buildRecipes(RecipeOutput pRecipeOutput) {

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.SCARAB_GEM.get())
                .pattern("ABA")
                .pattern("CDC")
                .pattern("EFE")
                .define('A',Items.PRISMARINE_SHARD)
                .define('E',Items.PRISMARINE_SHARD)
                .define('B',Items.DIAMOND)
                .define('C',Items.DIAMOND)
                .define('D',ModItems.SCARAB.get())
                .define('F',ModItems.SOUL.get())
                .unlockedBy(getHasName(ModItems.SCARAB.get()), has(ModItems.SCARAB.get())).save(pRecipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.GOLDEN_MOON.get())
                .pattern("AAA")
                .pattern("  D")
                .pattern("EEE")
                .define('A',Items.GOLD_INGOT)
                .define('E',Items.GOLD_INGOT)
                .define('D',Items.GOLD_INGOT)
                .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT)).save(pRecipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.GOLDEN_SICKLE.get())
                .pattern("   ")
                .pattern(" C ")
                .pattern(" E ")
                .define('E',Items.STICK)
                .define('C',ModItems.GOLDEN_MOON.get())
                .unlockedBy(getHasName(ModItems.GOLDEN_MOON.get()), has(ModItems.GOLDEN_MOON.get())).save(pRecipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.GOLDEN_SPEAR.get())
                .pattern("  A")
                .pattern(" C ")
                .pattern("E  ")
                .define('A',Items.GOLD_INGOT)
                .define('E',Items.STICK)
                .define('C',Items.STICK)
                .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT)).save(pRecipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.GOLDEN_KHOPESH.get())
                .pattern("A  ")
                .pattern("CC ")
                .pattern(" E ")
                .define('A',Items.GOLD_INGOT)
                .define('E',Items.STICK)
                .define('C',Items.GOLD_INGOT)
                .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT)).save(pRecipeOutput);
    }
}
