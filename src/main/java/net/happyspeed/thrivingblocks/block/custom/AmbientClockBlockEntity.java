package net.happyspeed.thrivingblocks.block.custom;


import net.happyspeed.thrivingblocks.block.ModBlocks;
import net.happyspeed.thrivingblocks.sounds.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class AmbientClockBlockEntity extends BlockEntity {


    public AmbientClockBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlocks.AMBIENT_CLOCK_BLOCK_ENTITY.get(), pos, state);
    }

    int soundTime = 279;

    public static void tick(Level level, BlockPos pos, BlockState state, AmbientClockBlockEntity entity) {
        if (!level.isClientSide) {
            if (level instanceof ServerLevel serverLevel) {
                if (entity.soundTime < 300) {
                    entity.soundTime++;
                }
                if (entity.soundTime >= 280 && level.getSignal(pos, Direction.DOWN) > 0) {
                    serverLevel.playSound(
                            null,
                            pos,
                            ModSounds.AMBIENT_CLOCK_SOUND.get(),
                            SoundSource.BLOCKS,
                            0.5F,
                            1.0f
                    );
                    entity.soundTime = 0;
                }
            }
        }
    }

}
