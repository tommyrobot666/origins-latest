package io.github.apace100.apoli.access;

import net.minecraft.resources.Identifier;

import java.util.Optional;

public interface HumanoidRenderStateElytraPowerData {
    boolean apoli$getHasElytraPower();
    boolean apoli$getElytraPowerRendersElytra();
    Optional<Identifier> apoli$getElytraTextureOverride();
    void apoli$setElytraPowerData(boolean has, boolean render, Optional<Identifier> texture);
}
