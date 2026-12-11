package com.redlimerl.speedrunigt.platform;

import com.redlimerl.speedrunigt.api.SpeedRunIGTApi;
import com.redlimerl.speedrunigt.api.SpeedRunIGTEntrypoint;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.forgespi.language.IModInfo;
import net.minecraftforge.forgespi.language.ModFileScanData;
import org.objectweb.asm.Type;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Forge replacement for Fabric Loader's {@code speedrunigt} entrypoint. */
public final class ForgeExtensionLoader {
    private static final Type ENTRYPOINT_ANNOTATION = Type.getType(SpeedRunIGTEntrypoint.class);
    private static List<Extension> extensions;

    private ForgeExtensionLoader() {}

    public static synchronized List<Extension> load() {
        if (extensions != null) return extensions;

        List<Extension> discovered = new ArrayList<>();
        Set<String> discoveredClasses = new HashSet<>();

        for (ModFileScanData scanData : ModList.get().getAllScanData()) {
            for (ModFileScanData.AnnotationData annotation : scanData.getAnnotations()) {
                if (!ENTRYPOINT_ANNOTATION.equals(annotation.annotationType())) continue;

                String className = annotation.clazz().getClassName();
                if (!discoveredClasses.add(className)) continue;

                String modId = resolveModId(scanData, annotation, className);
                ModContainer provider = ModList.get().getModContainerById(modId)
                        .orElseThrow(() -> new IllegalStateException(
                                "SpeedRunIGT extension " + className + " names unknown mod id " + modId));

                discovered.add(new Extension(instantiate(className), provider));
            }
        }

        extensions = List.copyOf(discovered);
        return extensions;
    }

    private static String resolveModId(ModFileScanData scanData,
                                       ModFileScanData.AnnotationData annotation,
                                       String className) {
        Object declaredModId = annotation.annotationData().get("modId");
        if (declaredModId instanceof String modId && !modId.isBlank()) return modId;

        List<IModInfo> mods = scanData.getIModInfoData().stream()
                .flatMap(fileInfo -> fileInfo.getMods().stream())
                .toList();
        if (mods.size() == 1) return mods.get(0).getModId();

        throw new IllegalStateException("SpeedRunIGT extension " + className
                + " must specify @SpeedRunIGTEntrypoint(modId = \"...\") because its jar declares "
                + mods.size() + " mods");
    }

    private static SpeedRunIGTApi instantiate(String className) {
        try {
            Class<?> extensionClass = Class.forName(className, true,
                    Thread.currentThread().getContextClassLoader());
            if (!SpeedRunIGTApi.class.isAssignableFrom(extensionClass)) {
                throw new IllegalStateException("SpeedRunIGT extension " + className
                        + " does not implement " + SpeedRunIGTApi.class.getName());
            }

            Constructor<?> constructor = extensionClass.getDeclaredConstructor();
            if (!Modifier.isPublic(extensionClass.getModifiers())
                    || !Modifier.isPublic(constructor.getModifiers())) {
                throw new IllegalStateException("SpeedRunIGT extension " + className
                        + " and its no-argument constructor must be public");
            }
            return (SpeedRunIGTApi) constructor.newInstance();
        } catch (ReflectiveOperationException | LinkageError exception) {
            throw new IllegalStateException("Failed to load SpeedRunIGT extension " + className, exception);
        }
    }

    public record Extension(SpeedRunIGTApi api, ModContainer provider) {}
}
