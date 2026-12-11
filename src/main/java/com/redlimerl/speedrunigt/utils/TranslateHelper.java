package com.redlimerl.speedrunigt.utils;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Language;

import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.util.function.BiConsumer;

public class TranslateHelper {

    public static String[] getLangFileNames() throws IOException, URISyntaxException {
        return ResourcesHelper.getResourceChildren("assets/speedrunigt/lang");
    }

    public static void setup(String langCode, BiConsumer<String, String> biConsumer, boolean englishOnly) {
        try {
            for (String langFileName : getLangFileNames()) {
                if (englishOnly && !langFileName.endsWith("en_us.json")) continue;

                if (!langFileName.endsWith(langCode + ".json")) continue;

                InputStream inputStream = TranslateHelper.class.getResourceAsStream(langFileName);
                if (inputStream != null) {
                    Language.load(inputStream, biConsumer);
                }
            }
        } catch (IOException | URISyntaxException e) {
            e.printStackTrace();
        }
    }

    public static void reload() {
        MinecraftClient.getInstance().reloadResources();
    }
}
