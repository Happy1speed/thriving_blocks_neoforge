package net.happyspeed.thrivingblocks.mixin;


import net.happyspeed.thrivingblocks.util.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Random;

@Mixin(SaplingBlock.class)
public class GrowingBlockMixin {
    @Inject(method = "randomTick", at=@At(value = "HEAD"), cancellable = true)
    private void cancelGrowth(BlockState state, ServerLevel level, BlockPos pos, RandomSource random, CallbackInfo ci) {
        if (level.getBlockState(new BlockPos(pos.getX(), pos.getY() - 1, pos.getZ())).is(ModTags.Blocks.CANCELS_ABOVE_TREE_GROWTH)) {
            ci.cancel();
        }
    }
}
