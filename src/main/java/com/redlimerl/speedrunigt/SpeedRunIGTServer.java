package com.redlimerl.speedrunigt;

import com.redlimerl.speedrunigt.instance.GameInstance;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;

public class SpeedRunIGTServer {
    public static void initializeServer() {
        GameInstance.createInstance();
    }

    public static void onServerStarting(ServerStartingEvent event) {
        SpeedRunIGT.DEDICATED_SERVER = event.getServer();
    }

    public static void onServerStopped(ServerStoppedEvent event) {
        SpeedRunIGT.DEDICATED_SERVER = null;
    }
}
