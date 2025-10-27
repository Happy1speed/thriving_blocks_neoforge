package net.happyspeed.thrivingblocks.util;

import net.happyspeed.thrivingblocks.ThrivingBlocksMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> SHORT_SMALL_DRIPLEAF_PLACEABLE = TagKey.create(
                Registries.BLOCK,
                ResourceLocation.fromNamespaceAndPath(ThrivingBlocksMod.MODID, "short_small_dripleaf_placeable")
        );

        public static final TagKey<Block> CANCELS_ABOVE_TREE_GROWTH = TagKey.create(
                Registries.BLOCK,
                ResourceLocation.fromNamespaceAndPath(ThrivingBlocksMod.MODID, "cancels_above_tree_growth")
        );

        public static final TagKey<Block> NETHER_WART_PLANTABLE_ON = TagKey.create(
                Registries.BLOCK,
                ResourceLocation.fromNamespaceAndPath(ThrivingBlocksMod.MODID, "nether_wart_plantable_on")
        );

    }
}


