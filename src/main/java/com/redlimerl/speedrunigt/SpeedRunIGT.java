package com.redlimerl.speedrunigt;

import com.google.common.collect.Sets;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.redlimerl.speedrunigt.api.CategoryConditionRegisterHelper;
import com.redlimerl.speedrunigt.api.SpeedRunIGTApi;
import com.redlimerl.speedrunigt.impl.CategoryRegistryImpl;
import com.redlimerl.speedrunigt.impl.ConditionsRegistryImpl;
import com.redlimerl.speedrunigt.option.SpeedRunOption;
import com.redlimerl.speedrunigt.platform.ForgeExtensionLoader;
import com.redlimerl.speedrunigt.platform.ForgePlatform;
import com.redlimerl.speedrunigt.timer.category.CustomCategoryManager;
import com.redlimerl.speedrunigt.timer.category.RunCategory;
import com.redlimerl.speedrunigt.timer.category.condition.CategoryCondition;
import com.redlimerl.speedrunigt.timer.packet.TimerPackets;
import com.redlimerl.speedrunigt.utils.FontIdentifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.Identifier;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.common.MinecraftForge;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.List;

@SuppressWarnings("ResultOfMethodCallIgnored")
@Mod(SpeedRunIGT.MOD_ID)
public class SpeedRunIGT {

    public static final String MOD_ID = "speedrunigt";
    public static final String PORT_NAME = "SpeedRunIGT Forge Port";
    public static final String PORT_REPOSITORY_URL = "https://github.com/tatuto-riku/SpeedRunIGT-Forge-NeoForge-Port";
    public static final String PORT_ISSUES_URL = PORT_REPOSITORY_URL + "/issues";
    public static final String PORT_RELEASES_URL = PORT_REPOSITORY_URL + "/releases";
    public static final String UPSTREAM_REPOSITORY_URL = "https://github.com/RedLime/SpeedRunIGT";
    public static final String UPSTREAM_SUPPORT_URL = "https://ko-fi.com/redlimerl";
    private static boolean isInitialized = false;
    public static boolean isInitialized() { return isInitialized; }
    public static boolean IS_CLIENT_SIDE = false;
    public static boolean IS_DEBUG_MODE = ForgePlatform.isDevelopmentEnvironment();
    public static MinecraftServer DEDICATED_SERVER = null;

    public static String DEBUG_DATA = "";
    public static String MOD_VERSION;
    public static HashMap<Identifier, FontIdentifier> FONT_MAPS = new HashMap<>();

    public static final Gson GSON = new GsonBuilder().serializeNulls().disableHtmlEscaping().create();
    public static final Gson PRETTY_GSON = new GsonBuilder().setPrettyPrinting().serializeNulls().create();
    public static final Path FONT_PATH = getGlobalPath().resolve("fonts");

    public static Path getMainPath() {
        return ForgePlatform.gameDir().resolve(MOD_ID);
    }
    public static Path getGlobalPath() { return new File(System.getProperty("user.home").replace("\\", "/"), SpeedRunIGT.MOD_ID).toPath(); }
    public static Path getRecordsPath() { return getGlobalPath().resolve("records"); }

    public static final Set<ModContainer> API_PROVIDERS = Sets.newHashSet();
    public static List<ForgeExtensionLoader.Extension> API_EXTENSIONS = List.of();

    static {
        getMainPath().toFile().mkdirs();
        getGlobalPath().toFile().mkdirs();
        getRecordsPath().toFile().mkdirs();
        FONT_PATH.toFile().mkdirs();

        //Delete all old timer data
        File oldWorlds = getMainPath().resolve("worlds").toFile();
        if (oldWorlds.exists()) {
            try {
                FileUtils.deleteDirectory(oldWorlds);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public SpeedRunIGT() {
        initialize();
        if (FMLEnvironment.dist == Dist.CLIENT) {
            SpeedRunIGTClient.initializeClient();
            FMLJavaModLoadingContext.get().getModEventBus().addListener(SpeedRunIGTClient::registerKeyMappings);
        } else {
            SpeedRunIGTServer.initializeServer();
            MinecraftForge.EVENT_BUS.addListener(SpeedRunIGTServer::onServerStarting);
            MinecraftForge.EVENT_BUS.addListener(SpeedRunIGTServer::onServerStopped);
        }
    }

    private void initialize() {
        MOD_VERSION = ForgePlatform.getModContainer(MOD_ID)
                .map(container -> container.getModInfo().getVersion().toString())
                .orElse("Unknown+Unknown");

        // init default categories
        new CategoryRegistryImpl().registerCategories().forEach(RunCategory::registerCategory);
        CategoryCondition.registerCondition(new ConditionsRegistryImpl().registerConditions());

        // Discover Forge API extensions before options and custom categories
        // are initialized, matching Fabric's "speedrunigt" entrypoint timing.
        API_EXTENSIONS = ForgeExtensionLoader.load();
        for (ForgeExtensionLoader.Extension extension : API_EXTENSIONS) {
            SpeedRunIGTApi api = extension.api();

            RunCategory singleCategory = api.registerCategory();
            if (singleCategory != null) RunCategory.registerCategory(singleCategory);

            Collection<RunCategory> multipleCategories = api.registerCategories();
            if (multipleCategories != null) multipleCategories.forEach(RunCategory::registerCategory);

            Map<String, CategoryConditionRegisterHelper> multipleConditions = api.registerConditions();
            if (multipleConditions != null) CategoryCondition.registerCondition(multipleConditions);

            API_PROVIDERS.add(extension.provider());
        }

        // Load speedrun options
        SpeedRunOption.init();

        // Custom Json Category initialize
        CustomCategoryManager.init();

        // End initializing
        isInitialized = true;

        // Set properties
        System.setProperty("speedrunigt.version", MOD_VERSION.split("\\+")[0]);
        System.setProperty("speedrunigt.record", "");

        // Update checking
        SpeedRunIGTUpdateChecker.checkUpdate();

        // Initializing packets
        TimerPackets.init();
    }

    private static final Logger LOGGER = LogManager.getLogger("SpeedRunIGT");
    public static void debug(Object obj) {
        if (IS_DEBUG_MODE) LOGGER.info(obj);
    }
    public static void error(Object obj) { LOGGER.error(obj); }
}
//Void was here :)
