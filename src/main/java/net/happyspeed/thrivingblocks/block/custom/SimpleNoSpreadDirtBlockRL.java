package net.happyspeed.thrivingblocks.block.custom;


import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.block.SnowyDirtBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.lighting.LightEngine;

public abstract class SimpleNoSpreadDirtBlockRL extends SnowyDirtBlock {

    ResourceLocation baseMaterial;
    boolean canBeWaterlogged;

    public SimpleNoSpreadDirtBlockRL(Properties p_53685_, ResourceLocation baseMat, boolean canBeWaterlogged) {
        super(p_53685_);
        this.baseMaterial = baseMat;
        this.canBeWaterlogged = canBeWaterlogged;
    }

    public BlockState getSoilState() {
        return BuiltInRegistries.BLOCK
                .get(baseMaterial)
                .defaultBlockState();
    }

    private static boolean canBeGrass(BlockState state, LevelReader levelReader, BlockPos pos, boolean canBeWaterlogged) {
        BlockPos blockpos = pos.above();
        BlockState blockstate = levelReader.getBlockState(blockpos);
        if (blockstate.is(Blocks.SNOW) && (Integer)blockstate.getValue(SnowLayerBlock.LAYERS) == 1) {
            return true;
        } else if (blockstate.getFluidState().getAmount() == 8 && !canBeWaterlogged) {
            return false;
        } else {
            int i = LightEngine.getLightBlockInto(levelReader, state, pos, blockstate, blockpos, Direction.UP, blockstate.getLightBlock(levelReader, blockpos));
            return i < levelReader.getMaxLightLevel();
        }
    }

    protected abstract MapCodec<? extends SimpleNoSpreadDirtBlockRL> codec();

    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!canBeGrass(state, level, pos, this.canBeWaterlogged)) {
            if (!level.isAreaLoaded(pos, 1)) {
                return;
            }

            level.setBlockAndUpdate(pos, getSoilState());
        }

    }
}
