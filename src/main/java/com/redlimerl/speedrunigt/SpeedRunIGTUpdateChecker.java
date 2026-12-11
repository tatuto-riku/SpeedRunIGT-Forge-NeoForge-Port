package com.redlimerl.speedrunigt;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.redlimerl.speedrunigt.utils.VersionHelper;

import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class SpeedRunIGTUpdateChecker {
    public enum UpdateStatus { NONE, UNKNOWN, UPDATED, OUTDATED }
    public static UpdateStatus UPDATE_STATUS = UpdateStatus.NONE;
    public static String UPDATE_URL = "";
    public static String UPDATE_VERSION = "0.0";

    public static void checkUpdate() {
        if (UPDATE_STATUS != UpdateStatus.NONE) {
            return;
        }
        new Thread(() -> {
            try {
                URL u = new URL("https://api.github.com/repos/tatuto-riku/SpeedRunIGT-Forge-NeoForge-Port/releases");
                HttpURLConnection c = (HttpURLConnection) u.openConnection();

                c.setConnectTimeout(10000);
                c.setReadTimeout(10000);

                InputStreamReader r = new InputStreamReader(c.getInputStream(), StandardCharsets.UTF_8);
                JsonElement jsonElement = JsonParser.parseReader(r);
                if (jsonElement.getAsJsonArray().size() == 0) {
                    UPDATE_STATUS = UpdateStatus.UNKNOWN;
                } else {
                    for (JsonElement element : jsonElement.getAsJsonArray()) {
                        JsonObject versionData = element.getAsJsonObject();
                        if (!versionData.get("prerelease").getAsBoolean()) {
                            for (JsonElement asset : versionData.get("assets").getAsJsonArray()) {
                                JsonObject assetData = asset.getAsJsonObject();
                                String versionName = assetData.get("name").getAsString();
                                String targetVersionName = extractVersion(versionName);
                                String currentVersionName = SpeedRunIGT.MOD_VERSION.split("\\+")[0];
                                String currentMCVersionName = SpeedRunIGT.MOD_VERSION.split("\\+")[1];
                                if (targetVersionName != null && versionName.endsWith(currentMCVersionName + ".jar") &&
                                        isOutdatedVersion(targetVersionName, currentVersionName) && isOutdatedVersion(targetVersionName, UPDATE_VERSION)) {
                                    UPDATE_STATUS = UpdateStatus.OUTDATED;
                                    UPDATE_URL = assetData.get("browser_download_url").getAsString();
                                    UPDATE_VERSION = targetVersionName;
                                }
                            }
                        }
                    }

                    if (UPDATE_STATUS == UpdateStatus.NONE) {
                        UPDATE_STATUS = UpdateStatus.UPDATED;
                    }
                }
            } catch (Exception e) {
                UPDATE_STATUS = UpdateStatus.UNKNOWN;
            }
        }).start();
    }

    private static boolean isOutdatedVersion(String foundVersion, String currentVersion) {
        int baseComparison = VersionHelper.compare(baseVersion(currentVersion), baseVersion(foundVersion));
        if (baseComparison != 0) return baseComparison < 0;
        return forgeRevision(currentVersion) < forgeRevision(foundVersion);
    }

    private static String extractVersion(String assetName) {
        String prefix = "SpeedRunIGT-";
        int minecraftSeparator = assetName.indexOf('+');
        if (!assetName.startsWith(prefix) || minecraftSeparator <= prefix.length()) return null;
        return assetName.substring(prefix.length(), minecraftSeparator);
    }

    private static String baseVersion(String version) {
        int forgeSuffix = version.indexOf("-forge.");
        return forgeSuffix < 0 ? version : version.substring(0, forgeSuffix);
    }

    private static int forgeRevision(String version) {
        int forgeSuffix = version.indexOf("-forge.");
        if (forgeSuffix < 0) return 0;
        try {
            return Integer.parseInt(version.substring(forgeSuffix + "-forge.".length()));
        } catch (NumberFormatException ignored) {
            return 0;
        }
    }
}
