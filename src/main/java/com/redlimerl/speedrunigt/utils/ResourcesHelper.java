package com.redlimerl.speedrunigt.utils;

import com.google.common.collect.Lists;
import com.redlimerl.speedrunigt.SpeedRunIGT;
import net.minecraftforge.fml.ModList;

import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.stream.Stream;

public class ResourcesHelper {
    public static String[] getResourceChildren(String path) throws IOException, URISyntaxException {
        ArrayList<String> list = Lists.newArrayList();
        var modFileInfo = ModList.get().getModFileById(SpeedRunIGT.MOD_ID);
        if (modFileInfo == null) return new String[0];

        Path directory = modFileInfo.getFile().findResource(path);
        if (!Files.isDirectory(directory)) return new String[0];

        try (Stream<Path> children = Files.list(directory)) {
            children.filter(Files::isRegularFile)
                    .map(child -> "/" + path + "/" + child.getFileName())
                    .forEach(list::add);
        }
        return list.toArray(new String[0]);
    }

    public static InputStream toStream(String resource) {
        return ResourcesHelper.class.getResourceAsStream(resource);
    }
}
