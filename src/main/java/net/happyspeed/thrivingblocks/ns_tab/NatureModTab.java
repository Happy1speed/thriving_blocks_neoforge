package net.happyspeed.thrivingblocks.ns_tab;

import net.happyspeed.thrivingblocks.ThrivingBlocksMod;
import net.happyspeed.thrivingblocks.block.ModBlocks;
import net.happyspeed.thrivingblocks.block.NaturesSpiritModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import static net.happyspeed.thrivingblocks.ThrivingBlocksMod.MODID;

public class NatureModTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> THRIVING_BLOCKS_NATURES_SPIRIT_GROUP = CREATIVE_MODE_TABS.register("thrivingblocksnaturespirit", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemgroup.thrivingblocksnaturespirit"))
            .withTabsBefore(ThrivingBlocksMod.THRIVING_BLOCKS_MISC_GROUP.getId())
            .icon(() -> ModBlocks.ALERT_BLOCK_ITEM.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(ModBlocks.AZURE_DIMENSIONAL_STONE_BLOCK_ITEM.get());
               output.accept(NaturesSpiritModBlocks.COBBLED_PINK_SANDSTONE_ITEM.get());
               output.accept(NaturesSpiritModBlocks.COBBLED_CHERT_BLOCK_ITEM.get());
               output.accept(NaturesSpiritModBlocks.NATURAL_TRAVERTINE_BLOCK_ITEM.get());
               output.accept(NaturesSpiritModBlocks.DIRECTIONAL_TRAVERTINE_TILES_ITEM.get());
               output.accept(NaturesSpiritModBlocks.PURE_SANDY_SOIL_BLOCK_ITEM.get());
               output.accept(NaturesSpiritModBlocks.ROCKY_SANDY_SOIL_BLOCK_ITEM.get());
               output.accept(NaturesSpiritModBlocks.GRASSY_SANDY_SOIL_BLOCK_ITEM.get());
               output.accept(NaturesSpiritModBlocks.GRASSY_PINK_SAND_BLOCK_ITEM.get());
               output.accept(NaturesSpiritModBlocks.GRASSY_PINK_SANDSTONE_BLOCK_ITEM.get());
               output.accept(NaturesSpiritModBlocks.GRASSY_CHERT_BLOCK_ITEM.get());
               output.accept(NaturesSpiritModBlocks.RED_MOSSY_TRAVERTINE_BRICKS_BLOCK_ITEM.get());
               output.accept(NaturesSpiritModBlocks.RED_MOSSY_TRAVERTINE_BRICKS_SLAB_ITEM.get());
               output.accept(NaturesSpiritModBlocks.RED_MOSSY_TRAVERTINE_BRICKS_STAIRS_ITEM.get());
               output.accept(NaturesSpiritModBlocks.RED_MOSSY_TRAVERTINE_BRICKS_WALL_ITEM.get());
               output.accept(NaturesSpiritModBlocks.RED_MOSSY_COBBLED_TRAVERTINE_BLOCK_ITEM.get());
               output.accept(NaturesSpiritModBlocks.RED_MOSSY_COBBLED_TRAVERTINE_STAIRS_ITEM.get());
               output.accept(NaturesSpiritModBlocks.RED_MOSSY_COBBLED_TRAVERTINE_SLAB_ITEM.get());
               output.accept(NaturesSpiritModBlocks.RED_MOSSY_COBBLED_TRAVERTINE_WALL_ITEM.get());
               output.accept(NaturesSpiritModBlocks.FLAT_RED_MOSS_CARPET_BLOCK_ITEM.get());
               output.accept(NaturesSpiritModBlocks.RED_MOSS_GRASS_BLOCK_ITEM.get());
               output.accept(NaturesSpiritModBlocks.RED_MOSS_VINES_BLOCK_ITEM.get());
               output.accept(NaturesSpiritModBlocks.RED_MOSSY_COBBLESTONE_BLOCK_ITEM.get());
               output.accept(NaturesSpiritModBlocks.RED_MOSSY_COBBLESTONE_SLAB_ITEM.get());
               output.accept(NaturesSpiritModBlocks.RED_MOSSY_COBBLESTONE_STAIRS_ITEM.get());
               output.accept(NaturesSpiritModBlocks.RED_MOSSY_COBBLESTONE_WALL_ITEM.get());
               output.accept(NaturesSpiritModBlocks.RED_MOSSY_STONE_BRICKS_BLOCK_ITEM.get());
               output.accept(NaturesSpiritModBlocks.RED_MOSSY_STONE_BRICKS_SLAB_ITEM.get());
               output.accept(NaturesSpiritModBlocks.RED_MOSSY_STONE_BRICKS_STAIRS_ITEM.get());
               output.accept(NaturesSpiritModBlocks.RED_MOSSY_STONE_BRICKS_WALL_ITEM.get());
               output.accept(NaturesSpiritModBlocks.NEAT_LUSH_FERN_ITEM.get());
               output.accept(NaturesSpiritModBlocks.NEAT_LARGE_LUSH_FERN_ITEM.get());
               output.accept(NaturesSpiritModBlocks.NEAT_FLAXEN_FERN_ITEM.get());
               output.accept(NaturesSpiritModBlocks.NEAT_LARGE_FLAXEN_FERN_ITEM.get());
               output.accept(NaturesSpiritModBlocks.NEAT_SEDGE_GRASS_ITEM.get());
               output.accept(NaturesSpiritModBlocks.NEAT_TALL_SEDGE_GRASS_ITEM.get());
            }).build());
}
