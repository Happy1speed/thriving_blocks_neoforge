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

public class AlertBlockEntity extends BlockEntity {


    public AlertBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlocks.ALERT_BLOCK_ENTITY.get(), pos, state);
    }

    int soundTime = 49;

    public static void tick(Level level, BlockPos pos, BlockState state, AlertBlockEntity entity) {
        if (!level.isClientSide) {
            if (level instanceof ServerLevel serverLevel) {
                if (entity.soundTime < 55) {
                    entity.soundTime++;
                }
                if (entity.soundTime >= 50 && level.getSignal(pos, Direction.DOWN) > 0) {
                    serverLevel.playSound(
                            null,
                            pos,
                            ModSounds.ALARM_ONE_SOUND.get(),
                            SoundSource.BLOCKS,
                            7.0F,
                            0.9f
                    );
                    entity.soundTime = 0;
                }
            }
        }
    }

}
