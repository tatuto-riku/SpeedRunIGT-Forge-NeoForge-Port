package com.redlimerl.speedrunigt.platform;

import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.fml.loading.FMLPaths;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

/**
 * Small boundary around Forge loader APIs. Keeping loader access here makes a
 * future NeoForge module substantially easier to add.
 */
public final class ForgePlatform {
    private ForgePlatform() {}

    public static Path gameDir() {
        return FMLPaths.GAMEDIR.get();
    }

    public static Path configDir() {
        return FMLPaths.CONFIGDIR.get();
    }

    public static boolean isDevelopmentEnvironment() {
        return !FMLLoader.isProduction();
    }

    public static Optional<? extends ModContainer> getModContainer(String modId) {
        return ModList.get().getModContainerById(modId);
    }

    public static boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }

    public static List<String> loadedModIds() {
        return ModList.get().getMods().stream().map(info -> info.getModId()).toList();
    }
}
