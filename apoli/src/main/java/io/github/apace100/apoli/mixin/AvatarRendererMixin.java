package io.github.apace100.apoli.mixin;

import io.github.apace100.apoli.access.HumanoidRenderStateElytraPowerData;
import io.github.apace100.apoli.component.PowerHolderComponent;
import io.github.apace100.apoli.power.type.ElytraFlightPowerType;
import net.minecraft.client.entity.ClientAvatarEntity;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;

@Mixin(AvatarRenderer.class)
public class AvatarRendererMixin {
    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V", at=@At("RETURN"))
    <AvatarlikeEntity extends Avatar & ClientAvatarEntity> void addElytraPowerData(AvatarlikeEntity entity, AvatarRenderState state, float partialTicks, CallbackInfo ci){
        if (PowerHolderComponent.hasPowerType(entity, ElytraFlightPowerType.class)) {
            ((HumanoidRenderStateElytraPowerData) state).apoli$setElytraPowerData(true,
                    PowerHolderComponent.hasPowerType(entity, ElytraFlightPowerType.class, ElytraFlightPowerType::shouldRenderElytra),
                    PowerHolderComponent.getPowerTypes(entity, ElytraFlightPowerType.class)
                            .stream()
                            .findFirst()
                            .flatMap(ElytraFlightPowerType::getTextureLocation));
        } else {
            ((HumanoidRenderStateElytraPowerData) state).apoli$setElytraPowerData(false,false, Optional.empty());
        }
    }
}
