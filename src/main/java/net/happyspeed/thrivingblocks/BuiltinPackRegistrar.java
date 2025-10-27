package net.happyspeed.thrivingblocks;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.loading.moddiscovery.ModFile;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforgespi.locating.IModFile;

import java.nio.file.Files;
import java.nio.file.Path;

@EventBusSubscriber(modid = ThrivingBlocksMod.MODID)
public class BuiltinPackRegistrar {

    @SubscribeEvent
    public static void onAddPackFinders(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.SERVER_DATA) {
            if (ModList.get().isLoaded("natures_spirit")) {
                ResourceLocation packLocation = ResourceLocation.fromNamespaceAndPath(ThrivingBlocksMod.MODID, "resourcepacks/natures_spirit_compat_recipes");
                event.addPackFinders(
                        packLocation,
                        PackType.SERVER_DATA,
                        Component.literal("NS compat recipes"),
                        PackSource.BUILT_IN,
                        true,
                        Pack.Position.TOP
                );
            }
        }
        if (event.getPackType() == PackType.CLIENT_RESOURCES) {
            if (ModList.get().isLoaded("natures_spirit")) {
                ResourceLocation packLocation = ResourceLocation.fromNamespaceAndPath(ThrivingBlocksMod.MODID, "resourcepacks/natures_spirit_compat_resources");
                event.addPackFinders(
                        packLocation,
                        PackType.CLIENT_RESOURCES,
                        Component.literal("NS compat resources"),
                        PackSource.BUILT_IN,
                        true,
                        Pack.Position.TOP
                );
            }
        }
    }
}

