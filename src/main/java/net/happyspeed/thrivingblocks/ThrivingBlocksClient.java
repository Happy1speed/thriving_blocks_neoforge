package net.happyspeed.thrivingblocks;

import net.happyspeed.thrivingblocks.block.ModBlocks;
import net.happyspeed.thrivingblocks.block.NaturesSpiritModBlocks;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.GrassColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = ThrivingBlocksMod.MODID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = ThrivingBlocksMod.MODID, value = Dist.CLIENT)
public class ThrivingBlocksClient {
    public ThrivingBlocksClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        ThrivingBlocksMod.LOGGER.info("HELLO FROM CLIENT SETUP");
        ThrivingBlocksMod.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());

        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_MOSS_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_STONE_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_GRANITE_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_ANDESITE_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_DIORITE_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_DEEPSLATE_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_CLAY_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_COARSE_DIRT_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_MUD_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_PACKED_MUD_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.SAND_PATH_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.SHORT_DIRT_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_MOSSY_COBBLESTONE_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_COBBLESTONE_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASS_CARPET_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.OLD_GROWTH_GRASS.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.OLD_GROWTH_FERN.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.TINY_SHARP_GRASS.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.SMALL_SHARP_GRASS.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.FLOWERING_JUNGLE_LEAVES.get(), RenderType.cutoutMipped());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.SHORT_GRASS_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.FLAT_MOSS_CARPET_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.SMOOTH_STONE_STAIRS_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.SMALL_DRIPLEAF_VINE_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.CRYSTALLINE_AMETHYST_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.DYNAMIC_MOSSY_COBBLESTONE_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.DYNAMIC_MOSSY_STONE_BRICKS_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.DYNAMIC_CRACKED_MOSSY_STONE_BRICKS_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.DRIPLEAF_PAD.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.DRIPLEAF_VINE_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.NEAT_FERN.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.NEAT_LARGE_FERN.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.NEAT_OLD_GROWTH_FERN.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.AZALEA_DROOP_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.FLOWERING_AZALEA_DROOP_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.UNDERHANG_VINE.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BAMBOO_VINES_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.MOSS_VINES_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GLASS_LAYER.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BLACK_GLASS_LAYER.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRAY_GLASS_LAYER.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.WHITE_GLASS_LAYER.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GREEN_GLASS_LAYER.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.YELLOW_GLASS_LAYER.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ORANGE_GLASS_LAYER.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.RED_GLASS_LAYER.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BLUE_GLASS_LAYER.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.MAGENTA_GLASS_LAYER.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.PINK_GLASS_LAYER.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.PURPLE_GLASS_LAYER.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BROWN_GLASS_LAYER.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.LIME_GLASS_LAYER.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.LIGHT_GRAY_GLASS_LAYER.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.LIGHT_BLUE_GLASS_LAYER.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.CYAN_GLASS_LAYER.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BUSH_FERN.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.NEAT_BUSH_FERN.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.NEAT_SMALL_DRIPLEAF.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.OLD_DEAD_BUSH_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_SAND_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_RED_SAND_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_SANDSTONE_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_RED_SANDSTONE_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_OLD_COBBLESTONE_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.SHORT_SMALL_DRIPLEAF.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.NEAT_SHORT_SMALL_DRIPLEAF.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.OLD_SPRUCE_LEAVES.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.OLD_JUNGLE_LEAVES.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.DYNAMIC_MOSS_VINES_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_SOUL_SAND_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.FULL_DIRT_PATH_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_BEDROCK_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_SOUL_SOIL_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.MUDDY_DEAD_BUSH_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.DEAD_DRIPLEAF_VINE_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.MUDDY_DRIPLEAF_VINE_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.AZALEA_DROOP_VINES_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.FLOWERING_AZALEA_DROOP_VINES_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.DYNAMIC_FLAT_MOSS_CARPET_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.DYNAMIC_MOSS_GRASS_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.OLD_GRASS_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.DIRECTIONAL_OLD_GRASS_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.OLD_GRASS_CARPET_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.RAGGED_GRASS_VINES_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRASSY_DYNAMIC_MOSS_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.PHANTOM_CUBE_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.POTTED_SHORT_GRASS.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.POTTED_OLD_GROWTH_FERN.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.POTTED_OLD_GROWTH_GRASS.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.POTTED_TINY_SHARP_GRASS.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.POTTED_SMALL_SHARP_GRASS.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.POTTED_BUSH_FERN.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.POTTED_SMALL_DRIPLEAF.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.POTTED_SHORT_SMALL_DRIPLEAF.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.POTTED_TORCH.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.POTTED_REDSTONE_TORCH.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.POTTED_SOUL_TORCH.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.POTTED_OLD_DEAD_BUSH.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.POTTED_MUDDY_DEAD_BUSH.get(), RenderType.cutout());

        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GLASS_LAYER_CLEAR.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BLACK_GLASS_LAYER_CLEAR.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRAY_GLASS_LAYER_CLEAR.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.WHITE_GLASS_LAYER_CLEAR.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GREEN_GLASS_LAYER_CLEAR.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.YELLOW_GLASS_LAYER_CLEAR.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ORANGE_GLASS_LAYER_CLEAR.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.RED_GLASS_LAYER_CLEAR.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BLUE_GLASS_LAYER_CLEAR.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.MAGENTA_GLASS_LAYER_CLEAR.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.PINK_GLASS_LAYER_CLEAR.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.PURPLE_GLASS_LAYER_CLEAR.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BROWN_GLASS_LAYER_CLEAR.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.LIME_GLASS_LAYER_CLEAR.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.LIGHT_GRAY_GLASS_LAYER_CLEAR.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.LIGHT_BLUE_GLASS_LAYER_CLEAR.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.CYAN_GLASS_LAYER_CLEAR.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.MANGROVE_ROOT_CLUMP.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.CHAIN_STUB.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GLASS_LAYER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BLACK_GLASS_LAYER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRAY_GLASS_LAYER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.WHITE_GLASS_LAYER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.LIME_GLASS_LAYER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.LIGHT_BLUE_GLASS_LAYER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.LIGHT_GRAY_GLASS_LAYER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GREEN_GLASS_LAYER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.YELLOW_GLASS_LAYER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.PINK_GLASS_LAYER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.PURPLE_GLASS_LAYER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.MAGENTA_GLASS_LAYER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.CYAN_GLASS_LAYER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BLUE_GLASS_LAYER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BROWN_GLASS_LAYER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ORANGE_GLASS_LAYER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.RED_GLASS_LAYER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GLASS_LAYER_CLEAR.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BLACK_GLASS_LAYER_CLEAR.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRAY_GLASS_LAYER_CLEAR.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.WHITE_GLASS_LAYER_CLEAR.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.LIME_GLASS_LAYER_CLEAR.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.LIGHT_BLUE_GLASS_LAYER_CLEAR.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.LIGHT_GRAY_GLASS_LAYER_CLEAR.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GREEN_GLASS_LAYER_CLEAR.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.YELLOW_GLASS_LAYER_CLEAR.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.PINK_GLASS_LAYER_CLEAR.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.PURPLE_GLASS_LAYER_CLEAR.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.MAGENTA_GLASS_LAYER_CLEAR.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.CYAN_GLASS_LAYER_CLEAR.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BLUE_GLASS_LAYER_CLEAR.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BROWN_GLASS_LAYER_CLEAR.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ORANGE_GLASS_LAYER_CLEAR.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.RED_GLASS_LAYER_CLEAR.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.CRYSTALLINE_AMETHYST_BLOCK.get(), RenderType.translucent());
        if (ThrivingBlocksMod.NaturesSpiritModLoaded) {
            ItemBlockRenderTypes.setRenderLayer(NaturesSpiritModBlocks.FLAT_RED_MOSS_CARPET_BLOCK.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(NaturesSpiritModBlocks.GRASSY_SANDY_SOIL_BLOCK.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(NaturesSpiritModBlocks.RED_MOSS_GRASS_BLOCK.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(NaturesSpiritModBlocks.NEAT_LUSH_FERN.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(NaturesSpiritModBlocks.NEAT_LARGE_LUSH_FERN.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(NaturesSpiritModBlocks.NEAT_FLAXEN_FERN.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(NaturesSpiritModBlocks.NEAT_LARGE_FLAXEN_FERN.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(NaturesSpiritModBlocks.GRASSY_PINK_SAND_BLOCK.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(NaturesSpiritModBlocks.GRASSY_PINK_SANDSTONE_BLOCK.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(NaturesSpiritModBlocks.GRASSY_CHERT_BLOCK.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(NaturesSpiritModBlocks.RED_MOSS_VINES_BLOCK.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(NaturesSpiritModBlocks.NEAT_SEDGE_GRASS.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(NaturesSpiritModBlocks.NEAT_TALL_SEDGE_GRASS.get(), RenderType.cutout());
        }
    }

    @SubscribeEvent
    public static void onBlockColor(RegisterColorHandlersEvent.Block event) {
        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.FULL_GRASS_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_DYNAMIC_MOSS_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_SANDSTONE_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_STONE_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_ANDESITE_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_GRANITE_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_DIORITE_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_DEEPSLATE_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_MOSS_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_RED_SANDSTONE_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_RED_SAND_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_SAND_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_SANDSTONE_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_SOUL_SOIL_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_SOUL_SAND_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_BEDROCK_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_CLAY_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_OLD_COBBLESTONE_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_COBBLESTONE_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_MOSSY_COBBLESTONE_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_MUD_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_PACKED_MUD_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.RAGGED_GRASS_VINES_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.DYNAMIC_FLAT_MOSS_CARPET_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.DYNAMIC_MOSS_VINES_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.DYNAMIC_MOSSY_STONE_BRICKS_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.DYNAMIC_CRACKED_MOSSY_STONE_BRICKS_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASS_CARPET_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.SHORT_GRASS_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.GRASSY_COARSE_DIRT_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.DYNAMIC_MOSS_GRASS_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.DYNAMIC_MOSS_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.OLD_GRASS_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.DIRECTIONAL_OLD_GRASS_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.OLD_GRASS_CARPET_BLOCK.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.UNDERHANG_VINE.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.OLD_GROWTH_GRASS.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.OLD_GROWTH_FERN.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.NEAT_OLD_GROWTH_FERN.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.BUSH_FERN.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.NEAT_BUSH_FERN.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.NEAT_LARGE_FERN.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.NEAT_FERN.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.SMALL_SHARP_GRASS.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.TINY_SHARP_GRASS.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageGrassColor(world, pos);
            }
            return GrassColor.getDefaultColor();
        }, ModBlocks.DYNAMIC_MOSSY_COBBLESTONE_BLOCK.get());

        //Foliage

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageFoliageColor(world, pos);
            }
            return FoliageColor.getDefaultColor();
        }, ModBlocks.OLD_JUNGLE_LEAVES.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageFoliageColor(world, pos);
            }
            return FoliageColor.getDefaultColor();
        }, ModBlocks.OLD_SPRUCE_LEAVES.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageFoliageColor(world, pos);
            }
            return FoliageColor.getDefaultColor();
        }, ModBlocks.FLOWERING_JUNGLE_LEAVES.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageFoliageColor(world, pos);
            }
            return FoliageColor.getDefaultColor();
        }, ModBlocks.OLD_OAK_LEAVES.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageFoliageColor(world, pos);
            }
            return FoliageColor.getDefaultColor();
        }, ModBlocks.POTTED_OLD_GROWTH_FERN.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageFoliageColor(world, pos);
            }
            return FoliageColor.getDefaultColor();
        }, ModBlocks.POTTED_OLD_GROWTH_GRASS.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageFoliageColor(world, pos);
            }
            return FoliageColor.getDefaultColor();
        }, ModBlocks.POTTED_SHORT_GRASS.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageFoliageColor(world, pos);
            }
            return FoliageColor.getDefaultColor();
        }, ModBlocks.POTTED_BUSH_FERN.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageFoliageColor(world, pos);
            }
            return FoliageColor.getDefaultColor();
        }, ModBlocks.POTTED_SMALL_SHARP_GRASS.get());

        event.register((state, world, pos, tintIndex) -> {
            if (world != null && pos != null) {
                return BiomeColors.getAverageFoliageColor(world, pos);
            }
            return FoliageColor.getDefaultColor();
        }, ModBlocks.POTTED_TINY_SHARP_GRASS.get());

        //Natures spirit Compat
        if (ModList.get().isLoaded("natures_spirit")) {
            event.register((state, world, pos, tintIndex) -> {
                if (world != null && pos != null) {
                    return BiomeColors.getAverageGrassColor(world, pos);
                }
                return GrassColor.getDefaultColor();
            }, NaturesSpiritModBlocks.GRASSY_CHERT_BLOCK.get());

            event.register((state, world, pos, tintIndex) -> {
                if (world != null && pos != null) {
                    return BiomeColors.getAverageGrassColor(world, pos);
                }
                return GrassColor.getDefaultColor();
            }, NaturesSpiritModBlocks.GRASSY_SANDY_SOIL_BLOCK.get());

            event.register((state, world, pos, tintIndex) -> {
                if (world != null && pos != null) {
                    return BiomeColors.getAverageGrassColor(world, pos);
                }
                return GrassColor.getDefaultColor();
            }, NaturesSpiritModBlocks.GRASSY_PINK_SAND_BLOCK.get());

            event.register((state, world, pos, tintIndex) -> {
                if (world != null && pos != null) {
                    return BiomeColors.getAverageGrassColor(world, pos);
                }
                return GrassColor.getDefaultColor();
            }, NaturesSpiritModBlocks.GRASSY_PINK_SANDSTONE_BLOCK.get());



            //Foliage
            event.register((state, world, pos, tintIndex) -> {
                if (world != null && pos != null) {
                    return BiomeColors.getAverageFoliageColor(world, pos);
                }
                return FoliageColor.getDefaultColor();
            }, NaturesSpiritModBlocks.NEAT_LUSH_FERN.get());

            event.register((state, world, pos, tintIndex) -> {
                if (world != null && pos != null) {
                    return BiomeColors.getAverageFoliageColor(world, pos);
                }
                return FoliageColor.getDefaultColor();
            }, NaturesSpiritModBlocks.NEAT_LARGE_LUSH_FERN.get());
        }
    }

    @SubscribeEvent
    public static void onItemColor(RegisterColorHandlersEvent.Item event) {
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.FULL_GRASS_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_DYNAMIC_MOSS_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_SANDSTONE_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_STONE_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_ANDESITE_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_GRANITE_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_DIORITE_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_DEEPSLATE_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_MOSS_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_RED_SANDSTONE_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_RED_SAND_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_SAND_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_SANDSTONE_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_SOUL_SOIL_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_SOUL_SAND_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_BEDROCK_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_CLAY_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_OLD_COBBLESTONE_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_COBBLESTONE_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_MOSSY_COBBLESTONE_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_MUD_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_PACKED_MUD_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.RAGGED_GRASS_VINES_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.DYNAMIC_FLAT_MOSS_CARPET_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.DYNAMIC_MOSS_VINES_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.DYNAMIC_MOSSY_STONE_BRICKS_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.DYNAMIC_CRACKED_MOSSY_STONE_BRICKS_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASS_CARPET_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.SHORT_GRASS_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.GRASSY_COARSE_DIRT_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.DYNAMIC_MOSS_GRASS_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.DYNAMIC_MOSS_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.OLD_GRASS_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.DIRECTIONAL_OLD_GRASS_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.OLD_GRASS_CARPET_BLOCK_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.UNDERHANG_VINE_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.OLD_GROWTH_GRASS_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.OLD_GROWTH_FERN_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.NEAT_OLD_GROWTH_FERN_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.BUSH_FERN_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.NEAT_BUSH_FERN_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.NEAT_LARGE_FERN_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.NEAT_FERN_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.SMALL_SHARP_GRASS_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.TINY_SHARP_GRASS_ITEM.get());
        event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), ModBlocks.DYNAMIC_MOSSY_COBBLESTONE_BLOCK_ITEM.get());

        //Foliage
        event.register((stack, tintIndex) -> FoliageColor.getDefaultColor(), ModBlocks.OLD_JUNGLE_LEAVES_ITEM.get());
        event.register((stack, tintIndex) -> FoliageColor.getDefaultColor(), ModBlocks.OLD_SPRUCE_LEAVES_ITEM.get());
        event.register((stack, tintIndex) -> FoliageColor.getDefaultColor(), ModBlocks.FLOWERING_JUNGLE_LEAVES_ITEM.get());
        event.register((stack, tintIndex) -> FoliageColor.getDefaultColor(), ModBlocks.OLD_OAK_LEAVES_ITEM.get());

        //Natures spirit compat
        if (ModList.get().isLoaded("natures_spirit")) {
            event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), NaturesSpiritModBlocks.GRASSY_CHERT_BLOCK_ITEM.get());
            event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), NaturesSpiritModBlocks.GRASSY_SANDY_SOIL_BLOCK.get());
            event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), NaturesSpiritModBlocks.GRASSY_PINK_SAND_BLOCK.get());
            event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), NaturesSpiritModBlocks.GRASSY_PINK_SANDSTONE_BLOCK.get());

            //Foliage
            event.register((stack, tintIndex) -> FoliageColor.getDefaultColor(), NaturesSpiritModBlocks.NEAT_LARGE_LUSH_FERN_ITEM.get());
            event.register((stack, tintIndex) -> FoliageColor.getDefaultColor(), NaturesSpiritModBlocks.NEAT_LUSH_FERN_ITEM.get());
        }
    }
}
