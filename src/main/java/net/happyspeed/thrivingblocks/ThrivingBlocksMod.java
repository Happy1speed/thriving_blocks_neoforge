package net.happyspeed.thrivingblocks;

import net.happyspeed.thrivingblocks.block.ModBlocks;
import net.happyspeed.thrivingblocks.block.NaturesSpiritModBlocks;
import net.happyspeed.thrivingblocks.ns_tab.NatureModTab;
import net.happyspeed.thrivingblocks.sounds.ModSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackRepository;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.resource.ResourcePackLoader;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(ThrivingBlocksMod.MODID)
public class ThrivingBlocksMod {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "thrivingblocks";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();



    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static boolean NaturesSpiritModLoaded = false;



    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> THRIVING_BLOCKS_MAIN_TAB = CREATIVE_MODE_TABS.register("thrivingblocks", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemgroup.thrivingblocks")) //The language key for the title of your CreativeModeTab
            .withTabsBefore(CreativeModeTabs.BUILDING_BLOCKS)
            .icon(() -> ModBlocks.FULL_GRASS_BLOCK_ITEM.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(ModBlocks.FULL_GRASS_BLOCK_ITEM.get());
                output.accept(ModBlocks.FULL_PODZOL_BLOCK_ITEM.get());
                output.accept(ModBlocks.FULL_CRIMSON_NYLIUM_BLOCK_ITEM.get());
                output.accept(ModBlocks.FULL_WARPED_NYLIUM_BLOCK_ITEM.get());
                output.accept(ModBlocks.COBBLED_SANDSTONE_ITEM.get());
                output.accept(ModBlocks.COBBLED_RED_SANDSTONE_ITEM.get());
                output.accept(ModBlocks.FLOWERING_JUNGLE_LEAVES_ITEM.get());
                output.accept(ModBlocks.DRIPLEAF_PAD_ITEM.get());
                output.accept(ModBlocks.DRIPLEAF_VINE_BLOCK_ITEM.get());
                output.accept(ModBlocks.SMALL_DRIPLEAF_VINE_BLOCK_ITEM.get());
                output.accept(ModBlocks.DEAD_DRIPLEAF_VINE_BLOCK_ITEM.get());
                output.accept(ModBlocks.MUDDY_DRIPLEAF_VINE_BLOCK_ITEM.get());
                output.accept(ModBlocks.MANGROVE_ROOT_CLUMP_ITEM.get());
                output.accept(ModBlocks.AZALEA_DROOP_BLOCK_ITEM.get());
                output.accept(ModBlocks.FLOWERING_AZALEA_DROOP_BLOCK_ITEM.get());
                output.accept(ModBlocks.AZALEA_BUSH_BLOCK_ITEM.get());
                output.accept(ModBlocks.FLOWERING_AZALEA_BUSH_BLOCK_ITEM.get());
                output.accept(ModBlocks.MUDDY_DEAD_BUSH_BLOCK_ITEM.get());
                output.accept(ModBlocks.UNDERHANG_VINE_ITEM.get());
                output.accept(ModBlocks.MOSS_VINES_BLOCK_ITEM.get());
                output.accept(ModBlocks.DYNAMIC_MOSS_VINES_BLOCK_ITEM.get());
                output.accept(ModBlocks.BAMBOO_VINES_BLOCK_ITEM.get());
                output.accept(ModBlocks.AZALEA_DROOP_VINES_BLOCK_ITEM.get());
                output.accept(ModBlocks.FLOWERING_AZALEA_DROOP_VINES_BLOCK_ITEM.get());
                output.accept(ModBlocks.NEAT_SMALL_DRIPLEAF_ITEM.get());
                output.accept(ModBlocks.SHORT_SMALL_DRIPLEAF_ITEM.get());
                output.accept(ModBlocks.NEAT_SHORT_SMALL_DRIPLEAF_ITEM.get());
                output.accept(ModBlocks.NEAT_FERN_ITEM.get());
                output.accept(ModBlocks.NEAT_LARGE_FERN_ITEM.get());
                output.accept(ModBlocks.BUSH_FERN_ITEM.get());
                output.accept(ModBlocks.NEAT_BUSH_FERN_ITEM.get());
                output.accept(ModBlocks.GRASSY_MOSS_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRASSY_STONE_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRASSY_MOSSY_COBBLESTONE_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRASSY_COBBLESTONE_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRASSY_GRANITE_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRASSY_ANDESITE_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRASSY_DIORITE_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRASSY_DEEPSLATE_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRASSY_CLAY_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRASSY_SOUL_SAND_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRASSY_SOUL_SOIL_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRASSY_SAND_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRASSY_SANDSTONE_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRASSY_RED_SAND_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRASSY_RED_SANDSTONE_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRASSY_COARSE_DIRT_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRASSY_PACKED_MUD_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRASSY_MUD_BLOCK_ITEM.get());
                output.accept(ModBlocks.MOSS_GRASS_BLOCK_ITEM.get());
                output.accept(ModBlocks.SHORT_GRASS_BLOCK_ITEM.get());
                output.accept(ModBlocks.SHORT_DIRT_BLOCK_ITEM.get());
                output.accept(ModBlocks.SAND_PATH_BLOCK_ITEM.get());
                output.accept(ModBlocks.SMOOTH_SAND_BLOCK_ITEM.get());
                output.accept(ModBlocks.RED_SAND_PATH_BLOCK_ITEM.get());
                output.accept(ModBlocks.SMOOTH_RED_SAND_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRAVEL_PATH_BLOCK_ITEM.get());
                output.accept(ModBlocks.CLAY_PATH_BLOCK_ITEM.get());
                output.accept(ModBlocks.MUD_PATH_BLOCK_ITEM.get());
                output.accept(ModBlocks.STONE_PATH_BLOCK_ITEM.get());
                output.accept(ModBlocks.STONE_PATH_STAIRS_ITEM.get());
                output.accept(ModBlocks.SMOOTH_STONE_STAIRS_BLOCK_ITEM.get());
                output.accept(ModBlocks.FULL_DIRT_PATH_BLOCK_ITEM.get());
                output.accept(ModBlocks.FLAT_MOSS_CARPET_BLOCK_ITEM.get());
                output.accept(ModBlocks.DYNAMIC_FLAT_MOSS_CARPET_BLOCK_ITEM.get());
                output.accept(ModBlocks.DYNAMIC_MOSS_GRASS_BLOCK_ITEM.get());
                output.accept(ModBlocks.DYNAMIC_MOSS_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRASSY_DYNAMIC_MOSS_BLOCK_ITEM.get());
                output.accept(ModBlocks.GRASS_CARPET_BLOCK_ITEM.get());
                output.accept(ModBlocks.RAGGED_GRASS_VINES_BLOCK_ITEM.get());
                output.accept(ModBlocks.DYNAMIC_MOSSY_COBBLESTONE_BLOCK_ITEM.get());
                output.accept(ModBlocks.DYNAMIC_MOSSY_STONE_BRICKS_BLOCK_ITEM.get());
                output.accept(ModBlocks.DYNAMIC_CRACKED_MOSSY_STONE_BRICKS_BLOCK_ITEM.get());
                output.accept(ModBlocks.CRACKED_MOSSY_STONE_BRICKS_BLOCK_ITEM.get());
                output.accept(ModBlocks.CRACKED_MOSSY_STONE_BRICKS_SLAB_ITEM.get());
                output.accept(ModBlocks.CRACKED_MOSSY_STONE_BRICKS_STAIRS_ITEM.get());
                output.accept(ModBlocks.CRACKED_MOSSY_STONE_BRICKS_WALL_ITEM.get());
                output.accept(ModBlocks.MESSY_BRICKS_BLOCK_ITEM.get());
                output.accept(ModBlocks.NATURAL_ANDESITE_BLOCK_ITEM.get());
                output.accept(ModBlocks.NATURAL_DIORITE_BLOCK_ITEM.get());
                output.accept(ModBlocks.NATURAL_GRANITE_BLOCK_ITEM.get());
                output.accept(ModBlocks.NATURAL_STONE_BLOCK_ITEM.get());
                output.accept(ModBlocks.CRUSHED_DEEPSLATE_BLOCK_ITEM.get());
                output.accept(ModBlocks.CRUSHED_BASALT_BLOCK_ITEM.get());
                output.accept(ModBlocks.CHIPPED_STONE_ITEM.get());
                output.accept(ModBlocks.CRYSTALLINE_AMETHYST_BLOCK_ITEM.get());
                output.accept(ModBlocks.TOUGH_DIRT_BLOCK_ITEM.get());
                output.accept(ModBlocks.MAGMA_STONE_BLOCK_ITEM.get());
                output.accept(ModBlocks.MAGMA_BLACKSTONE_BLOCK_ITEM.get());
                output.accept(ModBlocks.CRACKED_STONE_BLOCK_ITEM.get());
                output.accept(ModBlocks.END_STONE_SLAB_ITEM.get());
                output.accept(ModBlocks.END_STONE_STAIRS_BLOCK_ITEM.get());
                output.accept(ModBlocks.DIRECTIONAL_DEEPSLATE_TILES_ITEM.get());
                output.accept(ModBlocks.CRACKED_DIRECTIONAL_DEEPSLATE_TILES_ITEM.get());
                output.accept(ModBlocks.DIRECTIONAL_BRICKS_ITEM.get());
                output.accept(ModBlocks.DIRECTIONAL_QUARTZ_BRICKS_ITEM.get());
                output.accept(ModBlocks.DIRECTIONAL_MUD_BRICKS_ITEM.get());
                output.accept(ModBlocks.PURPUR_JOINT_ITEM.get());
                output.accept(ModBlocks.BEDROCK_DIAMOND_ORE_ITEM.get());
                output.accept(ModBlocks.GRASSY_BEDROCK_BLOCK_ITEM.get());
                output.accept(ModBlocks.ROUGH_OBSIDIAN_ITEM.get());
                output.accept(ModBlocks.GLOWING_OBSIDIAN_BLOCK_ITEM.get());
                output.accept(ModBlocks.OLD_GLOWSTONE_BLOCK_ITEM.get());
                output.accept(ModBlocks.RUSTIC_REDSTONE_LAMP_ITEM.get());
                output.accept(ModBlocks.WORN_BRICKS_ITEM.get());
                output.accept(ModBlocks.COARSE_SAND_ITEM.get());
                output.accept(ModBlocks.COARSE_GRAVEL_ITEM.get());
                output.accept(ModBlocks.OLD_STONEBRICKS_ITEM.get());
                output.accept(ModBlocks.OLD_MOSSY_STONEBRICKS_ITEM.get());
                output.accept(ModBlocks.CRACKED_OLD_STONEBRICKS_ITEM.get());
                output.accept(ModBlocks.ROUGH_STONE_ITEM.get());
                output.accept(ModBlocks.OLD_COBBLESTONE_ITEM.get());
                output.accept(ModBlocks.OLD_MOSSY_COBBLESTONE_ITEM.get());
                output.accept(ModBlocks.GRASSY_OLD_COBBLESTONE_BLOCK_ITEM.get());
                output.accept(ModBlocks.ANCIENT_COBBLESTONE_ITEM.get());
                output.accept(ModBlocks.LIGHTLY_WEATHERED_ANCIENT_COBBLESTONE_BLOCK_ITEM.get());
                output.accept(ModBlocks.DEGRADED_NETHERRACK_BLOCK_ITEM.get());
                output.accept(ModBlocks.ANCIENT_SOUL_SAND_BLOCK_ITEM.get());
                output.accept(ModBlocks.ANCIENT_EMERALD_BLOCK_ITEM.get());
                output.accept(ModBlocks.OLD_GRASS_BLOCK_ITEM.get());
                output.accept(ModBlocks.OLD_GRASS_CARPET_BLOCK_ITEM.get());
                output.accept(ModBlocks.DIRECTIONAL_OLD_GRASS_BLOCK_ITEM.get());
                output.accept(ModBlocks.OLD_OAK_LEAVES_ITEM.get());
                output.accept(ModBlocks.OLD_JUNGLE_LEAVES_ITEM.get());
                output.accept(ModBlocks.OLD_SPRUCE_LEAVES_ITEM.get());
                output.accept(ModBlocks.OLD_DEAD_BUSH_BLOCK_ITEM.get());
                output.accept(ModBlocks.OLD_GROWTH_FERN_ITEM.get());
                output.accept(ModBlocks.NEAT_OLD_GROWTH_FERN_ITEM.get());
                output.accept(ModBlocks.OLD_GROWTH_GRASS_ITEM.get());
                output.accept(ModBlocks.SMALL_SHARP_GRASS_ITEM.get());
                output.accept(ModBlocks.TINY_SHARP_GRASS_ITEM.get());
                output.accept(ModBlocks.PHANTOM_CUBE_BLOCK_ITEM.get());
            }).build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> THRIVING_BLOCKS_MISC_GROUP = CREATIVE_MODE_TABS.register("thrivingblocksmisc", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemgroup.thrivingblocksmisc")) //The language key for the title of your CreativeModeTab
            .withTabsBefore(ThrivingBlocksMod.THRIVING_BLOCKS_MAIN_TAB.getId())
            .icon(() -> ModBlocks.ALERT_BLOCK_ITEM.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(ModBlocks.AZURE_DIMENSIONAL_STONE_BLOCK_ITEM.get());
                output.accept(ModBlocks.RED_DIMENSIONAL_STONE_BLOCK_ITEM.get());
                output.accept(ModBlocks.BLUE_DIMENSIONAL_STONE_BLOCK_ITEM.get());
                output.accept(ModBlocks.ALERT_BLOCK_ITEM.get());
                output.accept(ModBlocks.AMBIENT_CLOCK_BLOCK_ITEM.get());
                output.accept(ModBlocks.GOLDEN_BUTTON_ITEM.get());
                output.accept(ModBlocks.CREEPER_GOLD_BLOCK_ITEM.get());
                output.accept(ModBlocks.GLASS_LAYER_ITEM.get());
                output.accept(ModBlocks.BLACK_GLASS_LAYER_ITEM.get());
                output.accept(ModBlocks.WHITE_GLASS_LAYER_ITEM.get());
                output.accept(ModBlocks.GRAY_GLASS_LAYER_ITEM.get());
                output.accept(ModBlocks.GREEN_GLASS_LAYER_ITEM.get());
                output.accept(ModBlocks.YELLOW_GLASS_LAYER_ITEM.get());
                output.accept(ModBlocks.ORANGE_GLASS_LAYER_ITEM.get());
                output.accept(ModBlocks.RED_GLASS_LAYER_ITEM.get());
                output.accept(ModBlocks.BLUE_GLASS_LAYER_ITEM.get());
                output.accept(ModBlocks.MAGENTA_GLASS_LAYER_ITEM.get());
                output.accept(ModBlocks.PINK_GLASS_LAYER_ITEM.get());
                output.accept(ModBlocks.PURPLE_GLASS_LAYER_ITEM.get());
                output.accept(ModBlocks.BROWN_GLASS_LAYER_ITEM.get());
                output.accept(ModBlocks.LIGHT_GRAY_GLASS_LAYER_ITEM.get());
                output.accept(ModBlocks.LIME_GLASS_LAYER_ITEM.get());
                output.accept(ModBlocks.CYAN_GLASS_LAYER_ITEM.get());
                output.accept(ModBlocks.LIGHT_BLUE_GLASS_LAYER_ITEM.get());
                output.accept(ModBlocks.GLASS_LAYER_CLEAR_ITEM.get());
                output.accept(ModBlocks.BLACK_GLASS_LAYER_CLEAR_ITEM.get());
                output.accept(ModBlocks.WHITE_GLASS_LAYER_CLEAR_ITEM.get());
                output.accept(ModBlocks.GRAY_GLASS_LAYER_CLEAR_ITEM.get());
                output.accept(ModBlocks.GREEN_GLASS_LAYER_CLEAR_ITEM.get());
                output.accept(ModBlocks.YELLOW_GLASS_LAYER_CLEAR_ITEM.get());
                output.accept(ModBlocks.ORANGE_GLASS_LAYER_CLEAR_ITEM.get());
                output.accept(ModBlocks.RED_GLASS_LAYER_CLEAR_ITEM.get());
                output.accept(ModBlocks.BLUE_GLASS_LAYER_CLEAR_ITEM.get());
                output.accept(ModBlocks.MAGENTA_GLASS_LAYER_CLEAR_ITEM.get());
                output.accept(ModBlocks.PINK_GLASS_LAYER_CLEAR_ITEM.get());
                output.accept(ModBlocks.PURPLE_GLASS_LAYER_CLEAR_ITEM.get());
                output.accept(ModBlocks.BROWN_GLASS_LAYER_CLEAR_ITEM.get());
                output.accept(ModBlocks.LIGHT_GRAY_GLASS_LAYER_CLEAR_ITEM.get());
                output.accept(ModBlocks.LIME_GLASS_LAYER_CLEAR_ITEM.get());
                output.accept(ModBlocks.CYAN_GLASS_LAYER_CLEAR_ITEM.get());
                output.accept(ModBlocks.LIGHT_BLUE_GLASS_LAYER_CLEAR_ITEM.get());
                output.accept(ModBlocks.CHAIN_STUB_ITEM.get());
            }).build());


    public ThrivingBlocksMod(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        NaturesSpiritModLoaded = ModList.get().isLoaded("natures_spirit");

        ModBlocks.registerModBlocks();



        // Register the Deferred Register to the mod event bus so blocks get registered
        ModBlocks.BLOCKS.register(modEventBus);
        // Register the Deferred Register to the mod event bus so items get registered
        ModBlocks.ITEMS.register(modEventBus);

        ModBlocks.BLOCK_ENTITY_TYPES.register(modEventBus);

        CREATIVE_MODE_TABS.register(modEventBus);



        if (NaturesSpiritModLoaded) {
            NaturesSpiritModBlocks.BLOCKS.register(modEventBus);

            NaturesSpiritModBlocks.ITEMS.register(modEventBus);

            NatureModTab.CREATIVE_MODE_TABS.register(modEventBus);
        }

        ModSounds.register(modEventBus);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP");

        //Idk if this works.
        event.enqueueWork(() -> {
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(
                    ModBlocks.OLD_GROWTH_FERN.getId(), ModBlocks.POTTED_OLD_GROWTH_FERN
            );
        });
        event.enqueueWork(() -> {
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(
                    ModBlocks.OLD_GROWTH_GRASS.getId(), ModBlocks.POTTED_OLD_GROWTH_GRASS
            );
        });

        event.enqueueWork(() -> {
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(
                    ModBlocks.TINY_SHARP_GRASS.getId(), ModBlocks.POTTED_TINY_SHARP_GRASS
            );
        });
        event.enqueueWork(() -> {
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(
                    ModBlocks.SMALL_SHARP_GRASS.getId(), ModBlocks.POTTED_SMALL_SHARP_GRASS
            );
        });
        event.enqueueWork(() -> {
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(
                    ResourceLocation.withDefaultNamespace("short_grass"), ModBlocks.POTTED_SHORT_GRASS
            );
        });

        event.enqueueWork(() -> {
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(
                    ResourceLocation.withDefaultNamespace("redstone_torch"), ModBlocks.POTTED_REDSTONE_TORCH
            );
        });

        event.enqueueWork(() -> {
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(
                    ResourceLocation.withDefaultNamespace("torch"), ModBlocks.POTTED_TORCH
            );
        });

        event.enqueueWork(() -> {
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(
                    ResourceLocation.withDefaultNamespace("soul_torch"), ModBlocks.POTTED_SOUL_TORCH
            );
        });

        event.enqueueWork(() -> {
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(
                    ModBlocks.BUSH_FERN.getId(), ModBlocks.POTTED_BUSH_FERN
            );
        });

        event.enqueueWork(() -> {
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(
                    ResourceLocation.withDefaultNamespace("small_dripleaf"), ModBlocks.POTTED_SMALL_DRIPLEAF
            );
        });

        event.enqueueWork(() -> {
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(
                    ModBlocks.OLD_DEAD_BUSH_BLOCK.getId(), ModBlocks.POTTED_OLD_DEAD_BUSH
            );
        });

        event.enqueueWork(() -> {
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(
                    ModBlocks.MUDDY_DEAD_BUSH_BLOCK.getId(), ModBlocks.POTTED_MUDDY_DEAD_BUSH
            );
        });

        event.enqueueWork(() -> {
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(
                    ModBlocks.SHORT_SMALL_DRIPLEAF.getId(), ModBlocks.POTTED_SHORT_SMALL_DRIPLEAF
            );
        });



    }


}
