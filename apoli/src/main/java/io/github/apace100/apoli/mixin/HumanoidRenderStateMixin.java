package io.github.apace100.apoli.mixin;

import io.github.apace100.apoli.access.HumanoidRenderStateElytraPowerData;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.Optional;

@Mixin(HumanoidRenderState.class)
public class HumanoidRenderStateMixin implements HumanoidRenderStateElytraPowerData {

    @Unique
    private boolean apoli$hasElytraPower;
    @Unique
    private Optional<Identifier> apoli$elytraTextureOverride;
    @Unique
    private boolean apoli$elytraPowerRendersElytra;

    @Override
    public boolean apoli$getHasElytraPower() {
        return this.apoli$hasElytraPower;
    }

    @Override
    public boolean apoli$getElytraPowerRendersElytra() {
        return this.apoli$elytraPowerRendersElytra;
    }

    @Override
    public Optional<Identifier> apoli$getElytraTextureOverride() {
        return this.apoli$elytraTextureOverride;
    }

    @Override
    public void apoli$setElytraPowerData(boolean has, boolean render, Optional<Identifier> texture) {
        apoli$elytraPowerRendersElytra = render;
        apoli$hasElytraPower = has;
        apoli$elytraTextureOverride = texture;
    }
}
