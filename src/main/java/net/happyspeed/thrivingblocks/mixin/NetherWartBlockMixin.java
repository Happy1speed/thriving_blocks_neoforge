package net.happyspeed.thrivingblocks.mixin;


import net.happyspeed.thrivingblocks.util.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.NetherWartBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(NetherWartBlock.class)
public class NetherWartBlockMixin {
    @Inject(method = "mayPlaceOn", at=@At(value = "HEAD"), cancellable = true)
    private void plantInject(BlockState state, BlockGetter level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if (state.is(ModTags.Blocks.NETHER_WART_PLANTABLE_ON)) {
            cir.setReturnValue(true);
        }
    }
}
