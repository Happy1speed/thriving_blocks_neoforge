package net.happyspeed.thrivingblocks.block;


import net.happyspeed.thrivingblocks.ThrivingBlocksMod;
import net.happyspeed.thrivingblocks.block.custom.*;
import net.happyspeed.thrivingblocks.sounds.ModSounds;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;


import static net.happyspeed.thrivingblocks.ThrivingBlocksMod.MODID;
import static net.minecraft.world.level.block.Blocks.*;

public class NaturesSpiritModBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public static final DeferredBlock<Block> FLAT_RED_MOSS_CARPET_BLOCK = BLOCKS.register("flat_red_moss_carpet",
            name -> new FlatMossCarpetBlock(
                    BlockBehaviour.Properties.ofFullCopy(DIRT).sound(SoundType.MOSS).replaceable().instabreak().pushReaction(PushReaction.DESTROY)
            ));
    public static final DeferredItem<BlockItem> FLAT_RED_MOSS_CARPET_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("flat_red_moss_carpet", FLAT_RED_MOSS_CARPET_BLOCK);

    public static final DeferredBlock<Block> NATURAL_TRAVERTINE_BLOCK = BLOCKS.registerSimpleBlock("natural_travertine_block", BlockBehaviour.Properties.ofFullCopy(STONE));
    public static final DeferredItem<BlockItem> NATURAL_TRAVERTINE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("natural_travertine_block", NATURAL_TRAVERTINE_BLOCK);

    public static final DeferredBlock<Block> PURE_SANDY_SOIL_BLOCK = BLOCKS.registerSimpleBlock("pure_sandy_soil_block", BlockBehaviour.Properties.ofFullCopy(GRAVEL));
    public static final DeferredItem<BlockItem> PURE_SANDY_SOIL_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("pure_sandy_soil_block", PURE_SANDY_SOIL_BLOCK);

    public static final DeferredBlock<Block> ROCKY_SANDY_SOIL_BLOCK = BLOCKS.registerSimpleBlock("rocky_sandy_soil_block", BlockBehaviour.Properties.ofFullCopy(GRAVEL));
    public static final DeferredItem<BlockItem> ROCKY_SANDY_SOIL_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("rocky_sandy_soil_block", ROCKY_SANDY_SOIL_BLOCK);

    public static final DeferredBlock<Block> RED_MOSSY_TRAVERTINE_BRICKS_BLOCK = BLOCKS.registerSimpleBlock("red_mossy_travertine_bricks_block", BlockBehaviour.Properties.ofFullCopy(MOSSY_COBBLESTONE));
    public static final DeferredItem<BlockItem> RED_MOSSY_TRAVERTINE_BRICKS_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("red_mossy_travertine_bricks_block", RED_MOSSY_TRAVERTINE_BRICKS_BLOCK);

    public static final DeferredBlock<Block> RED_MOSSY_TRAVERTINE_BRICKS_STAIRS = BLOCKS.register("red_mossy_travertine_bricks_stairs",
            name -> new StairBlock(
                    NaturesSpiritModBlocks.RED_MOSSY_TRAVERTINE_BRICKS_BLOCK.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(STONE_BRICKS)
            ));
    public static final DeferredItem<BlockItem> RED_MOSSY_TRAVERTINE_BRICKS_STAIRS_ITEM = ITEMS.registerSimpleBlockItem("red_mossy_travertine_bricks_stairs", RED_MOSSY_TRAVERTINE_BRICKS_STAIRS);

    public static final DeferredBlock<Block> RED_MOSSY_TRAVERTINE_BRICKS_SLAB = BLOCKS.register("red_mossy_travertine_bricks_slab",
            name -> new SlabBlock(
                    BlockBehaviour.Properties.ofFullCopy(STONE_BRICKS)
            ));
    public static final DeferredItem<BlockItem> RED_MOSSY_TRAVERTINE_BRICKS_SLAB_ITEM = ITEMS.registerSimpleBlockItem("red_mossy_travertine_bricks_slab", RED_MOSSY_TRAVERTINE_BRICKS_SLAB);

    public static final DeferredBlock<Block> RED_MOSSY_TRAVERTINE_BRICKS_WALL = BLOCKS.register("red_mossy_travertine_bricks_wall",
            name -> new WallBlock(
                    BlockBehaviour.Properties.ofFullCopy(STONE_BRICKS)
            ));
    public static final DeferredItem<BlockItem> RED_MOSSY_TRAVERTINE_BRICKS_WALL_ITEM = ITEMS.registerSimpleBlockItem("red_mossy_travertine_bricks_wall", RED_MOSSY_TRAVERTINE_BRICKS_WALL);


    public static final DeferredBlock<Block> RED_MOSSY_COBBLED_TRAVERTINE_BLOCK = BLOCKS.registerSimpleBlock("red_mossy_cobbled_travertine_block", BlockBehaviour.Properties.ofFullCopy(MOSSY_COBBLESTONE));
    public static final DeferredItem<BlockItem> RED_MOSSY_COBBLED_TRAVERTINE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("red_mossy_cobbled_travertine_block", RED_MOSSY_COBBLED_TRAVERTINE_BLOCK);

    public static final DeferredBlock<Block> RED_MOSSY_COBBLED_TRAVERTINE_STAIRS = BLOCKS.register("red_mossy_cobbled_travertine_stairs",
            name -> new StairBlock(
                    NaturesSpiritModBlocks.RED_MOSSY_TRAVERTINE_BRICKS_BLOCK.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(STONE_BRICKS)
            ));
    public static final DeferredItem<BlockItem> RED_MOSSY_COBBLED_TRAVERTINE_STAIRS_ITEM = ITEMS.registerSimpleBlockItem("red_mossy_cobbled_travertine_stairs", RED_MOSSY_COBBLED_TRAVERTINE_STAIRS);

    public static final DeferredBlock<Block> RED_MOSSY_COBBLED_TRAVERTINE_SLAB = BLOCKS.register("red_mossy_cobbled_travertine_slab",
            name -> new SlabBlock(
                    BlockBehaviour.Properties.ofFullCopy(STONE_BRICKS)
            ));
    public static final DeferredItem<BlockItem> RED_MOSSY_COBBLED_TRAVERTINE_SLAB_ITEM = ITEMS.registerSimpleBlockItem("red_mossy_cobbled_travertine_slab", RED_MOSSY_COBBLED_TRAVERTINE_SLAB);

    public static final DeferredBlock<Block> RED_MOSSY_COBBLED_TRAVERTINE_WALL = BLOCKS.register("red_mossy_cobbled_travertine_wall",
            name -> new WallBlock(
                    BlockBehaviour.Properties.ofFullCopy(STONE_BRICKS)
            ));
    public static final DeferredItem<BlockItem> RED_MOSSY_COBBLED_TRAVERTINE_WALL_ITEM = ITEMS.registerSimpleBlockItem("red_mossy_cobbled_travertine_wall", RED_MOSSY_COBBLED_TRAVERTINE_WALL);

    public static final DeferredBlock<Block> RED_MOSSY_COBBLESTONE_BLOCK = BLOCKS.registerSimpleBlock("red_mossy_cobblestone_block", BlockBehaviour.Properties.ofFullCopy(MOSSY_COBBLESTONE));
    public static final DeferredItem<BlockItem> RED_MOSSY_COBBLESTONE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("red_mossy_cobblestone_block", RED_MOSSY_COBBLESTONE_BLOCK);

    public static final DeferredBlock<Block> RED_MOSSY_COBBLESTONE_STAIRS = BLOCKS.register("red_mossy_cobblestone_stairs",
            name -> new StairBlock(
                    NaturesSpiritModBlocks.RED_MOSSY_TRAVERTINE_BRICKS_BLOCK.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(STONE_BRICKS)
            ));
    public static final DeferredItem<BlockItem> RED_MOSSY_COBBLESTONE_STAIRS_ITEM = ITEMS.registerSimpleBlockItem("red_mossy_cobblestone_stairs", RED_MOSSY_COBBLESTONE_STAIRS);

    public static final DeferredBlock<Block> RED_MOSSY_COBBLESTONE_SLAB = BLOCKS.register("red_mossy_cobblestone_slab",
            name -> new SlabBlock(
                    BlockBehaviour.Properties.ofFullCopy(STONE_BRICKS)
            ));
    public static final DeferredItem<BlockItem> RED_MOSSY_COBBLESTONE_SLAB_ITEM = ITEMS.registerSimpleBlockItem("red_mossy_cobblestone_slab", RED_MOSSY_COBBLESTONE_SLAB);

    public static final DeferredBlock<Block> RED_MOSSY_COBBLESTONE_WALL = BLOCKS.register("red_mossy_cobblestone_wall",
            name -> new WallBlock(
                    BlockBehaviour.Properties.ofFullCopy(STONE_BRICKS)
            ));
    public static final DeferredItem<BlockItem> RED_MOSSY_COBBLESTONE_WALL_ITEM = ITEMS.registerSimpleBlockItem("red_mossy_cobblestone_wall", RED_MOSSY_COBBLESTONE_WALL);


    public static final DeferredBlock<Block> RED_MOSSY_STONE_BRICKS_BLOCK = BLOCKS.registerSimpleBlock("red_mossy_stone_bricks_block", BlockBehaviour.Properties.ofFullCopy(MOSSY_COBBLESTONE));
    public static final DeferredItem<BlockItem> RED_MOSSY_STONE_BRICKS_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("red_mossy_stone_bricks_block", RED_MOSSY_STONE_BRICKS_BLOCK);

    public static final DeferredBlock<Block> RED_MOSSY_STONE_BRICKS_STAIRS = BLOCKS.register("red_mossy_stone_bricks_stairs",
            name -> new StairBlock(
                    NaturesSpiritModBlocks.RED_MOSSY_TRAVERTINE_BRICKS_BLOCK.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(STONE_BRICKS)
            ));
    public static final DeferredItem<BlockItem> RED_MOSSY_STONE_BRICKS_STAIRS_ITEM = ITEMS.registerSimpleBlockItem("red_mossy_stone_bricks_stairs", RED_MOSSY_STONE_BRICKS_STAIRS);

    public static final DeferredBlock<Block> RED_MOSSY_STONE_BRICKS_SLAB = BLOCKS.register("red_mossy_stone_bricks_slab",
            name -> new SlabBlock(
                    BlockBehaviour.Properties.ofFullCopy(STONE_BRICKS)
            ));
    public static final DeferredItem<BlockItem> RED_MOSSY_STONE_BRICKS_SLAB_ITEM = ITEMS.registerSimpleBlockItem("red_mossy_stone_bricks_slab", RED_MOSSY_STONE_BRICKS_SLAB);

    public static final DeferredBlock<Block> RED_MOSSY_STONE_BRICKS_WALL = BLOCKS.register("red_mossy_stone_bricks_wall",
            name -> new WallBlock(
                    BlockBehaviour.Properties.ofFullCopy(STONE_BRICKS)
            ));
    public static final DeferredItem<BlockItem> RED_MOSSY_STONE_BRICKS_WALL_ITEM = ITEMS.registerSimpleBlockItem("red_mossy_stone_bricks_wall", RED_MOSSY_STONE_BRICKS_WALL);


    public static final DeferredBlock<Block> RED_MOSS_GRASS_BLOCK = BLOCKS.register("red_moss_grass_block", name -> new SimpleNoSpreadGrassBlockRL(BlockBehaviour.Properties.ofFullCopy(GRASS_BLOCK).randomTicks(), ResourceLocation.fromNamespaceAndPath(
            "minecraft",
            "dirt"
    )));
    public static final DeferredItem<BlockItem> RED_MOSS_GRASS_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("red_moss_grass_block", RED_MOSS_GRASS_BLOCK);

    public static final DeferredBlock<Block> COBBLED_CHERT_BLOCK = BLOCKS.registerSimpleBlock("cobbled_chert", BlockBehaviour.Properties.ofFullCopy(STONE));
    public static final DeferredItem<BlockItem> COBBLED_CHERT_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("cobbled_chert", COBBLED_CHERT_BLOCK);

    public static final DeferredBlock<Block> GRASSY_SANDY_SOIL_BLOCK = BLOCKS.register("grassy_sandy_soil_block", name -> new SimpleNoSpreadGrassBlockRL(BlockBehaviour.Properties.ofFullCopy(DIRT).sound(ModSounds.GRASSY_CLAY_SOUND_TYPE).randomTicks(), ResourceLocation.fromNamespaceAndPath(
            "natures_spirit",
            "sandy_soil"
    )));
    public static final DeferredItem<BlockItem> GRASSY_SANDY_SOIL_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_sandy_soil_block", GRASSY_SANDY_SOIL_BLOCK);

    public static final DeferredBlock<Block> DIRECTIONAL_TRAVERTINE_TILES = BLOCKS.register("directional_travertine_tiles",
            name -> new GlazedTerracottaBlock(
                    BlockBehaviour.Properties.ofFullCopy(BRICKS)
            ));
    public static final DeferredItem<BlockItem> DIRECTIONAL_TRAVERTINE_TILES_ITEM = ITEMS.registerSimpleBlockItem("directional_travertine_tiles", DIRECTIONAL_TRAVERTINE_TILES);

    public static final DeferredBlock<Block> COBBLED_PINK_SANDSTONE = BLOCKS.registerSimpleBlock("cobbled_pink_sandstone", BlockBehaviour.Properties.ofFullCopy(SANDSTONE));
    public static final DeferredItem<BlockItem> COBBLED_PINK_SANDSTONE_ITEM = ITEMS.registerSimpleBlockItem("cobbled_pink_sandstone", COBBLED_PINK_SANDSTONE);

    public static final DeferredBlock<Block> NEAT_LUSH_FERN = BLOCKS.register("neat_lush_fern",
            name -> new OldGrowthFernBlock(
                    BlockBehaviour.Properties.ofFullCopy(FERN).replaceable().noCollission().instabreak().ignitedByLava().pushReaction(PushReaction.DESTROY).offsetType(BlockBehaviour.OffsetType.NONE)
            ));
    public static final DeferredItem<BlockItem> NEAT_LUSH_FERN_ITEM = ITEMS.registerSimpleBlockItem("neat_lush_fern", NEAT_LUSH_FERN);

    public static final DeferredBlock<Block> NEAT_LARGE_LUSH_FERN = BLOCKS.register("neat_large_lush_fern",
            name -> new DoublePlantBlock(
                    BlockBehaviour.Properties.ofFullCopy(FERN).replaceable().noCollission().instabreak().ignitedByLava().pushReaction(PushReaction.DESTROY).offsetType(BlockBehaviour.OffsetType.NONE)
            ));
    public static final DeferredItem<BlockItem> NEAT_LARGE_LUSH_FERN_ITEM = ITEMS.registerSimpleBlockItem("neat_large_lush_fern", NEAT_LARGE_LUSH_FERN);

    public static final DeferredBlock<Block> NEAT_FLAXEN_FERN = BLOCKS.register("neat_flaxen_fern",
            name -> new OldGrowthFernBlock(
                    BlockBehaviour.Properties.ofFullCopy(FERN).replaceable().noCollission().instabreak().ignitedByLava().pushReaction(PushReaction.DESTROY).mapColor(MapColor.TERRACOTTA_YELLOW).offsetType(BlockBehaviour.OffsetType.NONE)
            ));
    public static final DeferredItem<BlockItem> NEAT_FLAXEN_FERN_ITEM = ITEMS.registerSimpleBlockItem("neat_flaxen_fern", NEAT_FLAXEN_FERN);

    public static final DeferredBlock<Block> NEAT_LARGE_FLAXEN_FERN = BLOCKS.register("neat_large_flaxen_fern",
            name -> new DoublePlantBlock(
                    BlockBehaviour.Properties.ofFullCopy(FERN).replaceable().noCollission().instabreak().ignitedByLava().pushReaction(PushReaction.DESTROY).mapColor(MapColor.TERRACOTTA_YELLOW).offsetType(BlockBehaviour.OffsetType.NONE)
            ));
    public static final DeferredItem<BlockItem> NEAT_LARGE_FLAXEN_FERN_ITEM = ITEMS.registerSimpleBlockItem("neat_large_flaxen_fern", NEAT_LARGE_FLAXEN_FERN);

    public static final DeferredBlock<Block> GRASSY_PINK_SAND_BLOCK = BLOCKS.register("grassy_pink_sand",
            name -> new SimpleNoSpreadGrassBlockRL(BlockBehaviour.Properties.ofFullCopy(SAND).sound(ModSounds.GRASSY_SAND_SOUND_TYPE).randomTicks(), ResourceLocation.fromNamespaceAndPath(
                    "natures_spirit",
                    "pink_sand"
            )));
    public static final DeferredItem<BlockItem> GRASSY_PINK_SAND_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_pink_sand",GRASSY_PINK_SAND_BLOCK);

    public static final DeferredBlock<Block> GRASSY_PINK_SANDSTONE_BLOCK = BLOCKS.register("grassy_pink_sandstone", name -> new SimpleNoSpreadGrassBlockRL(BlockBehaviour.Properties.ofFullCopy(SANDSTONE).sound(ModSounds.GRASSY_STONE_SOUND_TYPE).randomTicks(), ResourceLocation.fromNamespaceAndPath(
            "natures_spirit",
            "pink_sandstone"
    )));
    public static final DeferredItem<BlockItem> GRASSY_PINK_SANDSTONE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_pink_sandstone", GRASSY_PINK_SANDSTONE_BLOCK);

    public static final DeferredBlock<Block> GRASSY_CHERT_BLOCK = BLOCKS.register("grassy_chert", name -> new SimpleNoSpreadGrassBlockRL(BlockBehaviour.Properties.ofFullCopy(STONE).sound(ModSounds.GRASSY_STONE_SOUND_TYPE).randomTicks(), ResourceLocation.fromNamespaceAndPath(
            "natures_spirit",
            "chert"
    )));
    public static final DeferredItem<BlockItem> GRASSY_CHERT_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("grassy_chert", GRASSY_CHERT_BLOCK);

    public static final DeferredBlock<Block> RED_MOSS_VINES_BLOCK = BLOCKS.register("red_moss_vines",
            name -> new MultifaceVineBlock(
                    BlockBehaviour.Properties.ofFullCopy(VINE).instabreak().pushReaction(PushReaction.DESTROY)
            ));
    public static final DeferredItem<BlockItem> RED_MOSS_VINES_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("red_moss_vines", RED_MOSS_VINES_BLOCK);

    public static final DeferredBlock<Block> NEAT_SEDGE_GRASS = BLOCKS.register("neat_sedge_grass",
            name -> new WaterloggableGrass(
                    BlockBehaviour.Properties.ofFullCopy(SHORT_GRASS).instabreak().pushReaction(PushReaction.DESTROY).ignitedByLava().offsetType(BlockBehaviour.OffsetType.NONE)
            ));
    public static final DeferredItem<BlockItem> NEAT_SEDGE_GRASS_ITEM = ITEMS.registerSimpleBlockItem("neat_sedge_grass", NEAT_SEDGE_GRASS);

    public static final DeferredBlock<Block> NEAT_TALL_SEDGE_GRASS = BLOCKS.register("neat_tall_sedge_grass",
            name -> new WaterloggableTallGrass(
                    BlockBehaviour.Properties.ofFullCopy(SHORT_GRASS).instabreak().pushReaction(PushReaction.DESTROY).ignitedByLava().offsetType(BlockBehaviour.OffsetType.NONE)
            ));
    public static final DeferredItem<BlockItem> NEAT_TALL_SEDGE_GRASS_ITEM = ITEMS.registerSimpleBlockItem("neat_tall_sedge_grass", NEAT_TALL_SEDGE_GRASS);



    public static void registerModBlocks() {
        ThrivingBlocksMod.LOGGER.info("Registering ModBlocks for " + MODID);
    }
}
