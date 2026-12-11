package com.redlimerl.speedrunigt;

import com.redlimerl.speedrunigt.api.OptionButtonFactory;
import com.redlimerl.speedrunigt.api.SpeedRunIGTApi;
import com.redlimerl.speedrunigt.impl.OptionButtonsImpl;
import com.redlimerl.speedrunigt.instance.GameInstance;
import com.redlimerl.speedrunigt.option.SpeedRunOption;
import com.redlimerl.speedrunigt.platform.NeoForgeExtensionLoader;
import com.redlimerl.speedrunigt.timer.TimerDrawer;
import com.redlimerl.speedrunigt.utils.FontUtils;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

import java.util.Collection;

public class SpeedRunIGTClient {
    public static TimerDrawer TIMER_DRAWER = new TimerDrawer(true);

    public static KeyBinding timerResetKeyBinding;
    public static KeyBinding timerStopKeyBinding;
    public static boolean isInitialized = false;

    public static void initializeClient() {
        // init default option buttons
        SpeedRunOption.addOptionButtonFactories(new OptionButtonsImpl().createOptionButtons().toArray(new OptionButtonFactory[0]));

        // Register client option controls supplied by NeoForge API extensions.
        for (NeoForgeExtensionLoader.Extension extension : SpeedRunIGT.API_EXTENSIONS) {
            SpeedRunIGTApi api = extension.api();

            OptionButtonFactory singleFactory = api.createOptionButton();
            if (singleFactory != null) SpeedRunOption.addOptionButtonFactories(singleFactory);

            Collection<OptionButtonFactory> multipleFactories = api.createOptionButtons();
            if (multipleFactories != null) {
                SpeedRunOption.addOptionButtonFactories(multipleFactories.toArray(new OptionButtonFactory[0]));
            }
        }

        // End initializing
        isInitialized = true;

        // Key Bindings initialize
        timerResetKeyBinding = new KeyBinding(
                "speedrunigt.controls.start_timer",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_U,
                "speedrunigt.title.options"
        );
        timerStopKeyBinding = new KeyBinding(
                "speedrunigt.controls.stop_timer",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_I,
                "speedrunigt.title.options"
        );

        // Add default fonts
        FontUtils.copyDefaultFonts();

        SpeedRunIGT.IS_CLIENT_SIDE = true;

        GameInstance.createInstance();
    }

    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(timerResetKeyBinding);
        event.register(timerStopKeyBinding);
    }
}
