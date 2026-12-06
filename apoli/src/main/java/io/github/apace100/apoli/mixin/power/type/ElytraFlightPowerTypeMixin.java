//TODO undo wasting over an hour on something that didn't even work

package io.github.apace100.apoli.mixin.power.type;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import io.github.apace100.apoli.Apoli;
import io.github.apace100.apoli.access.HumanoidRenderStateElytraPowerData;
import net.minecraft.client.renderer.entity.layers.WingsLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WingsLayer.class)
public abstract class ElytraFlightPowerTypeMixin {

	@ModifyExpressionValue(method = "Lnet/minecraft/client/renderer/entity/layers/WingsLayer;submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/HumanoidRenderState;FF)V", at = @At(value = "INVOKE", target = "Ljava/util/Optional;isEmpty()Z"))
	private <S extends HumanoidRenderState> boolean apoli$wearingElytraProxy(boolean original, @Local final S state) {
		Apoli.LOGGER.warn(11111);
		return original
			|| (((HumanoidRenderStateElytraPowerData) state).apoli$getHasElytraPower() && ((HumanoidRenderStateElytraPowerData) state).apoli$getElytraPowerRendersElytra());
	}

	@Inject(method = "Lnet/minecraft/client/renderer/entity/layers/WingsLayer;getPlayerElytraTexture(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)Lnet/minecraft/resources/Identifier;", at = @At("RETURN"))
	private static void apoli$overrideElytraTexture(HumanoidRenderState state, CallbackInfoReturnable<Identifier> cir) {
        if (((HumanoidRenderStateElytraPowerData) state).apoli$getHasElytraPower()) {
			if (((HumanoidRenderStateElytraPowerData) state).apoli$getElytraTextureOverride().isPresent()){
				cir.setReturnValue(((HumanoidRenderStateElytraPowerData) state).apoli$getElytraTextureOverride().orElseThrow());
			}
		}
	}
}
