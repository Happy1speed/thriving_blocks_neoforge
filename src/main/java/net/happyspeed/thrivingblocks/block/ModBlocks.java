package net.happyspeed.thrivingblocks.block;

import net.happyspeed.thrivingblocks.ThrivingBlocksMod;
import net.happyspeed.thrivingblocks.block.custom.*;
import net.happyspeed.thrivingblocks.sounds.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;


import static net.happyspeed.thrivingblocks.ThrivingBlocksMod.MODID;
import static net.minecraft.world.level.block.Blocks.*;

public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);


    private static boolean never(BlockState state, BlockGetter blockGetter, BlockPos pos) {
        return false;
    }

    private static boolean always(BlockState state, BlockGetter blockGetter, BlockPos pos) {
        return true;
    }

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, MODID);


    public static final DeferredBlock<Block> FULL_GRASS_BLOCK = BLOCKS.register("full_grass_block", name -> new SimpleFullGrassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredItem<BlockItem> FULL_GRASS_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("full_grass_block", FULL_GRASS_BLOCK);

    public static final DeferredBlock<Block> COBBLED_SANDSTONE = BLOCKS.registerSimpleBlock("cobbled_sandstone", BlockBehaviour.Properties.ofFullCopy(Blocks.SANDSTONE));
    public static final DeferredItem<BlockItem> COBBLED_SANDSTONE_ITEM = ITEMS.registerSimpleBlockItem("cobbled_sandstone", COBBLED_SANDSTONE);

    public static final DeferredBlock<Block> COBBLED_RED_SANDSTONE = BLOCKS.registerSimpleBlock("cobbled_red_sandstone", BlockBehaviour.Properties.ofFullCopy(Blocks.RED_SANDSTONE));
    public static final DeferredItem<BlockItem> COBBLED_RED_SANDSTONE_ITEM = ITEMS.registerSimpleBlockItem("cobbled_red_sandstone", COBBLED_RED_SANDSTONE);

    public static final DeferredBlock<Block> FULL_PODZOL_BLOCK = BLOCKS.registerSimpleBlock("full_podzol_block",BlockBehaviour.Properties.ofFullCopy(Blocks.PODZOL));
    public static final DeferredItem<BlockItem> FULL_PODZOL_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("full_podzol_block", FULL_PODZOL_BLOCK);

    public static final DeferredBlock<Block> OLD_OAK_LEAVES = BLOCKS.register("old_oak_leaves",
            name -> new LeavesBlock(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)
            ));
    public static final DeferredItem<BlockItem> OLD_OAK_LEAVES_ITEM = ITEMS.registerSimpleBlockItem("old_oak_leaves", OLD_OAK_LEAVES);

    public static final DeferredBlock<Block> FLOWERING_JUNGLE_LEAVES = BLOCKS.register("flowering_jungle_leaves",
            name -> new NoFastGraphicsLeaves(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_LEAVES)
            ));
    public static final DeferredItem<BlockItem> FLOWERING_JUNGLE_LEAVES_ITEM = ITEMS.registerSimpleBlockItem("flowering_jungle_leaves", FLOWERING_JUNGLE_LEAVES);

    public static final DeferredBlock<Block> GRASSY_MOSS_BLOCK = BLOCKS.register("grassy_moss",name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MOSS_BLOCK).randomTicks(), MOSS_BLOCK.defaultBlockState()));
    public static final DeferredItem<BlockItem> GRASSY_MOSS_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_moss", GRASSY_MOSS_BLOCK);

    public static final DeferredBlock<Block> GRASSY_STONE_BLOCK = BLOCKS.register("grassy_stone", name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(STONE).sound(ModSounds.GRASSY_STONE_SOUND_TYPE).randomTicks(), STONE.defaultBlockState()));
    public static final DeferredItem<BlockItem> GRASSY_STONE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_stone", GRASSY_STONE_BLOCK);

    public static final DeferredBlock<Block> GRASSY_GRANITE_BLOCK = BLOCKS.register("grassy_granite", name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(STONE).sound(ModSounds.GRASSY_STONE_SOUND_TYPE).randomTicks(), GRANITE.defaultBlockState()));
    public static final DeferredItem<BlockItem> GRASSY_GRANITE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_granite", GRASSY_GRANITE_BLOCK);

    public static final DeferredBlock<Block> GRASSY_ANDESITE_BLOCK = BLOCKS.register("grassy_andesite", name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(STONE).sound(ModSounds.GRASSY_STONE_SOUND_TYPE).randomTicks(), ANDESITE.defaultBlockState()));
    public static final DeferredItem<BlockItem> GRASSY_ANDESITE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_andesite", GRASSY_ANDESITE_BLOCK);

    public static final DeferredBlock<Block> GRASSY_DIORITE_BLOCK = BLOCKS.register("grassy_diorite", name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(STONE).sound(ModSounds.GRASSY_STONE_SOUND_TYPE).randomTicks(), DIORITE.defaultBlockState()));
    public static final DeferredItem<BlockItem> GRASSY_DIORITE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_diorite", GRASSY_DIORITE_BLOCK);

    public static final DeferredBlock<Block> GRASSY_DEEPSLATE_BLOCK = BLOCKS.register("grassy_deepslate", name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(DEEPSLATE).sound(ModSounds.GRASSY_DEEPSLATE_SOUND_TYPE).randomTicks(), DEEPSLATE.defaultBlockState()));
    public static final DeferredItem<BlockItem> GRASSY_DEEPSLATE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_deepslate", GRASSY_DEEPSLATE_BLOCK);

    public static final DeferredBlock<Block> GRASSY_CLAY_BLOCK = BLOCKS.register("grassy_clay", name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(CLAY).sound(ModSounds.GRASSY_CLAY_SOUND_TYPE).randomTicks(), CLAY.defaultBlockState()));
    public static final DeferredItem<BlockItem> GRASSY_CLAY_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_clay", GRASSY_CLAY_BLOCK);

    public static final DeferredBlock<Block> GRASSY_COARSE_DIRT_BLOCK = BLOCKS.register("grassy_coarse_dirt", name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(COARSE_DIRT).sound(ModSounds.GRASSY_CLAY_SOUND_TYPE).randomTicks(), COARSE_DIRT.defaultBlockState()));
    public static final DeferredItem<BlockItem> GRASSY_COARSE_DIRT_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_coarse_dirt", GRASSY_COARSE_DIRT_BLOCK);

    public static final DeferredBlock<Block> GRASSY_MUD_BLOCK = BLOCKS.register("grassy_mud", name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(MUD).sound(ModSounds.GRASSY_MUD_SOUND_TYPE).randomTicks(), MUD.defaultBlockState()));
    public static final DeferredItem<BlockItem> GRASSY_MUD_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_mud", GRASSY_MUD_BLOCK);

    public static final DeferredBlock<Block> SAND_PATH_BLOCK = BLOCKS.register("sand_path",
            name -> new CustomPathBlock(
                    BlockBehaviour.Properties.ofFullCopy(SAND), SAND
            ));
    public static final DeferredItem<BlockItem> SAND_PATH_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("sand_path", SAND_PATH_BLOCK);


    public static final DeferredBlock<Block> GRAVEL_PATH_BLOCK = BLOCKS.register("gravel_path",
            name -> new CustomPathBlock(
                    BlockBehaviour.Properties.ofFullCopy(GRAVEL), GRAVEL
            ));
    public static final DeferredItem<BlockItem> GRAVEL_PATH_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("gravel_path", GRAVEL_PATH_BLOCK);

    public static final DeferredBlock<Block> RED_SAND_PATH_BLOCK = BLOCKS.register("red_sand_path",
            name -> new CustomPathBlock(
                    BlockBehaviour.Properties.ofFullCopy(RED_SAND), RED_SAND
            ));
    public static final DeferredItem<BlockItem> RED_SAND_PATH_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("red_sand_path", RED_SAND_PATH_BLOCK);

    public static final DeferredBlock<Block> MUD_PATH_BLOCK = BLOCKS.register("mud_path",
            name -> new CustomPathBlock(
                    BlockBehaviour.Properties.ofFullCopy(MUD), MUD
            ));
    public static final DeferredItem<BlockItem> MUD_PATH_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("mud_path", MUD_PATH_BLOCK);

    public static final DeferredBlock<Block> CLAY_PATH_BLOCK = BLOCKS.register("clay_path",
            name -> new CustomPathBlock(
                    BlockBehaviour.Properties.ofFullCopy(CLAY), CLAY
            ));
    public static final DeferredItem<BlockItem> CLAY_PATH_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("clay_path", CLAY_PATH_BLOCK);

    public static final DeferredBlock<Block> SHORT_DIRT_BLOCK = BLOCKS.register("short_dirt_block",
            name -> new ShortDirtBlock(
                    BlockBehaviour.Properties.ofFullCopy(DIRT), DIRT
            ));
    public static final DeferredItem<BlockItem> SHORT_DIRT_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("short_dirt_block", SHORT_DIRT_BLOCK);

    public static final DeferredBlock<Block> SHORT_GRASS_BLOCK = BLOCKS.register("short_grass_block",
            name -> new ShortDirtBlock(
                    BlockBehaviour.Properties.ofFullCopy(DIRT), DIRT
            ));
    public static final DeferredItem<BlockItem> SHORT_GRASS_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("short_grass_block", SHORT_GRASS_BLOCK);

    public static final DeferredBlock<Block> STONE_PATH_BLOCK = BLOCKS.register("stone_path_block",
            name -> new StonePathBlock(
                    BlockBehaviour.Properties.ofFullCopy(STONE), STONE
            ));
    public static final DeferredItem<BlockItem> STONE_PATH_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("stone_path_block", STONE_PATH_BLOCK);

    public static final DeferredBlock<Block> SMOOTH_SAND_BLOCK = BLOCKS.register("smooth_sand",
            name -> new ColoredFallingBlock(
                    new ColorRGBA(14406560),
                    BlockBehaviour.Properties.ofFullCopy(SAND)
            ));
    public static final DeferredItem<BlockItem> SMOOTH_SAND_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("smooth_sand", SMOOTH_SAND_BLOCK);

    public static final DeferredBlock<Block> SMOOTH_RED_SAND_BLOCK = BLOCKS.register("smooth_red_sand",
            name -> new ColoredFallingBlock(
                    new ColorRGBA(14406560),
                    BlockBehaviour.Properties.ofFullCopy(RED_SAND)
            ));
    public static final DeferredItem<BlockItem> SMOOTH_RED_SAND_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("smooth_red_sand", SMOOTH_RED_SAND_BLOCK);

    public static final DeferredBlock<Block> GRASSY_MOSSY_COBBLESTONE_BLOCK = BLOCKS.register("grassy_mossy_cobblestone", name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(MOSSY_COBBLESTONE).sound(ModSounds.GRASSY_STONE_SOUND_TYPE).randomTicks(), MOSSY_COBBLESTONE.defaultBlockState()));
    public static final DeferredItem<BlockItem> GRASSY_MOSSY_COBBLESTONE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_mossy_cobblestone", GRASSY_MOSSY_COBBLESTONE_BLOCK);

    public static final DeferredBlock<Block> GRASSY_COBBLESTONE_BLOCK = BLOCKS.register("grassy_cobblestone", name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(COBBLESTONE).sound(ModSounds.GRASSY_STONE_SOUND_TYPE).randomTicks(), COBBLESTONE.defaultBlockState()));
    public static final DeferredItem<BlockItem> GRASSY_COBBLESTONE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_cobblestone", GRASSY_COBBLESTONE_BLOCK);


    public static final DeferredBlock<Block> GRASS_CARPET_BLOCK = BLOCKS.register("grass_carpet",
            name -> new GrassCarpetBlock(
                    BlockBehaviour.Properties.ofFullCopy(DIRT).sound(SoundType.MOSS).replaceable().instabreak()
            ));
    public static final DeferredItem<BlockItem> GRASS_CARPET_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grass_carpet", GRASS_CARPET_BLOCK);

    public static final DeferredBlock<Block> FLAT_MOSS_CARPET_BLOCK = BLOCKS.register("flat_moss_carpet",
            name -> new FlatMossCarpetBlock(
                    BlockBehaviour.Properties.ofFullCopy(DIRT).sound(SoundType.MOSS).replaceable().instabreak()
            ));
    public static final DeferredItem<BlockItem> FLAT_MOSS_CARPET_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("flat_moss_carpet", FLAT_MOSS_CARPET_BLOCK);

    public static final DeferredBlock<Block> COARSE_SAND = BLOCKS.register("coarse_sand",
            name -> new ColoredFallingBlock(
                    new ColorRGBA(14406560),
                    BlockBehaviour.Properties.ofFullCopy(SAND).sound(SoundType.GRAVEL)
            ));
    public static final DeferredItem<BlockItem> COARSE_SAND_ITEM = ITEMS.registerSimpleBlockItem("coarse_sand", COARSE_SAND);

    public static final DeferredBlock<Block> ROUGH_OBSIDIAN = BLOCKS.registerSimpleBlock("rough_obsidian", BlockBehaviour.Properties.ofFullCopy(OBSIDIAN));
    public static final DeferredItem<BlockItem> ROUGH_OBSIDIAN_ITEM = ITEMS.registerSimpleBlockItem("rough_obsidian", ROUGH_OBSIDIAN);

    public static final DeferredBlock<Block> OLD_GLOWSTONE_BLOCK = BLOCKS.registerSimpleBlock("old_glowstone_block", BlockBehaviour.Properties.ofFullCopy(GLOWSTONE));
    public static final DeferredItem<BlockItem> OLD_GLOWSTONE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("old_glowstone_block", OLD_GLOWSTONE_BLOCK);

    public static final DeferredBlock<Block> ANCIENT_EMERALD_BLOCK = BLOCKS.registerSimpleBlock("ancient_emerald_block", BlockBehaviour.Properties.ofFullCopy(EMERALD_BLOCK));
    public static final DeferredItem<BlockItem> ANCIENT_EMERALD_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("ancient_emerald_block", ANCIENT_EMERALD_BLOCK);

    public static final DeferredBlock<Block> STONE_PATH_STAIRS = BLOCKS.register("stone_path_stairs",
            name -> new PathStairsBlock(
                    STONE_STAIRS.defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(STONE_STAIRS).dynamicShape()
            ));
    public static final DeferredItem<BlockItem> STONE_PATH_STAIRS_ITEM = ITEMS.registerSimpleBlockItem("stone_path_stairs", STONE_PATH_STAIRS);

    public static final DeferredBlock<Block> OLD_GROWTH_FERN = BLOCKS.register("old_growth_fern",
            name -> new OldGrowthFernBlock(
                    BlockBehaviour.Properties.ofFullCopy(FERN).replaceable().noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)
            ));
    public static final DeferredItem<BlockItem> OLD_GROWTH_FERN_ITEM = ITEMS.registerSimpleBlockItem("old_growth_fern", OLD_GROWTH_FERN);

    public static final DeferredBlock<Block> POTTED_OLD_GROWTH_FERN = BLOCKS.register("potted_old_growth_fern",
            name -> new FlowerPotBlock(OLD_GROWTH_FERN.get(), BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));



    public static final DeferredBlock<Block> OLD_GROWTH_GRASS = BLOCKS.register("old_growth_grass",
            name -> new OldGrowthFernBlock(
                    BlockBehaviour.Properties.ofFullCopy(SHORT_GRASS).replaceable().noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)
            ));

    public static final DeferredItem<BlockItem> OLD_GROWTH_GRASS_ITEM = ITEMS.registerSimpleBlockItem("old_growth_grass", OLD_GROWTH_GRASS);

    public static final DeferredBlock<Block> POTTED_OLD_GROWTH_GRASS = BLOCKS.register("potted_old_growth_grass",
            name -> new FlowerPotBlock(OLD_GROWTH_GRASS.get(), BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> TINY_SHARP_GRASS = BLOCKS.register("tiny_sharp_grass",
            name -> new SmallerGrassBlock(
                    BlockBehaviour.Properties.ofFullCopy(SHORT_GRASS).replaceable().noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)
            ));
    public static final DeferredItem<BlockItem> TINY_SHARP_GRASS_ITEM = ITEMS.registerSimpleBlockItem("tiny_sharp_grass", TINY_SHARP_GRASS);

    public static final DeferredBlock<Block> POTTED_TINY_SHARP_GRASS = BLOCKS.register("potted_tiny_sharp_grass",
            name -> new FlowerPotBlock(TINY_SHARP_GRASS.get(), BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> SMALL_SHARP_GRASS = BLOCKS.register("small_sharp_grass",
            name -> new SmallerGrassBlock(
                    BlockBehaviour.Properties.ofFullCopy(SHORT_GRASS).replaceable().noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)
            ));
    public static final DeferredItem<BlockItem> SMALL_SHARP_GRASS_ITEM = ITEMS.registerSimpleBlockItem("small_sharp_grass", SMALL_SHARP_GRASS);

    public static final DeferredBlock<Block> POTTED_SMALL_SHARP_GRASS = BLOCKS.register("potted_small_sharp_grass",
            name -> new FlowerPotBlock(SMALL_SHARP_GRASS.get(), BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> DYNAMIC_MOSSY_COBBLESTONE_BLOCK = BLOCKS.registerSimpleBlock("dynamic_mossy_cobblestone_block", BlockBehaviour.Properties.ofFullCopy(STONE));
    public static final DeferredItem<BlockItem> DYNAMIC_MOSSY_COBBLESTONE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("dynamic_mossy_cobblestone_block", DYNAMIC_MOSSY_COBBLESTONE_BLOCK);

    public static final DeferredBlock<Block> DYNAMIC_MOSSY_STONE_BRICKS_BLOCK = BLOCKS.registerSimpleBlock("dynamic_mossy_stone_bricks_block", BlockBehaviour.Properties.ofFullCopy(STONE_BRICKS));
    public static final DeferredItem<BlockItem> DYNAMIC_MOSSY_STONE_BRICKS_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("dynamic_mossy_stone_bricks_block", DYNAMIC_MOSSY_STONE_BRICKS_BLOCK);

    public static final DeferredBlock<Block> CRACKED_MOSSY_STONE_BRICKS_BLOCK = BLOCKS.registerSimpleBlock("cracked_mossy_stone_bricks_block", BlockBehaviour.Properties.ofFullCopy(CRACKED_STONE_BRICKS));
    public static final DeferredItem<BlockItem> CRACKED_MOSSY_STONE_BRICKS_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("cracked_mossy_stone_bricks_block", CRACKED_MOSSY_STONE_BRICKS_BLOCK);

    public static final DeferredBlock<Block> DYNAMIC_CRACKED_MOSSY_STONE_BRICKS_BLOCK = BLOCKS.registerSimpleBlock("dynamic_cracked_mossy_stone_bricks_block", BlockBehaviour.Properties.ofFullCopy(CRACKED_STONE_BRICKS));
    public static final DeferredItem<BlockItem> DYNAMIC_CRACKED_MOSSY_STONE_BRICKS_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("dynamic_cracked_mossy_stone_bricks_block", DYNAMIC_CRACKED_MOSSY_STONE_BRICKS_BLOCK);


    public static final DeferredBlock<Block> RED_DIMENSIONAL_STONE_BLOCK = BLOCKS.registerSimpleBlock("red_dimensional_stone_block", BlockBehaviour.Properties.ofFullCopy(AMETHYST_BLOCK));
    public static final DeferredItem<BlockItem> RED_DIMENSIONAL_STONE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("red_dimensional_stone_block", RED_DIMENSIONAL_STONE_BLOCK);

    public static final DeferredBlock<Block> BLUE_DIMENSIONAL_STONE_BLOCK = BLOCKS.registerSimpleBlock("blue_dimensional_stone_block", BlockBehaviour.Properties.ofFullCopy(AMETHYST_BLOCK));
    public static final DeferredItem<BlockItem> BLUE_DIMENSIONAL_STONE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("blue_dimensional_stone_block", BLUE_DIMENSIONAL_STONE_BLOCK);

    public static final DeferredBlock<Block> AZURE_DIMENSIONAL_STONE_BLOCK = BLOCKS.registerSimpleBlock("azure_dimensional_stone_block", BlockBehaviour.Properties.ofFullCopy(AMETHYST_BLOCK));
    public static final DeferredItem<BlockItem> AZURE_DIMENSIONAL_STONE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("azure_dimensional_stone_block", AZURE_DIMENSIONAL_STONE_BLOCK);

    public static final Supplier<Block> GOLDEN_BUTTON = BLOCKS.register("golden_button", () ->
            new ButtonBlock(BlockSetType.GOLD, 2, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.GOLD)
                    .strength(0.5F)
                    .sound(SoundType.METAL)
                    .noCollission()
                    .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final DeferredItem<BlockItem> GOLDEN_BUTTON_ITEM = ITEMS.registerSimpleBlockItem("golden_button", GOLDEN_BUTTON);

    public static final DeferredBlock<Block> MESSY_BRICKS_BLOCK = BLOCKS.registerSimpleBlock("messy_bricks_block", BlockBehaviour.Properties.ofFullCopy(BRICKS));
    public static final DeferredItem<BlockItem> MESSY_BRICKS_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("messy_bricks_block", MESSY_BRICKS_BLOCK);

    public static final DeferredBlock<Block> NATURAL_STONE_BLOCK = BLOCKS.registerSimpleBlock("natural_stone_block", BlockBehaviour.Properties.ofFullCopy(STONE));
    public static final DeferredItem<BlockItem> NATURAL_STONE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("natural_stone_block", NATURAL_STONE_BLOCK);

    public static final DeferredBlock<Block> NATURAL_ANDESITE_BLOCK = BLOCKS.registerSimpleBlock("natural_andesite_block", BlockBehaviour.Properties.ofFullCopy(ANDESITE));
    public static final DeferredItem<BlockItem> NATURAL_ANDESITE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("natural_andesite_block", NATURAL_ANDESITE_BLOCK);

    public static final DeferredBlock<Block> NATURAL_GRANITE_BLOCK = BLOCKS.registerSimpleBlock("natural_granite_block", BlockBehaviour.Properties.ofFullCopy(GRANITE));
    public static final DeferredItem<BlockItem> NATURAL_GRANITE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("natural_granite_block", NATURAL_GRANITE_BLOCK);

    public static final DeferredBlock<Block> NATURAL_DIORITE_BLOCK = BLOCKS.registerSimpleBlock("natural_diorite_block", BlockBehaviour.Properties.ofFullCopy(DIORITE));
    public static final DeferredItem<BlockItem> NATURAL_DIORITE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("natural_diorite_block", NATURAL_DIORITE_BLOCK);

    public static final DeferredBlock<Block> CRUSHED_BASALT_BLOCK = BLOCKS.registerSimpleBlock("crushed_basalt", BlockBehaviour.Properties.ofFullCopy(BASALT));
    public static final DeferredItem<BlockItem> CRUSHED_BASALT_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("crushed_basalt", CRUSHED_BASALT_BLOCK);

    public static final DeferredBlock<Block> CRUSHED_DEEPSLATE_BLOCK = BLOCKS.registerSimpleBlock("crushed_deepslate", BlockBehaviour.Properties.ofFullCopy(DEEPSLATE));
    public static final DeferredItem<BlockItem> CRUSHED_DEEPSLATE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("crushed_deepslate", CRUSHED_DEEPSLATE_BLOCK);

    public static final DeferredBlock<Block> CRACKED_STONE_BLOCK = BLOCKS.registerSimpleBlock("cracked_stone", BlockBehaviour.Properties.ofFullCopy(STONE));
    public static final DeferredItem<BlockItem> CRACKED_STONE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("cracked_stone", CRACKED_STONE_BLOCK);

    public static final DeferredBlock<Block> MAGMA_STONE_BLOCK = BLOCKS.register("magma_stone",
            name -> new MagmaBlock(
                    BlockBehaviour.Properties.ofFullCopy(STONE)
            ));
    public static final DeferredItem<BlockItem> MAGMA_STONE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("magma_stone", MAGMA_STONE_BLOCK);

    public static final DeferredBlock<Block> MAGMA_BLACKSTONE_BLOCK = BLOCKS.register("magma_blackstone",
            name -> new MagmaBlock(
                    BlockBehaviour.Properties.ofFullCopy(BLACKSTONE)
            ));
    public static final DeferredItem<BlockItem> MAGMA_BLACKSTONE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("magma_blackstone", MAGMA_BLACKSTONE_BLOCK);

    public static final DeferredBlock<Block> CRACKED_MOSSY_STONE_BRICKS_STAIRS = BLOCKS.register("cracked_mossy_stone_bricks_stairs",
            name -> new StairBlock(
                    CRACKED_MOSSY_STONE_BRICKS_BLOCK.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(CRACKED_MOSSY_STONE_BRICKS_BLOCK.get())
            ));
    public static final DeferredItem<BlockItem> CRACKED_MOSSY_STONE_BRICKS_STAIRS_ITEM = ITEMS.registerSimpleBlockItem("cracked_mossy_stone_bricks_stairs", CRACKED_MOSSY_STONE_BRICKS_STAIRS);

    public static final DeferredBlock<Block> CRACKED_MOSSY_STONE_BRICKS_SLAB = BLOCKS.register("cracked_mossy_stone_bricks_slab",
            name -> new SlabBlock(
                    BlockBehaviour.Properties.ofFullCopy(CRACKED_MOSSY_STONE_BRICKS_BLOCK.get())
            ));
    public static final DeferredItem<BlockItem> CRACKED_MOSSY_STONE_BRICKS_SLAB_ITEM = ITEMS.registerSimpleBlockItem("cracked_mossy_stone_bricks_slab", CRACKED_MOSSY_STONE_BRICKS_SLAB);

    public static final DeferredBlock<Block> CRACKED_MOSSY_STONE_BRICKS_WALL = BLOCKS.register("cracked_mossy_stone_bricks_wall",
            name -> new WallBlock(
                    BlockBehaviour.Properties.ofFullCopy(CRACKED_MOSSY_STONE_BRICKS_BLOCK.get())
            ));
    public static final DeferredItem<BlockItem> CRACKED_MOSSY_STONE_BRICKS_WALL_ITEM = ITEMS.registerSimpleBlockItem("cracked_mossy_stone_bricks_wall", CRACKED_MOSSY_STONE_BRICKS_WALL);


    public static final DeferredBlock<Block> MOSS_GRASS_BLOCK = BLOCKS.register("moss_grass_block", name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(GRASS_BLOCK).randomTicks(), DIRT.defaultBlockState()));
    public static final DeferredItem<BlockItem> MOSS_GRASS_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("moss_grass_block", MOSS_GRASS_BLOCK);

    public static final DeferredBlock<Block> ALERT_BLOCK = BLOCKS.register("alert_block", () -> new AlertBlock(BlockBehaviour.Properties.ofFullCopy(NOTE_BLOCK)));


    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AlertBlockEntity>> ALERT_BLOCK_ENTITY =
            BLOCK_ENTITY_TYPES.register("alert_block_entity",
                    () -> BlockEntityType.Builder.of(AlertBlockEntity::new, ALERT_BLOCK.get()).build(null));

    public static final DeferredItem<BlockItem> ALERT_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("alert_block", ALERT_BLOCK);

    public static final DeferredBlock<Block> AMBIENT_CLOCK_BLOCK = BLOCKS.register("ambient_clock_block", () -> new AmbientClockBlock(BlockBehaviour.Properties.ofFullCopy(OAK_PLANKS)));


    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AmbientClockBlockEntity>> AMBIENT_CLOCK_BLOCK_ENTITY =
            BLOCK_ENTITY_TYPES.register("ambient_clock_block_entity",
                    () -> BlockEntityType.Builder.of(AmbientClockBlockEntity::new, AMBIENT_CLOCK_BLOCK.get()).build(null));

    public static final DeferredItem<BlockItem> AMBIENT_CLOCK_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("ambient_clock_block", AMBIENT_CLOCK_BLOCK);


    public static final DeferredBlock<Block> DIRECTIONAL_DEEPSLATE_TILES = BLOCKS.register("directional_deepslate_tiles",
            name -> new GlazedTerracottaBlock(
                    BlockBehaviour.Properties.ofFullCopy(DEEPSLATE_TILES)
            ));
    public static final DeferredItem<BlockItem> DIRECTIONAL_DEEPSLATE_TILES_ITEM = ITEMS.registerSimpleBlockItem("directional_deepslate_tiles", DIRECTIONAL_DEEPSLATE_TILES);

    public static final DeferredBlock<Block> CRACKED_DIRECTIONAL_DEEPSLATE_TILES = BLOCKS.register("cracked_directional_deepslate_tiles",
            name -> new GlazedTerracottaBlock(
                    BlockBehaviour.Properties.ofFullCopy(DEEPSLATE_TILES)
            ));
    public static final DeferredItem<BlockItem> CRACKED_DIRECTIONAL_DEEPSLATE_TILES_ITEM = ITEMS.registerSimpleBlockItem("cracked_directional_deepslate_tiles", CRACKED_DIRECTIONAL_DEEPSLATE_TILES);

    public static final DeferredBlock<Block> DIRECTIONAL_BRICKS = BLOCKS.register("directional_bricks",
            name -> new GlazedTerracottaBlock(
                    BlockBehaviour.Properties.ofFullCopy(BRICKS)
            ));
    public static final DeferredItem<BlockItem> DIRECTIONAL_BRICKS_ITEM = ITEMS.registerSimpleBlockItem("directional_bricks", DIRECTIONAL_BRICKS);

    public static final DeferredBlock<Block> DIRECTIONAL_QUARTZ_BRICKS = BLOCKS.register("directional_quartz_bricks",
            name -> new GlazedTerracottaBlock(
                    BlockBehaviour.Properties.ofFullCopy(QUARTZ_BRICKS)
            ));
    public static final DeferredItem<BlockItem> DIRECTIONAL_QUARTZ_BRICKS_ITEM = ITEMS.registerSimpleBlockItem("directional_quartz_bricks", DIRECTIONAL_QUARTZ_BRICKS);

    public static final DeferredBlock<Block> DRIPLEAF_PAD = BLOCKS.register("dripleaf_pad",
            name -> new DripleafPadBlock(
                    BlockBehaviour.Properties.ofFullCopy(LILY_PAD)
            ));
    public static final DeferredItem<BlockItem> DRIPLEAF_PAD_ITEM = ITEMS.registerSimpleBlockItem("dripleaf_pad", DRIPLEAF_PAD);

    public static final DeferredBlock<Block> NEAT_FERN = BLOCKS.register("neat_fern",
            name -> new OldGrowthFernBlock(
                    BlockBehaviour.Properties.ofFullCopy(FERN).replaceable().noCollission().instabreak().sound(SoundType.GRASS).ignitedByLava().pushReaction(PushReaction.DESTROY).offsetType(BlockBehaviour.OffsetType.NONE)
            ));
    public static final DeferredItem<BlockItem> NEAT_FERN_ITEM = ITEMS.registerSimpleBlockItem("neat_fern", NEAT_FERN);

    public static final DeferredBlock<Block> NEAT_LARGE_FERN = BLOCKS.register("neat_large_fern",
            name -> new DoublePlantBlock(
                    BlockBehaviour.Properties.ofFullCopy(FERN).replaceable().noCollission().instabreak().sound(SoundType.GRASS).ignitedByLava().pushReaction(PushReaction.DESTROY).offsetType(BlockBehaviour.OffsetType.NONE)
            ));
    public static final DeferredItem<BlockItem> NEAT_LARGE_FERN_ITEM = ITEMS.registerSimpleBlockItem("neat_large_fern", NEAT_LARGE_FERN);

    public static final DeferredBlock<Block> NEAT_OLD_GROWTH_FERN = BLOCKS.register("neat_old_growth_fern",
            name -> new OldGrowthFernBlock(
                    BlockBehaviour.Properties.ofFullCopy(FERN).replaceable().noCollission().instabreak().sound(SoundType.GRASS).ignitedByLava().pushReaction(PushReaction.DESTROY).offsetType(BlockBehaviour.OffsetType.NONE)
            ));
    public static final DeferredItem<BlockItem> NEAT_OLD_GROWTH_FERN_ITEM = ITEMS.registerSimpleBlockItem("neat_old_growth_fern", NEAT_OLD_GROWTH_FERN);

    public static final DeferredBlock<Block> CHIPPED_STONE = BLOCKS.registerSimpleBlock("chipped_stone", BlockBehaviour.Properties.ofFullCopy(COBBLESTONE));
    public static final DeferredItem<BlockItem> CHIPPED_STONE_ITEM = ITEMS.registerSimpleBlockItem("chipped_stone", CHIPPED_STONE);

    public static final DeferredBlock<Block> CREEPER_GOLD_BLOCK = BLOCKS.register("creeper_gold_block",
            name -> new GlazedTerracottaBlock(
                    BlockBehaviour.Properties.ofFullCopy(GOLD_BLOCK)
            ));
    public static final DeferredItem<BlockItem> CREEPER_GOLD_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("creeper_gold_block", CREEPER_GOLD_BLOCK);

    public static final DeferredBlock<Block> PURPUR_JOINT = BLOCKS.registerSimpleBlock("purpur_joint", BlockBehaviour.Properties.ofFullCopy(PURPUR_BLOCK));
    public static final DeferredItem<BlockItem> PURPUR_JOINT_ITEM = ITEMS.registerSimpleBlockItem("purpur_joint", PURPUR_JOINT);

    public static final DeferredBlock<Block> AZALEA_DROOP_BLOCK = BLOCKS.register("azalea_droop",
            name -> new AzaleaDroopBlock(
                    BlockBehaviour.Properties.ofFullCopy(AZALEA)
            ));
    public static final DeferredItem<BlockItem> AZALEA_DROOP_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("azalea_droop", AZALEA_DROOP_BLOCK);

    public static final DeferredBlock<Block> FLOWERING_AZALEA_DROOP_BLOCK = BLOCKS.register("flowering_azalea_droop",
            name -> new AzaleaDroopBlock(
                    BlockBehaviour.Properties.ofFullCopy(AZALEA)
            ));
    public static final DeferredItem<BlockItem> FLOWERING_AZALEA_DROOP_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("flowering_azalea_droop", FLOWERING_AZALEA_DROOP_BLOCK);

    public static final DeferredBlock<Block> AZALEA_BUSH_BLOCK = BLOCKS.registerSimpleBlock("azalea_bush_block", BlockBehaviour.Properties.ofFullCopy(AZALEA));
    public static final DeferredItem<BlockItem> AZALEA_BUSH_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("azalea_bush_block", AZALEA_BUSH_BLOCK);

    public static final DeferredBlock<Block> FLOWERING_AZALEA_BUSH_BLOCK = BLOCKS.registerSimpleBlock("flowering_azalea_bush_block", BlockBehaviour.Properties.ofFullCopy(AZALEA));
    public static final DeferredItem<BlockItem> FLOWERING_AZALEA_BUSH_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("flowering_azalea_bush_block", FLOWERING_AZALEA_BUSH_BLOCK);

    public static final DeferredBlock<Block> UNDERHANG_VINE = BLOCKS.register("underhang_vine",
            name -> new MultifaceVineBlock(
                    BlockBehaviour.Properties.ofFullCopy(VINE).noCollission()
            ));
    public static final DeferredItem<BlockItem> UNDERHANG_VINE_ITEM = ITEMS.registerSimpleBlockItem("underhang_vine", UNDERHANG_VINE);

    public static final DeferredBlock<Block> GLASS_LAYER = BLOCKS.register("glass_layer",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> GLASS_LAYER_ITEM = ITEMS.registerSimpleBlockItem("glass_layer", GLASS_LAYER);


    public static final DeferredBlock<Block> BLACK_GLASS_LAYER = BLOCKS.register("black_glass_layer",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> BLACK_GLASS_LAYER_ITEM = ITEMS.registerSimpleBlockItem("black_glass_layer", BLACK_GLASS_LAYER);

    public static final DeferredBlock<Block> WHITE_GLASS_LAYER = BLOCKS.register("white_glass_layer",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> WHITE_GLASS_LAYER_ITEM = ITEMS.registerSimpleBlockItem("white_glass_layer", WHITE_GLASS_LAYER);

    public static final DeferredBlock<Block> GRAY_GLASS_LAYER = BLOCKS.register("gray_glass_layer",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> GRAY_GLASS_LAYER_ITEM = ITEMS.registerSimpleBlockItem("gray_glass_layer", GRAY_GLASS_LAYER);

    public static final DeferredBlock<Block> GREEN_GLASS_LAYER = BLOCKS.register("green_glass_layer",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> GREEN_GLASS_LAYER_ITEM = ITEMS.registerSimpleBlockItem("green_glass_layer", GREEN_GLASS_LAYER);

    public static final DeferredBlock<Block> YELLOW_GLASS_LAYER = BLOCKS.register("yellow_glass_layer",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> YELLOW_GLASS_LAYER_ITEM = ITEMS.registerSimpleBlockItem("yellow_glass_layer", YELLOW_GLASS_LAYER);

    public static final DeferredBlock<Block> ORANGE_GLASS_LAYER = BLOCKS.register("orange_glass_layer",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> ORANGE_GLASS_LAYER_ITEM = ITEMS.registerSimpleBlockItem("orange_glass_layer", ORANGE_GLASS_LAYER);

    public static final DeferredBlock<Block> RED_GLASS_LAYER = BLOCKS.register("red_glass_layer",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> RED_GLASS_LAYER_ITEM = ITEMS.registerSimpleBlockItem("red_glass_layer", RED_GLASS_LAYER);

    public static final DeferredBlock<Block> BLUE_GLASS_LAYER = BLOCKS.register("blue_glass_layer",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> BLUE_GLASS_LAYER_ITEM = ITEMS.registerSimpleBlockItem("blue_glass_layer", BLUE_GLASS_LAYER);

    public static final DeferredBlock<Block> MAGENTA_GLASS_LAYER = BLOCKS.register("magenta_glass_layer",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> MAGENTA_GLASS_LAYER_ITEM = ITEMS.registerSimpleBlockItem("magenta_glass_layer", MAGENTA_GLASS_LAYER);

    public static final DeferredBlock<Block> PINK_GLASS_LAYER = BLOCKS.register("pink_glass_layer",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> PINK_GLASS_LAYER_ITEM = ITEMS.registerSimpleBlockItem("pink_glass_layer", PINK_GLASS_LAYER);

    public static final DeferredBlock<Block> PURPLE_GLASS_LAYER = BLOCKS.register("purple_glass_layer",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> PURPLE_GLASS_LAYER_ITEM = ITEMS.registerSimpleBlockItem("purple_glass_layer", PURPLE_GLASS_LAYER);

    public static final DeferredBlock<Block> BROWN_GLASS_LAYER = BLOCKS.register("brown_glass_layer",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> BROWN_GLASS_LAYER_ITEM = ITEMS.registerSimpleBlockItem("brown_glass_layer", BROWN_GLASS_LAYER);

    public static final DeferredBlock<Block> LIGHT_GRAY_GLASS_LAYER = BLOCKS.register("light_gray_glass_layer",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> LIGHT_GRAY_GLASS_LAYER_ITEM = ITEMS.registerSimpleBlockItem("light_gray_glass_layer", LIGHT_GRAY_GLASS_LAYER);

    public static final DeferredBlock<Block> LIME_GLASS_LAYER = BLOCKS.register("lime_glass_layer",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> LIME_GLASS_LAYER_ITEM = ITEMS.registerSimpleBlockItem("lime_glass_layer", LIME_GLASS_LAYER);

    public static final DeferredBlock<Block> CYAN_GLASS_LAYER = BLOCKS.register("cyan_glass_layer",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> CYAN_GLASS_LAYER_ITEM = ITEMS.registerSimpleBlockItem("cyan_glass_layer", CYAN_GLASS_LAYER);

    public static final DeferredBlock<Block> LIGHT_BLUE_GLASS_LAYER = BLOCKS.register("light_blue_glass_layer",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> LIGHT_BLUE_GLASS_LAYER_ITEM = ITEMS.registerSimpleBlockItem("light_blue_glass_layer", LIGHT_BLUE_GLASS_LAYER);

    //All clear

    public static final DeferredBlock<Block> GLASS_LAYER_CLEAR = BLOCKS.register("glass_layer_clear",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> GLASS_LAYER_CLEAR_ITEM = ITEMS.registerSimpleBlockItem("glass_layer_clear", GLASS_LAYER_CLEAR);


    public static final DeferredBlock<Block> BLACK_GLASS_LAYER_CLEAR = BLOCKS.register("black_glass_layer_clear",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> BLACK_GLASS_LAYER_CLEAR_ITEM = ITEMS.registerSimpleBlockItem("black_glass_layer_clear", BLACK_GLASS_LAYER_CLEAR);

    public static final DeferredBlock<Block> WHITE_GLASS_LAYER_CLEAR = BLOCKS.register("white_glass_layer_clear",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> WHITE_GLASS_LAYER_CLEAR_ITEM = ITEMS.registerSimpleBlockItem("white_glass_layer_clear", WHITE_GLASS_LAYER_CLEAR);

    public static final DeferredBlock<Block> GRAY_GLASS_LAYER_CLEAR = BLOCKS.register("gray_glass_layer_clear",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> GRAY_GLASS_LAYER_CLEAR_ITEM = ITEMS.registerSimpleBlockItem("gray_glass_layer_clear", GRAY_GLASS_LAYER_CLEAR);

    public static final DeferredBlock<Block> GREEN_GLASS_LAYER_CLEAR = BLOCKS.register("green_glass_layer_clear",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> GREEN_GLASS_LAYER_CLEAR_ITEM = ITEMS.registerSimpleBlockItem("green_glass_layer_clear", GREEN_GLASS_LAYER_CLEAR);

    public static final DeferredBlock<Block> YELLOW_GLASS_LAYER_CLEAR = BLOCKS.register("yellow_glass_layer_clear",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> YELLOW_GLASS_LAYER_CLEAR_ITEM = ITEMS.registerSimpleBlockItem("yellow_glass_layer_clear", YELLOW_GLASS_LAYER_CLEAR);

    public static final DeferredBlock<Block> ORANGE_GLASS_LAYER_CLEAR = BLOCKS.register("orange_glass_layer_clear",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> ORANGE_GLASS_LAYER_CLEAR_ITEM = ITEMS.registerSimpleBlockItem("orange_glass_layer_clear", ORANGE_GLASS_LAYER_CLEAR);

    public static final DeferredBlock<Block> RED_GLASS_LAYER_CLEAR = BLOCKS.register("red_glass_layer_clear",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> RED_GLASS_LAYER_CLEAR_ITEM = ITEMS.registerSimpleBlockItem("red_glass_layer_clear", RED_GLASS_LAYER_CLEAR);

    public static final DeferredBlock<Block> BLUE_GLASS_LAYER_CLEAR = BLOCKS.register("blue_glass_layer_clear",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> BLUE_GLASS_LAYER_CLEAR_ITEM = ITEMS.registerSimpleBlockItem("blue_glass_layer_clear", BLUE_GLASS_LAYER_CLEAR);

    public static final DeferredBlock<Block> MAGENTA_GLASS_LAYER_CLEAR = BLOCKS.register("magenta_glass_layer_clear",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> MAGENTA_GLASS_LAYER_CLEAR_ITEM = ITEMS.registerSimpleBlockItem("magenta_glass_layer_clear", MAGENTA_GLASS_LAYER_CLEAR);

    public static final DeferredBlock<Block> PINK_GLASS_LAYER_CLEAR = BLOCKS.register("pink_glass_layer_clear",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> PINK_GLASS_LAYER_CLEAR_ITEM = ITEMS.registerSimpleBlockItem("pink_glass_layer_clear", PINK_GLASS_LAYER_CLEAR);

    public static final DeferredBlock<Block> PURPLE_GLASS_LAYER_CLEAR = BLOCKS.register("purple_glass_layer_clear",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> PURPLE_GLASS_LAYER_CLEAR_ITEM = ITEMS.registerSimpleBlockItem("purple_glass_layer_clear", PURPLE_GLASS_LAYER_CLEAR);

    public static final DeferredBlock<Block> BROWN_GLASS_LAYER_CLEAR = BLOCKS.register("brown_glass_layer_clear",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> BROWN_GLASS_LAYER_CLEAR_ITEM = ITEMS.registerSimpleBlockItem("brown_glass_layer_clear", BROWN_GLASS_LAYER_CLEAR);

    public static final DeferredBlock<Block> LIGHT_GRAY_GLASS_LAYER_CLEAR = BLOCKS.register("light_gray_glass_layer_clear",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> LIGHT_GRAY_GLASS_LAYER_CLEAR_ITEM = ITEMS.registerSimpleBlockItem("light_gray_glass_layer_clear", LIGHT_GRAY_GLASS_LAYER_CLEAR);

    public static final DeferredBlock<Block> LIME_GLASS_LAYER_CLEAR = BLOCKS.register("lime_glass_layer_clear",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> LIME_GLASS_LAYER_CLEAR_ITEM = ITEMS.registerSimpleBlockItem("lime_glass_layer_clear", LIME_GLASS_LAYER_CLEAR);

    public static final DeferredBlock<Block> CYAN_GLASS_LAYER_CLEAR = BLOCKS.register("cyan_glass_layer_clear",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> CYAN_GLASS_LAYER_CLEAR_ITEM = ITEMS.registerSimpleBlockItem("cyan_glass_layer_clear", CYAN_GLASS_LAYER_CLEAR);

    public static final DeferredBlock<Block> LIGHT_BLUE_GLASS_LAYER_CLEAR = BLOCKS.register("light_blue_glass_layer_clear",
            name -> new GlassLayerMultifaceBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).instabreak()
            ));
    public static final DeferredItem<BlockItem> LIGHT_BLUE_GLASS_LAYER_CLEAR_ITEM = ITEMS.registerSimpleBlockItem("light_blue_glass_layer_clear", LIGHT_BLUE_GLASS_LAYER_CLEAR);


    public static final DeferredBlock<Block> CHAIN_STUB = BLOCKS.register("chain_stub",
            name -> new ChainStubBlock(
                    BlockBehaviour.Properties.ofFullCopy(CHAIN)
            ));
    public static final DeferredItem<BlockItem> CHAIN_STUB_ITEM = ITEMS.registerSimpleBlockItem("chain_stub", CHAIN_STUB);

    public static final DeferredBlock<Block> TOUGH_DIRT_BLOCK = BLOCKS.registerSimpleBlock("tough_dirt", BlockBehaviour.Properties.ofFullCopy(DIRT));
    public static final DeferredItem<BlockItem> TOUGH_DIRT_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("tough_dirt", TOUGH_DIRT_BLOCK);

    public static final DeferredBlock<Block> BEDROCK_DIAMOND_ORE = BLOCKS.registerSimpleBlock("bedrock_diamond_ore", BlockBehaviour.Properties.ofFullCopy(BEDROCK));
    public static final DeferredItem<BlockItem> BEDROCK_DIAMOND_ORE_ITEM = ITEMS.registerSimpleBlockItem("bedrock_diamond_ore", BEDROCK_DIAMOND_ORE);

    public static final DeferredBlock<Block> MANGROVE_ROOT_CLUMP = BLOCKS.register("mangrove_root_clump",
            name -> new MangroveRootsBlock(
                    BlockBehaviour.Properties.ofFullCopy(MANGROVE_ROOTS)
            ));
    public static final DeferredItem<BlockItem> MANGROVE_ROOT_CLUMP_ITEM = ITEMS.registerSimpleBlockItem("mangrove_root_clump", MANGROVE_ROOT_CLUMP);

    public static final DeferredBlock<Block> FULL_CRIMSON_NYLIUM_BLOCK = BLOCKS.registerSimpleBlock("full_crimson_nylium_block", BlockBehaviour.Properties.ofFullCopy(CRIMSON_NYLIUM));
    public static final DeferredItem<BlockItem> FULL_CRIMSON_NYLIUM_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("full_crimson_nylium_block", FULL_CRIMSON_NYLIUM_BLOCK);

    public static final DeferredBlock<Block> FULL_WARPED_NYLIUM_BLOCK = BLOCKS.registerSimpleBlock("full_warped_nylium_block", BlockBehaviour.Properties.ofFullCopy(WARPED_NYLIUM));
    public static final DeferredItem<BlockItem> FULL_WARPED_NYLIUM_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("full_warped_nylium_block", FULL_WARPED_NYLIUM_BLOCK);

    public static final DeferredBlock<Block> DIRECTIONAL_MUD_BRICKS = BLOCKS.register("directional_mud_bricks",
            name -> new GlazedTerracottaBlock(
                    BlockBehaviour.Properties.ofFullCopy(MUD_BRICKS)
            ));
    public static final DeferredItem<BlockItem> DIRECTIONAL_MUD_BRICKS_ITEM = ITEMS.registerSimpleBlockItem("directional_mud_bricks", DIRECTIONAL_MUD_BRICKS);

    public static final DeferredBlock<Block> GRASSY_PACKED_MUD_BLOCK = BLOCKS.register("grassy_packed_mud", name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(PACKED_MUD).sound(ModSounds.GRASSY_PACKED_MUD_SOUND_TYPE).randomTicks(), PACKED_MUD.defaultBlockState()));
    public static final DeferredItem<BlockItem> GRASSY_PACKED_MUD_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_packed_mud", GRASSY_PACKED_MUD_BLOCK);

    public static final DeferredBlock<Block> BUSH_FERN = BLOCKS.register("bush_fern",
            name -> new OldGrowthFernBlock(
                    BlockBehaviour.Properties.ofFullCopy(FERN).replaceable().noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).ignitedByLava().pushReaction(PushReaction.DESTROY)
            ));
    public static final DeferredItem<BlockItem> BUSH_FERN_ITEM = ITEMS.registerSimpleBlockItem("bush_fern", BUSH_FERN);

    public static final DeferredBlock<Block> POTTED_BUSH_FERN = BLOCKS.register("potted_bush_fern",
            name -> new FlowerPotBlock(BUSH_FERN.get(), BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> NEAT_BUSH_FERN = BLOCKS.register("neat_bush_fern",
            name -> new OldGrowthFernBlock(
                    BlockBehaviour.Properties.ofFullCopy(FERN).replaceable().noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).ignitedByLava().pushReaction(PushReaction.DESTROY).offsetType(BlockBehaviour.OffsetType.NONE)
            ));
    public static final DeferredItem<BlockItem> NEAT_BUSH_FERN_ITEM = ITEMS.registerSimpleBlockItem("neat_bush_fern", NEAT_BUSH_FERN);

    public static final DeferredBlock<Block> DRIPLEAF_VINE_BLOCK = BLOCKS.register("dripleaf_vine",
            name -> new DripleafVineBlock(
                    BlockBehaviour.Properties.ofFullCopy(BIG_DRIPLEAF)
            ));
    public static final DeferredItem<BlockItem> DRIPLEAF_VINE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("dripleaf_vine", DRIPLEAF_VINE_BLOCK);

    public static final DeferredBlock<Block> NEAT_SMALL_DRIPLEAF = BLOCKS.register("neat_small_dripleaf",
            name -> new SmallDripleafBlock(
                    BlockBehaviour.Properties.ofFullCopy(SMALL_DRIPLEAF).instabreak().noCollission().sound(SoundType.SMALL_DRIPLEAF).pushReaction(PushReaction.DESTROY).offsetType(BlockBehaviour.OffsetType.NONE)
            ));
    public static final DeferredItem<BlockItem> NEAT_SMALL_DRIPLEAF_ITEM = ITEMS.registerSimpleBlockItem("neat_small_dripleaf", NEAT_SMALL_DRIPLEAF);

    public static final DeferredBlock<Block> GLOWING_OBSIDIAN_BLOCK = BLOCKS.registerSimpleBlock("glowing_obsidian", BlockBehaviour.Properties.ofFullCopy(OBSIDIAN).lightLevel(level -> 5).hasPostProcess(ModBlocks::always).emissiveRendering(ModBlocks::always));
    public static final DeferredItem<BlockItem> GLOWING_OBSIDIAN_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("glowing_obsidian", GLOWING_OBSIDIAN_BLOCK);

    public static final DeferredBlock<Block> OLD_DEAD_BUSH_BLOCK = BLOCKS.register("old_dead_bush",
            name -> new DeadBushBlock(
                    BlockBehaviour.Properties.ofFullCopy(DEAD_BUSH)
            ));
    public static final DeferredItem<BlockItem> OLD_DEAD_BUSH_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("old_dead_bush", OLD_DEAD_BUSH_BLOCK);

    public static final DeferredBlock<Block> POTTED_OLD_DEAD_BUSH = BLOCKS.register("potted_old_dead_bush",
            name -> new FlowerPotBlock(OLD_DEAD_BUSH_BLOCK.get(), BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> ROUGH_STONE = BLOCKS.registerSimpleBlock("rough_stone", BlockBehaviour.Properties.ofFullCopy(STONE));
    public static final DeferredItem<BlockItem> ROUGH_STONE_ITEM = ITEMS.registerSimpleBlockItem("rough_stone", ROUGH_STONE);

    public static final DeferredBlock<Block> COARSE_GRAVEL = BLOCKS.register("coarse_gravel",
            name -> new ColoredFallingBlock(
                    new ColorRGBA(14406560),
                    BlockBehaviour.Properties.ofFullCopy(GRAVEL)
            ));
    public static final DeferredItem<BlockItem> COARSE_GRAVEL_ITEM = ITEMS.registerSimpleBlockItem("coarse_gravel", COARSE_GRAVEL);

    public static final DeferredBlock<Block> OLD_STONEBRICKS = BLOCKS.registerSimpleBlock("old_stonebricks", BlockBehaviour.Properties.ofFullCopy(STONE_BRICKS));
    public static final DeferredItem<BlockItem> OLD_STONEBRICKS_ITEM = ITEMS.registerSimpleBlockItem("old_stonebricks", OLD_STONEBRICKS);

    public static final DeferredBlock<Block> OLD_MOSSY_STONEBRICKS = BLOCKS.registerSimpleBlock("old_mossy_stonebricks", BlockBehaviour.Properties.ofFullCopy(STONE_BRICKS));
    public static final DeferredItem<BlockItem> OLD_MOSSY_STONEBRICKS_ITEM = ITEMS.registerSimpleBlockItem("old_mossy_stonebricks", OLD_MOSSY_STONEBRICKS);

    public static final DeferredBlock<Block> CRACKED_OLD_STONEBRICKS = BLOCKS.registerSimpleBlock("cracked_old_stonebricks", BlockBehaviour.Properties.ofFullCopy(STONE_BRICKS));
    public static final DeferredItem<BlockItem> CRACKED_OLD_STONEBRICKS_ITEM = ITEMS.registerSimpleBlockItem("cracked_old_stonebricks", CRACKED_OLD_STONEBRICKS);

    public static final DeferredBlock<Block> WORN_BRICKS = BLOCKS.registerSimpleBlock("worn_bricks", BlockBehaviour.Properties.ofFullCopy(BRICKS));
    public static final DeferredItem<BlockItem> WORN_BRICKS_ITEM = ITEMS.registerSimpleBlockItem("worn_bricks", WORN_BRICKS);

    public static final DeferredBlock<Block> OLD_COBBLESTONE = BLOCKS.registerSimpleBlock("old_cobblestone", BlockBehaviour.Properties.ofFullCopy(COBBLESTONE));
    public static final DeferredItem<BlockItem> OLD_COBBLESTONE_ITEM = ITEMS.registerSimpleBlockItem("old_cobblestone", OLD_COBBLESTONE);

    public static final DeferredBlock<Block> OLD_MOSSY_COBBLESTONE = BLOCKS.registerSimpleBlock("old_mossy_cobblestone", BlockBehaviour.Properties.ofFullCopy(MOSSY_COBBLESTONE));
    public static final DeferredItem<BlockItem> OLD_MOSSY_COBBLESTONE_ITEM = ITEMS.registerSimpleBlockItem("old_mossy_cobblestone", OLD_MOSSY_COBBLESTONE);

    public static final DeferredBlock<Block> ANCIENT_COBBLESTONE = BLOCKS.registerSimpleBlock("ancient_cobblestone", BlockBehaviour.Properties.ofFullCopy(COBBLESTONE));
    public static final DeferredItem<BlockItem> ANCIENT_COBBLESTONE_ITEM = ITEMS.registerSimpleBlockItem("ancient_cobblestone", ANCIENT_COBBLESTONE);

    public static final DeferredBlock<Block> GRASSY_SAND_BLOCK = BLOCKS.register("grassy_sand",
            name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(SAND).sound(ModSounds.GRASSY_SAND_SOUND_TYPE).randomTicks(), SAND.defaultBlockState())
            );
    public static final DeferredItem<BlockItem> GRASSY_SAND_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_sand", GRASSY_SAND_BLOCK);

    public static final DeferredBlock<Block> GRASSY_SANDSTONE_BLOCK = BLOCKS.register("grassy_sandstone", name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(SANDSTONE).sound(ModSounds.GRASSY_STONE_SOUND_TYPE).randomTicks(), SANDSTONE.defaultBlockState()));
    public static final DeferredItem<BlockItem> GRASSY_SANDSTONE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_sandstone", GRASSY_SANDSTONE_BLOCK);


    public static final DeferredBlock<Block> GRASSY_RED_SAND_BLOCK = BLOCKS.register("grassy_red_sand",
            name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(RED_SAND).sound(ModSounds.GRASSY_SAND_SOUND_TYPE).randomTicks(), RED_SAND.defaultBlockState())
            );
    public static final DeferredItem<BlockItem> GRASSY_RED_SAND_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_red_sand", GRASSY_RED_SAND_BLOCK);

    public static final DeferredBlock<Block> GRASSY_RED_SANDSTONE_BLOCK = BLOCKS.register("grassy_red_sandstone", name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(RED_SANDSTONE).sound(ModSounds.GRASSY_STONE_SOUND_TYPE).randomTicks(), RED_SANDSTONE.defaultBlockState()));
    public static final DeferredItem<BlockItem> GRASSY_RED_SANDSTONE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_red_sandstone", GRASSY_RED_SANDSTONE_BLOCK);

    public static final DeferredBlock<Block> GRASSY_OLD_COBBLESTONE_BLOCK = BLOCKS.register("grassy_old_cobblestone", name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(COBBLESTONE).sound(ModSounds.GRASSY_STONE_SOUND_TYPE).randomTicks(), OLD_COBBLESTONE.get().defaultBlockState()));
    public static final DeferredItem<BlockItem> GRASSY_OLD_COBBLESTONE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_old_cobblestone", GRASSY_OLD_COBBLESTONE_BLOCK);

    public static final DeferredBlock<Block> ANCIENT_SOUL_SAND_BLOCK = BLOCKS.register("ancient_soul_sand",
            name -> new SoulSandBlock(
                    BlockBehaviour.Properties.ofFullCopy(SOUL_SAND)
            ));
    public static final DeferredItem<BlockItem> ANCIENT_SOUL_SAND_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("ancient_soul_sand", ANCIENT_SOUL_SAND_BLOCK);

    public static final DeferredBlock<Block> DEGRADED_NETHERRACK_BLOCK = BLOCKS.registerSimpleBlock("degraded_netherrack", BlockBehaviour.Properties.ofFullCopy(NETHERRACK));
    public static final DeferredItem<BlockItem> DEGRADED_NETHERRACK_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("degraded_netherrack", DEGRADED_NETHERRACK_BLOCK);

    public static final DeferredBlock<Block> LIGHTLY_WEATHERED_ANCIENT_COBBLESTONE_BLOCK = BLOCKS.registerSimpleBlock("lightly_weathered_ancient_cobblestone", BlockBehaviour.Properties.ofFullCopy(COBBLESTONE));
    public static final DeferredItem<BlockItem> LIGHTLY_WEATHERED_ANCIENT_COBBLESTONE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("lightly_weathered_ancient_cobblestone", LIGHTLY_WEATHERED_ANCIENT_COBBLESTONE_BLOCK);

    public static final DeferredBlock<Block> BAMBOO_VINES_BLOCK = BLOCKS.register("bamboo_vines",
            name -> new MultifaceVineBlock(
                    BlockBehaviour.Properties.ofFullCopy(VINE).instabreak().pushReaction(PushReaction.DESTROY)
            ));
    public static final DeferredItem<BlockItem> BAMBOO_VINES_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("bamboo_vines", BAMBOO_VINES_BLOCK);

    public static final DeferredBlock<Block> MOSS_VINES_BLOCK = BLOCKS.register("moss_vines",
            name -> new MultifaceVineBlock(
                    BlockBehaviour.Properties.ofFullCopy(VINE).instabreak().pushReaction(PushReaction.DESTROY)
            ));
    public static final DeferredItem<BlockItem> MOSS_VINES_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("moss_vines", MOSS_VINES_BLOCK);

    public static final DeferredBlock<Block> DYNAMIC_MOSS_VINES_BLOCK = BLOCKS.register("dynamic_moss_vines",
            name -> new MultifaceVineBlock(
                    BlockBehaviour.Properties.ofFullCopy(VINE).instabreak().pushReaction(PushReaction.DESTROY)
            ));
    public static final DeferredItem<BlockItem> DYNAMIC_MOSS_VINES_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("dynamic_moss_vines", DYNAMIC_MOSS_VINES_BLOCK);

    public static final DeferredBlock<Block> SHORT_SMALL_DRIPLEAF = BLOCKS.register("short_small_dripleaf",
            name -> new ShortSmallDripleafBlock(
                    BlockBehaviour.Properties.ofFullCopy(SMALL_DRIPLEAF).instabreak().pushReaction(PushReaction.DESTROY).noCollission().offsetType(BlockBehaviour.OffsetType.XYZ)
            ));
    public static final DeferredItem<BlockItem> SHORT_SMALL_DRIPLEAF_ITEM = ITEMS.registerSimpleBlockItem("short_small_dripleaf", SHORT_SMALL_DRIPLEAF);

    public static final DeferredBlock<Block> POTTED_SHORT_SMALL_DRIPLEAF = BLOCKS.register("potted_short_small_dripleaf",
            name -> new FlowerPotBlock(SHORT_SMALL_DRIPLEAF.get(), BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> NEAT_SHORT_SMALL_DRIPLEAF = BLOCKS.register("neat_short_small_dripleaf",
            name -> new ShortSmallDripleafBlock(
                    BlockBehaviour.Properties.ofFullCopy(SMALL_DRIPLEAF).instabreak().pushReaction(PushReaction.DESTROY).noCollission().offsetType(BlockBehaviour.OffsetType.NONE)
            ));
    public static final DeferredItem<BlockItem> NEAT_SHORT_SMALL_DRIPLEAF_ITEM = ITEMS.registerSimpleBlockItem("neat_short_small_dripleaf", NEAT_SHORT_SMALL_DRIPLEAF);

    public static final DeferredBlock<Block> OLD_JUNGLE_LEAVES = BLOCKS.register("old_jungle_leaves",
            name -> new LeavesBlock(
                    BlockBehaviour.Properties.ofFullCopy(JUNGLE_LEAVES)
            ));
    public static final DeferredItem<BlockItem> OLD_JUNGLE_LEAVES_ITEM = ITEMS.registerSimpleBlockItem("old_jungle_leaves", OLD_JUNGLE_LEAVES);

    public static final DeferredBlock<Block> OLD_SPRUCE_LEAVES = BLOCKS.register("old_spruce_leaves",
            name -> new LeavesBlock(
                    BlockBehaviour.Properties.ofFullCopy(JUNGLE_LEAVES)
            ));
    public static final DeferredItem<BlockItem> OLD_SPRUCE_LEAVES_ITEM = ITEMS.registerSimpleBlockItem("old_spruce_leaves", OLD_SPRUCE_LEAVES);

    public static final DeferredBlock<Block> RUSTIC_REDSTONE_LAMP = BLOCKS.register("rustic_redstone_lamp",
            name -> new RedstoneLampBlock(
                    BlockBehaviour.Properties.ofFullCopy(REDSTONE_LAMP)
            ));
    public static final DeferredItem<BlockItem> RUSTIC_REDSTONE_LAMP_ITEM = ITEMS.registerSimpleBlockItem("rustic_redstone_lamp", RUSTIC_REDSTONE_LAMP);

    public static final DeferredBlock<Block> GRASSY_SOUL_SAND_BLOCK = BLOCKS.register("grassy_soul_sand", name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(SOUL_SOIL).sound(ModSounds.GRASSY_SOUL_SAND_SOUND_TYPE).randomTicks(), SOUL_SAND.defaultBlockState()));
    public static final DeferredItem<BlockItem> GRASSY_SOUL_SAND_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_soul_sand", GRASSY_SOUL_SAND_BLOCK);

    public static final DeferredBlock<Block> GRASSY_SOUL_SOIL_BLOCK = BLOCKS.register("grassy_soul_soil", name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(SOUL_SOIL).sound(ModSounds.GRASSY_SOUL_SAND_SOUND_TYPE).randomTicks(), SOUL_SOIL.defaultBlockState()));
    public static final DeferredItem<BlockItem> GRASSY_SOUL_SOIL_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_soul_soil", GRASSY_SOUL_SOIL_BLOCK);

    public static final DeferredBlock<Block> GRASSY_BEDROCK_BLOCK = BLOCKS.register("grassy_bedrock", name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(BEDROCK).sound(ModSounds.GRASSY_STONE_SOUND_TYPE).randomTicks(), BEDROCK.defaultBlockState()));
    public static final DeferredItem<BlockItem> GRASSY_BEDROCK_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_bedrock", GRASSY_BEDROCK_BLOCK);

    public static final DeferredBlock<Block> FULL_DIRT_PATH_BLOCK = BLOCKS.registerSimpleBlock("full_dirt_path", BlockBehaviour.Properties.ofFullCopy(GRASS_BLOCK));
    public static final DeferredItem<BlockItem> FULL_DIRT_PATH_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("full_dirt_path", FULL_DIRT_PATH_BLOCK);

    public static final DeferredBlock<Block> MUDDY_DEAD_BUSH_BLOCK = BLOCKS.register("muddy_dead_bush",
            name -> new DeadBushBlock(
                    BlockBehaviour.Properties.ofFullCopy(DEAD_BUSH)
            ));
    public static final DeferredItem<BlockItem> MUDDY_DEAD_BUSH_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("muddy_dead_bush", MUDDY_DEAD_BUSH_BLOCK);

    public static final DeferredBlock<Block> POTTED_MUDDY_DEAD_BUSH = BLOCKS.register("potted_muddy_dead_bush",
            name -> new FlowerPotBlock(MUDDY_DEAD_BUSH_BLOCK.get(), BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> DEAD_DRIPLEAF_VINE_BLOCK = BLOCKS.register("dead_dripleaf_vine",
            name -> new DripleafVineBlock(
                    BlockBehaviour.Properties.ofFullCopy(BIG_DRIPLEAF).sound(SoundType.SMALL_DRIPLEAF).noCollission()
            ));
    public static final DeferredItem<BlockItem> DEAD_DRIPLEAF_VINE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("dead_dripleaf_vine", DEAD_DRIPLEAF_VINE_BLOCK);

    public static final DeferredBlock<Block> MUDDY_DRIPLEAF_VINE_BLOCK = BLOCKS.register("muddy_dripleaf_vine",
            name -> new DripleafVineBlock(
                    BlockBehaviour.Properties.ofFullCopy(BIG_DRIPLEAF).sound(SoundType.SMALL_DRIPLEAF).noCollission()
            ));
    public static final DeferredItem<BlockItem> MUDDY_DRIPLEAF_VINE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("muddy_dripleaf_vine", MUDDY_DRIPLEAF_VINE_BLOCK);


    public static final DeferredBlock<Block> AZALEA_DROOP_VINES_BLOCK = BLOCKS.register("azalea_droop_vines",
            name -> new VineBlock(
                    BlockBehaviour.Properties.ofFullCopy(AZALEA).noCollission().pushReaction(PushReaction.DESTROY)
            ));
    public static final DeferredItem<BlockItem> AZALEA_DROOP_VINES_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("azalea_droop_vines", AZALEA_DROOP_VINES_BLOCK);

    public static final DeferredBlock<Block> FLOWERING_AZALEA_DROOP_VINES_BLOCK = BLOCKS.register("flowering_azalea_droop_vines",
            name -> new VineBlock(
                    BlockBehaviour.Properties.ofFullCopy(AZALEA).noCollission().pushReaction(PushReaction.DESTROY)
            ));
    public static final DeferredItem<BlockItem> FLOWERING_AZALEA_DROOP_VINES_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("flowering_azalea_droop_vines", FLOWERING_AZALEA_DROOP_VINES_BLOCK);

    public static final DeferredBlock<Block> DYNAMIC_FLAT_MOSS_CARPET_BLOCK = BLOCKS.register("dynamic_flat_moss_carpet",
            name -> new FlatMossCarpetBlock(
                    BlockBehaviour.Properties.ofFullCopy(DIRT).replaceable().instabreak().sound(SoundType.MOSS)
            ));
    public static final DeferredItem<BlockItem> DYNAMIC_FLAT_MOSS_CARPET_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("dynamic_flat_moss_carpet", DYNAMIC_FLAT_MOSS_CARPET_BLOCK);

    public static final DeferredBlock<Block> DYNAMIC_MOSS_GRASS_BLOCK = BLOCKS.registerSimpleBlock("dynamic_moss_grass_block", BlockBehaviour.Properties.ofFullCopy(GRASS_BLOCK));
    public static final DeferredItem<BlockItem> DYNAMIC_MOSS_GRASS_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("dynamic_moss_grass_block", DYNAMIC_MOSS_GRASS_BLOCK);

    public static final DeferredBlock<Block> SMOOTH_STONE_STAIRS_BLOCK = BLOCKS.register("smooth_stone_stairs",
            name -> new StairBlock(
                    SMOOTH_STONE.defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(SMOOTH_STONE)
            ));
    public static final DeferredItem<BlockItem> SMOOTH_STONE_STAIRS_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("smooth_stone_stairs", SMOOTH_STONE_STAIRS_BLOCK);

    public static final DeferredBlock<Block> SMALL_DRIPLEAF_VINE_BLOCK = BLOCKS.register("small_dripleaf_vine",
            name -> new SmallDripleafVineBlock(
                    BlockBehaviour.Properties.ofFullCopy(BIG_DRIPLEAF).noCollission().sound(SoundType.SMALL_DRIPLEAF)
            ));
    public static final DeferredItem<BlockItem> SMALL_DRIPLEAF_VINE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("small_dripleaf_vine", SMALL_DRIPLEAF_VINE_BLOCK);

    public static final DeferredBlock<Block> CRYSTALLINE_AMETHYST_BLOCK = BLOCKS.register("crystalline_amethyst_block",
            name -> new TransparentBlock(
                    BlockBehaviour.Properties.ofFullCopy(GLASS).sound(SoundType.AMETHYST)
            ));
    public static final DeferredItem<BlockItem> CRYSTALLINE_AMETHYST_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("crystalline_amethyst_block", CRYSTALLINE_AMETHYST_BLOCK);

    public static final DeferredBlock<Block> OLD_GRASS_BLOCK = BLOCKS.registerSimpleBlock("old_grass_block", BlockBehaviour.Properties.ofFullCopy(GRASS_BLOCK));
    public static final DeferredItem<BlockItem> OLD_GRASS_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("old_grass_block", OLD_GRASS_BLOCK);

    public static final DeferredBlock<Block> DIRECTIONAL_OLD_GRASS_BLOCK = BLOCKS.register("directional_old_grass_block",
            name -> new GlazedTerracottaBlock(
                    BlockBehaviour.Properties.ofFullCopy(GRASS_BLOCK)
            ));
    public static final DeferredItem<BlockItem> DIRECTIONAL_OLD_GRASS_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("directional_old_grass_block", DIRECTIONAL_OLD_GRASS_BLOCK);

    public static final DeferredBlock<Block> END_STONE_SLAB = BLOCKS.register("end_stone_slab",
            name -> new SlabBlock(
                    BlockBehaviour.Properties.ofFullCopy(END_STONE)
            ));
    public static final DeferredItem<BlockItem> END_STONE_SLAB_ITEM = ITEMS.registerSimpleBlockItem("end_stone_slab", END_STONE_SLAB);

    public static final DeferredBlock<Block> OLD_GRASS_CARPET_BLOCK = BLOCKS.register("old_grass_carpet",
            name -> new GrassCarpetBlock(
                    BlockBehaviour.Properties.ofFullCopy(DIRT).sound(SoundType.MOSS).replaceable().instabreak().pushReaction(PushReaction.DESTROY)
            ));
    public static final DeferredItem<BlockItem> OLD_GRASS_CARPET_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("old_grass_carpet", OLD_GRASS_CARPET_BLOCK);

    public static final DeferredBlock<Block> END_STONE_STAIRS_BLOCK = BLOCKS.register("end_stone_stairs",
            name -> new StairBlock(
                    END_STONE.defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(END_STONE)
            ));
    public static final DeferredItem<BlockItem> END_STONE_STAIRS_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("end_stone_stairs", END_STONE_STAIRS_BLOCK);

    public static final DeferredBlock<Block> DYNAMIC_MOSS_BLOCK = BLOCKS.registerSimpleBlock("dynamic_moss_block", BlockBehaviour.Properties.ofFullCopy(MOSS_BLOCK));
    public static final DeferredItem<BlockItem> DYNAMIC_MOSS_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("dynamic_moss_block", DYNAMIC_MOSS_BLOCK);

    public static final DeferredBlock<Block> RAGGED_GRASS_VINES_BLOCK = BLOCKS.register("ragged_grass_vines",
            name -> new MultifaceVineBlock(
                    BlockBehaviour.Properties.ofFullCopy(VINE).instabreak().pushReaction(PushReaction.DESTROY)
            ));
    public static final DeferredItem<BlockItem> RAGGED_GRASS_VINES_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("ragged_grass_vines", RAGGED_GRASS_VINES_BLOCK);

    public static final DeferredBlock<Block> GRASSY_DYNAMIC_MOSS_BLOCK = BLOCKS.register("grassy_dynamic_moss_block", name -> new SimpleNoSpreadGrassBlock(BlockBehaviour.Properties.ofFullCopy(GRASS_BLOCK).randomTicks(), DYNAMIC_MOSS_BLOCK.get().defaultBlockState()));
    public static final DeferredItem<BlockItem> GRASSY_DYNAMIC_MOSS_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_dynamic_moss_block", GRASSY_DYNAMIC_MOSS_BLOCK);

    public static final DeferredBlock<Block> PHANTOM_CUBE_BLOCK = BLOCKS.register("phantom_cube",
            name -> new PhantomCube(
                    BlockBehaviour.Properties.ofFullCopy(AMETHYST_BLOCK).instabreak().pushReaction(PushReaction.BLOCK).noCollission().instabreak().noOcclusion().noTerrainParticles().replaceable()
            ));
    public static final DeferredItem<BlockItem> PHANTOM_CUBE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("phantom_cube", PHANTOM_CUBE_BLOCK);


    public static final DeferredBlock<Block> POTTED_SHORT_GRASS = BLOCKS.register("potted_grass",
            name -> new FlowerPotBlock(SHORT_GRASS, BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> POTTED_REDSTONE_TORCH = BLOCKS.register("potted_redstone_torch",
            name -> new FlowerPotBlock(REDSTONE_TORCH, BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY).lightLevel(light -> 6)));

    public static final DeferredBlock<Block> POTTED_TORCH = BLOCKS.register("potted_torch",
            name -> new FlowerPotBlock(TORCH, BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY).lightLevel(light -> 12)));

    public static final DeferredBlock<Block> POTTED_SOUL_TORCH = BLOCKS.register("potted_soul_torch",
            name -> new FlowerPotBlock(SOUL_TORCH, BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY).lightLevel(light -> 9)));

    public static final DeferredBlock<Block> POTTED_SMALL_DRIPLEAF = BLOCKS.register("potted_small_dripleaf",
            name -> new FlowerPotBlock(SMALL_DRIPLEAF, BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));

    private static Block flowerPot(Block potted) {
        return new FlowerPotBlock(potted, BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY));
    }

    public static void registerModBlocks() {
        ThrivingBlocksMod.LOGGER.info("Registering ModBlocks for " + MODID);
    }
}
