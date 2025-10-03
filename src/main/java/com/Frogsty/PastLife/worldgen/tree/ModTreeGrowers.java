package com.Frogsty.PastLife.worldgen.tree;

import com.Frogsty.PastLife.PastLife;
import com.Frogsty.PastLife.worldgen.ModConfiguratedFeatures;
import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class ModTreeGrowers {
    public static final TreeGrower GINKO = new TreeGrower(PastLife.MOD_ID + ":ginko",
            Optional.empty(), Optional.of(ModConfiguratedFeatures.GINKO_KEY), Optional.empty());
    public static final TreeGrower DATE_PALM = new TreeGrower(PastLife.MOD_ID + ":date",
            Optional.empty(), Optional.of(ModConfiguratedFeatures.DATE_KEY), Optional.empty());
}
