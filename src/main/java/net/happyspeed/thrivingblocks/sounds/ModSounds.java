package net.happyspeed.thrivingblocks.sounds;

import net.happyspeed.thrivingblocks.ThrivingBlocksMod;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, ThrivingBlocksMod.MODID);

    public static final SoundType GRASSY_DEEPSLATE_SOUND_TYPE = new SoundType(
            1.0F, // volume
            1.0F, // pitch
            SoundEvents.DEEPSLATE_BREAK,
            SoundEvents.GRASS_STEP,
            SoundEvents.DEEPSLATE_PLACE,
            SoundEvents.DEEPSLATE_HIT,
            SoundEvents.GRASS_FALL
    );

    public static final SoundType GRASSY_STONE_SOUND_TYPE = new SoundType(
            1.0F, // volume
            1.0F, // pitch
            SoundEvents.STONE_BREAK,
            SoundEvents.GRASS_STEP,
            SoundEvents.STONE_PLACE,
            SoundEvents.STONE_HIT,
            SoundEvents.GRASS_FALL
    );

    public static final SoundType GRASSY_CLAY_SOUND_TYPE = new SoundType(
            1.0F, // volume
            1.0F, // pitch
            SoundEvents.GRAVEL_BREAK,
            SoundEvents.GRASS_STEP,
            SoundEvents.GRAVEL_PLACE,
            SoundEvents.GRAVEL_HIT,
            SoundEvents.GRASS_FALL
    );

    public static final SoundType GRASSY_MUD_SOUND_TYPE = new SoundType(
            1.0F, // volume
            1.0F, // pitch
            SoundEvents.MUD_BREAK,
            SoundEvents.GRASS_STEP,
            SoundEvents.MUD_PLACE,
            SoundEvents.MUD_HIT,
            SoundEvents.GRASS_FALL
    );

    public static final SoundType GRASSY_PACKED_MUD_SOUND_TYPE = new SoundType(
            1.0F, // volume
            1.0F, // pitch
            SoundEvents.PACKED_MUD_BREAK,
            SoundEvents.GRASS_STEP,
            SoundEvents.PACKED_MUD_PLACE,
            SoundEvents.PACKED_MUD_HIT,
            SoundEvents.GRASS_FALL
    );


    public static final SoundType GRASSY_SAND_SOUND_TYPE = new SoundType(
            1.0F, // volume
            1.0F, // pitch
            SoundEvents.SAND_BREAK,
            SoundEvents.GRASS_STEP,
            SoundEvents.SAND_PLACE,
            SoundEvents.SAND_HIT,
            SoundEvents.GRASS_FALL
    );

    public static final SoundType GRASSY_SOUL_SAND_SOUND_TYPE = new SoundType(
            1.0F, // volume
            1.0F, // pitch
            SoundEvents.SOUL_SAND_BREAK,
            SoundEvents.GRASS_STEP,
            SoundEvents.SOUL_SAND_PLACE,
            SoundEvents.SOUL_SAND_HIT,
            SoundEvents.GRASS_FALL
    );

    public static final Supplier<SoundEvent> ALARM_ONE_SOUND = registerSound("alarm_one_sound");

    public static final Supplier<SoundEvent> AMBIENT_CLOCK_SOUND =
            SOUND_EVENTS.register("clock_tick_tock_sound",
                    () -> SoundEvent.createVariableRangeEvent(
                            ResourceLocation.fromNamespaceAndPath(ThrivingBlocksMod.MODID, "clock_tick_tock_sound")));



    private static Supplier<SoundEvent> registerSound(String name) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(ThrivingBlocksMod.MODID, name);
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(id));
    }

    public static void register(IEventBus bus) {
        SOUND_EVENTS.register(bus);
    }
}

