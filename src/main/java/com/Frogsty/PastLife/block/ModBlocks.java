package com.Frogsty.PastLife.block;

import com.Frogsty.PastLife.PastLife;
import com.Frogsty.PastLife.block.custom.ModFlammableRotatedPillarBlock;
import com.Frogsty.PastLife.datagen.ModBlockStateProvider;
import com.Frogsty.PastLife.item.ModItems;
import com.Frogsty.PastLife.worldgen.tree.ModTreeGrowers;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.common.PlantType;
import net.minecraftforge.common.Tags;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> Blocks =
            DeferredRegister.create(ForgeRegistries.BLOCKS, PastLife.MOD_ID);



    public static final RegistryObject<Block> PEBBLES_BLOCK = registerBlock("pebbles_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(3f).requiresCorrectToolForDrops()));



    public static final RegistryObject<Block> GABBRO = registerBlock("gabbro",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(5f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final RegistryObject<Block> POLISHED_GABBRO = registerBlock("polished_gabbro",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(5f).requiresCorrectToolForDrops().sound(SoundType.POLISHED_DEEPSLATE)));
    public static final RegistryObject<Block> GABBRO_BRICKS = registerBlock("gabbro_bricks",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(5f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_BRICKS)));
    public static final RegistryObject<Block> CHISELED_GABBRO = registerBlock("chiseled_gabbro",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(5f)
                    .requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> CHISELED_GABBRO_BRICKS = registerBlock("chiseled_gabbro_bricks",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(5f)
                    .requiresCorrectToolForDrops()));
    public static final RegistryObject<SlabBlock> GABBRO_SLAB = registerBlock("gabbro_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(5f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final RegistryObject<SlabBlock> POLISHED_GABBRO_SLAB = registerBlock("polished_gabbro_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(5f).requiresCorrectToolForDrops().sound(SoundType.POLISHED_DEEPSLATE)));
    public static final RegistryObject<SlabBlock> GABBRO_BRICKS_SLAB = registerBlock("gabbro_bricks_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(5f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_BRICKS)));
    public static final RegistryObject<Block> CHISELED_GABBRO_SLAB = registerBlock("chiseled_gabbro_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(5f).requiresCorrectToolForDrops().sound(SoundType.POLISHED_DEEPSLATE)));
    public static final RegistryObject<StairBlock> GABBRO_STAIRS = registerBlock("gabbro_stairs",
            () -> new StairBlock(ModBlocks.GABBRO.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(10f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final RegistryObject<StairBlock> POLISHED_GABBRO_STAIRS = registerBlock("polished_gabbro_stairs",
            () -> new StairBlock(ModBlocks.POLISHED_GABBRO.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(10f).requiresCorrectToolForDrops().sound(SoundType.POLISHED_DEEPSLATE)));
    public static final RegistryObject<StairBlock> GABBRO_BRICKS_STAIRS = registerBlock("gabbro_bricks_stairs",
            () -> new StairBlock(ModBlocks.GABBRO_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(10f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final RegistryObject<Block> STEEL_BLOCK = registerBlock("steel_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(10f).requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final RegistryObject<Block> CUT_STEEL = registerBlock("steel_dec",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(10f). requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final RegistryObject<Block> STEEL_GRATES = registerBlock("steel_grates",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.COPPER_GRATE)
                    .strength(10f).requiresCorrectToolForDrops().sound(SoundType.COPPER_GRATE).noOcclusion()));
    public static final RegistryObject<Block> CHISELED_STEEL = registerBlock("chiseled_steel",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(10f).requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final RegistryObject<TintedGlassBlock> TEMPERES_GLASS = registerBlock("temperes_glass",
            () -> new TintedGlassBlock(BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.TINTED_GLASS)));
    public static final RegistryObject<RotatedPillarBlock> STEEL_PILLAR = registerBlock("cut_steel",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.of()
                    .strength(10f).requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final RegistryObject<StairBlock> STEEL_STAIRS = registerBlock("steel_stairs",
            () -> new StairBlock(ModBlocks.CUT_STEEL.get().defaultBlockState(),
    BlockBehaviour.Properties.of().strength(10f).requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final RegistryObject<SlabBlock> STEEL_SLAB = registerBlock("steel_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(10f).requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final RegistryObject<DoorBlock> STEEL_DOOR = registerBlock("steel_door",
            () -> new DoorBlock(BlockSetType.IRON,  BlockBehaviour.Properties.of().strength(10f).requiresCorrectToolForDrops().sound(SoundType.COPPER).noOcclusion()));
    public static final RegistryObject<TrapDoorBlock> STEEL_TRAPDOOR = registerBlock("steel_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.IRON,  BlockBehaviour.Properties.of().strength(10f).requiresCorrectToolForDrops().sound(SoundType.COPPER).noOcclusion()));
    public static final RegistryObject<RotatedPillarBlock> DATE_LOG = registerBlock("date_log",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_LOG)));
    public static final RegistryObject<RotatedPillarBlock> DATE_WOOD = registerBlock("date_wood",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_WOOD)));
    public static final RegistryObject<RotatedPillarBlock> STRIPPED_DATE_LOG = registerBlock("stripped_date_log",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.STRIPPED_OAK_LOG)));
    public static final RegistryObject<RotatedPillarBlock> STRIPPED_DATE_WOOD = registerBlock("stripped_date_wood",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.STRIPPED_OAK_WOOD)));
    public static final RegistryObject<Block> DATE_PLANKS = registerBlock("date_planks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_PLANKS)) {
                @Override
                public boolean isFertile(BlockState state, BlockGetter level, BlockPos pos) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 20;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 5;
                }
            });

    public static final RegistryObject<Block> DATE_LEAVES = registerBlock("date_leaves",
            () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_LEAVES)) {
                @Override
                public boolean isFertile(BlockState state, BlockGetter level, BlockPos pos) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 60;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 30;
                }

            });
    public static final RegistryObject<Block> DATE_SAPLING = registerBlock("date_sapling",
            () -> new SaplingBlock(ModTreeGrowers.DATE_PALM, BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_SAPLING)));
    public static final RegistryObject<TrapDoorBlock> DATE_TRAPDOOR = registerBlock("date_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.OAK,  BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_TRAPDOOR)));
    public static final RegistryObject<DoorBlock> DATE_DOOR = registerBlock("date_door",
            () -> new DoorBlock(BlockSetType.OAK,  BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_DOOR)));
    public static final RegistryObject<StairBlock> DATE_STAIRS = registerBlock("date_stairs",
            () -> new StairBlock(ModBlocks.DATE_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_STAIRS)));
    public static final RegistryObject<SlabBlock> DATE_SLAB = registerBlock("date_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_SLAB)));
    public static final RegistryObject<PressurePlateBlock> DATE_PRESSURE_PLATE = registerBlock("date_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_PRESSURE_PLATE)));
    public static final RegistryObject<ButtonBlock> DATE_BUTTON = registerBlock("date_button",
            () -> new ButtonBlock(BlockSetType.OAK,30, BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_BUTTON)));
    public static final RegistryObject<FenceBlock> DATE_FENCE = registerBlock("date_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_FENCE)));
    public static final RegistryObject<FenceGateBlock> DATE_FENCE_GATE = registerBlock("date_fence_gate",
            () -> new FenceGateBlock(WoodType.OAK, BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_FENCE_GATE)));





    public static final RegistryObject<RotatedPillarBlock> GINKO_LOG = registerBlock("ginko_log",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_LOG)));
    public static final RegistryObject<RotatedPillarBlock> GINKO_WOOD = registerBlock("ginko_wood",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_WOOD)));
    public static final RegistryObject<RotatedPillarBlock> STRIPPED_GINKO_LOG = registerBlock("stripped_ginko_log",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.STRIPPED_OAK_LOG)));
    public static final RegistryObject<RotatedPillarBlock> STRIPPED_GINKO_WOOD = registerBlock("stripped_ginko_wood",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.STRIPPED_OAK_WOOD)));



    public static final RegistryObject<Block> GINKO_PLANKS = registerBlock("ginko_planks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_PLANKS)) {
                @Override
                public boolean isFertile(BlockState state, BlockGetter level, BlockPos pos) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 20;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 5;
                }
                });

    public static final RegistryObject<Block> GINKO_LEAVES = registerBlock("ginko_leaves",
            () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_LEAVES)) {
                @Override
                public boolean isFertile(BlockState state, BlockGetter level, BlockPos pos) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 60;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 30;
                }

            });
    public static final RegistryObject<Block> GINKO_SAPLING = registerBlock("ginko_sapling",
            () -> new SaplingBlock(ModTreeGrowers.GINKO, BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_SAPLING)));



    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = Blocks.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        Blocks.register(eventBus);
    }


}