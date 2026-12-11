package com.redlimerl.speedrunigt;

import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.fml.loading.LoadingModList;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

public class SpeedRunIGTMixinPlugin implements IMixinConfigPlugin {

    private boolean isUsingMod(String modId) {
        LoadingModList loadingMods = FMLLoader.getLoadingModList();
        return loadingMods != null && loadingMods.getModFileById(modId) != null;
    }

    @Override
    public void onLoad(String mixinPackage) {}

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        // Forge 1.20.1 Embeddium and Rubidium both retain Sodium's package for
        // OptionImpl, so the upstream integration works for either fork.
        return !targetClassName.startsWith("me.jellysquid.mods.sodium")
                || this.isUsingMod("embeddium")
                || this.isUsingMod("rubidium");
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}

}
