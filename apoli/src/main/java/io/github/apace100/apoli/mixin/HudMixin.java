package io.github.apace100.apoli.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import io.github.apace100.apoli.component.PowerHolderComponent;
import io.github.apace100.apoli.power.type.OverrideHudTexturePowerType;
import io.github.apace100.apoli.screen.GameHudRender;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Comparator;
import java.util.Optional;

@Mixin(Hud.class)
@Environment(EnvType.CLIENT)
public abstract class HudMixin {

    @Shadow @Final private Minecraft minecraft;

    @Shadow protected abstract Player getCameraPlayer();

    @Inject(method = "extractRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Hud;extractBossOverlay(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/DeltaTracker;)V", shift = At.Shift.AFTER))
    private void apoli$renderResourceBars(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {

        for (GameHudRender hudRender : GameHudRender.HUD_RENDERS) {
            hudRender.render(graphics,deltaTracker);
        }

    }

    @Unique
    private static Optional<OverrideHudTexturePowerType> apoli$getOverrideHudTexturePower(Player player) {
        return PowerHolderComponent.getPowerTypes(player, OverrideHudTexturePowerType.class)
            .stream()
            .max(Comparator.comparing(OverrideHudTexturePowerType::getPriority));
    }

    @WrapOperation(method = "extractArmor", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 0))
    private static void apoli$overrideFullArmorSprite(GuiGraphicsExtractor context, RenderPipeline renderPipeline, Identifier texture, int x, int y, int width, int height, Operation<Void> original, @Local Player player) {
        apoli$getOverrideHudTexturePower(player).ifPresentOrElse(
            p -> p.drawTexture(context, texture, x, y, 34, 9, width, height),
            () -> original.call(context, renderPipeline, texture, x, y, width, height)
        );
    }

    @WrapOperation(method = "extractArmor", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 1))
    private static void apoli$overrideHalfArmorSprite(GuiGraphicsExtractor context, RenderPipeline renderPipeline, Identifier texture, int x, int y, int width, int height, Operation<Void> original, @Local Player player) {
        apoli$getOverrideHudTexturePower(player).ifPresentOrElse(
            p -> p.drawTexture(context, texture, x, y, 25, 9, width, height),
            () -> original.call(context, renderPipeline, texture, x, y, width, height)
        );
    }

    @WrapOperation(method = "extractArmor", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 2))
    private static void apoli$overrideEmptyArmorSprite(GuiGraphicsExtractor context, RenderPipeline renderPipeline, Identifier texture, int x, int y, int width, int height, Operation<Void> original, @Local Player player) {
        apoli$getOverrideHudTexturePower(player).ifPresentOrElse(
            p -> p.drawTexture(context, texture, x, y, 16, 9, width, height),
            () -> original.call(context, renderPipeline, texture, x, y, width, height)
        );
    }

    @WrapOperation(method = "extractFood", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 0))
    private void apoli$overrideEmptyFoodSprite(GuiGraphicsExtractor context, RenderPipeline renderPipeline, Identifier texture, int x, int y, int width, int height, Operation<Void> original, @Local Player player) {
        apoli$getOverrideHudTexturePower(player).ifPresentOrElse(
            p -> p.drawTexture(context, texture, x, y, this.getCameraPlayer().hasEffect(MobEffects.HUNGER) ? 133 : 16, 27, width, height),
            () -> original.call(context, renderPipeline, texture, x, y, width, height)
        );
    }

    @WrapOperation(method = "extractFood", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 1))
    private void apoli$overrideFullFoodSprite(GuiGraphicsExtractor context, RenderPipeline renderPipeline, Identifier texture, int x, int y, int width, int height, Operation<Void> original, @Local Player player) {
        apoli$getOverrideHudTexturePower(player).ifPresentOrElse(
            p -> p.drawTexture(context, texture, x, y, this.getCameraPlayer().hasEffect(MobEffects.HUNGER) ? 88 : 52, 27, width, height),
            () -> original.call(context, renderPipeline, texture, x, y, width, height)
        );
    }

    @WrapOperation(method = "extractFood", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 2))
    private void apoli$overrideHalfFoodSprite(GuiGraphicsExtractor context, RenderPipeline renderPipeline, Identifier texture, int x, int y, int width, int height, Operation<Void> original, @Local Player player) {
        apoli$getOverrideHudTexturePower(player).ifPresentOrElse(
            p -> p.drawTexture(context, texture, x, y, this.getCameraPlayer().hasEffect(MobEffects.HUNGER) ? 97 : 61, 27, width, height),
            () -> original.call(context, renderPipeline, texture, x, y, width, height)
        );
    }

    @WrapOperation(method = "extractAirBubbles", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 0), slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;isEyeInFluid(Lnet/minecraft/tags/TagKey;)Z")))
    private void apoli$overrideBubbleSprite(GuiGraphicsExtractor context, RenderPipeline renderPipeline, Identifier texture, int x, int y, int width, int height, Operation<Void> original) {
        apoli$getOverrideHudTexturePower(this.minecraft.player).ifPresentOrElse(
            p -> p.drawTexture(context, texture, x, y, 16, 18, width, height),
            () -> original.call(context, renderPipeline, texture, x, y, width, height)
        );
    }

    @WrapOperation(method = "extractAirBubbles", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 1), slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;isEyeInFluid(Lnet/minecraft/tags/TagKey;)Z")))
    private void apoli$overrideBurstingBubbleSprite(GuiGraphicsExtractor instance, RenderPipeline renderPipeline, Identifier texture, int x, int y, int width, int height, Operation<Void> original) {
        apoli$getOverrideHudTexturePower(this.minecraft.player).ifPresentOrElse(
            p -> p.drawTexture(instance, texture, x, y, 25, 18, width, height),
            () -> original.call(instance, renderPipeline, texture, x, y, width, height)
        );
    }

    /* TODO
    @WrapOperation(method = "extractHeart", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V"))
    private void apoli$overrideHeartSprite(GuiGraphicsExtractor instance, RenderPipeline renderPipeline, Identifier location, int x, int y, int width, int height, Operation<Void> original, @Local Hud.HeartType type, @Local boolean isHardcore, @Local boolean blinks, @Local boolean half) {
        apoli$getOverrideHudTexturePower(this.minecraft.player).ifPresentOrElse(
            p -> p.drawHeartTexture(instance, type, x, y, width, height, hardcore, blinking, half),
            () -> original.call(instance, renderPipeline, texture, x, y, width, height)
        );
    }*/

    //TODO move to mixin in net.minecraft.client.gui.contextualbar.ExperienceBar
    /*
    @WrapOperation(method = "extractExperienceBar", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V"))
    private void apoli$overrideBaseExperienceBarSprite(GuiGraphicsExtractor context, RenderPipeline renderPipeline, Identifier texture, int x, int y, int width, int height, Operation<Void> original) {
        apoli$getOverrideHudTexturePower(this.minecraft.player).ifPresentOrElse(
            p -> p.drawTexture(instance, texture, x, y, 0, 64, width, height),
            () -> original.call(instance, renderPipeline, texture, x, y, width, height)
        );
    }

    @WrapOperation(method = "extractExperienceBar", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;drawGuiTexture(Lnet/minecraft/util/Identifier;IIIIIIII)V"))
    private void apoli$overrideProgressExperienceBarSprite(GuiGraphicsExtractor instance, Identifier texture, int i, int j, int k, int l, int x, int y, int width, int height, Operation<Void> original, @Local(ordinal = 1) int experienceProgress) {
        apoli$getOverrideHudTexturePower(this.minecraft.player).ifPresentOrElse(
            p -> p.drawTextureRegion(instance, texture, i, j, k, l, 0, 69, x, y, width, height),
            () -> original.call(instance, renderPipeline, texture, i, j, k, l, x, y, width, height)
        );
    }*/

    @WrapOperation(method = "extractCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 0))
    private void apoli$overrideCrosshairSprite(GuiGraphicsExtractor instance, RenderPipeline renderPipeline, Identifier texture, int x, int y, int width, int height, Operation<Void> original) {
        apoli$getOverrideHudTexturePower(this.minecraft.player).ifPresentOrElse(
            p -> p.drawTexture(instance, texture, x, y, 0, 0, width, height),
            () -> original.call(instance, renderPipeline, texture, x, y, width, height)
        );
    }

    /* TODO
    @WrapOperation(method = "extractCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 0), slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/client/option/Options;getAttackIndicator()Lnet/minecraft/client/option/SimpleOption;"), to = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;drawGuiTexture(Lnet/minecraft/util/Identifier;IIIIIIII)V")))
    private void apoli$overrideFullCrosshairAttackIndicatorSprite(GuiGraphicsExtractor instance, RenderPipeline renderPipeline, Identifier texture, int x, int y, int width, int height, Operation<Void> original) {
        apoli$getOverrideHudTexturePower(this.minecraft.player).ifPresentOrElse(
            p -> p.drawTexture(instance, texture, x, y, 68, 94, width, height),
            () -> original.call(instance, renderPipeline, texture, x, y, width, height)
        );
    }

    @WrapOperation(method = "extractCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 1), slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/client/option/Options;getAttackIndicator()Lnet/minecraft/client/option/SimpleOption;"), to = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;drawGuiTexture(Lnet/minecraft/util/Identifier;IIIIIIII)V")))
    private void apoli$overrideBaseCrosshairAttackIndicatorSprite(GuiGraphicsExtractor instance, RenderPipeline renderPipeline, Identifier texture, int x, int y, int width, int height, Operation<Void> original) {
        apoli$getOverrideHudTexturePower(this.minecraft.player).ifPresentOrElse(
            p -> p.drawTexture(instance, texture, x, y, 36, 94, width, height),
            () -> original.call(instance, renderPipeline, texture, x, y, width, height)
        );
    }

    @WrapOperation(method = "extractCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;drawGuiTexture(Lnet/minecraft/util/Identifier;IIIIIIII)V"))
    private void apoli$overrideCrosshairAttackIndicatorProgressSprite(GuiGraphicsExtractor instance, Identifier texture, int i, int j, int k, int l, int x, int y, int width, int height, Operation<Void> original) {
        apoli$getOverrideHudTexturePower(this.minecraft.player).ifPresentOrElse(
            p -> p.drawTextureRegion(instance, texture, i, j, k, l, 52, 94, x, y, width, height),
            () -> original.call(instance, renderPipeline, texture, i, j, k, l, x, y, width, height)
        );
    }*/

    //TODO move to mixin in net.minecraft.client.gui.contextualbar.JumpableVehicleBar
    /*
    @WrapOperation(method = "extractMountJumpBar", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V"))
    private void apoli$overrideBaseMountJumpBarSprite(GuiGraphicsExtractor context, RenderPipeline renderPipeline, Identifier texture, int x, int y, int width, int height, Operation<Void> original) {
        apoli$getOverrideHudTexturePower(this.minecraft.player).ifPresentOrElse(
            p -> p.drawTexture(instance, texture, x, y, 0, 84, width, height),
            () -> original.call(instance, renderPipeline, texture, x, y, width, height)
        );
    }

   @WrapOperation(method = "extractMountJumpBar", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;drawGuiTexture(Lnet/minecraft/util/Identifier;IIIIIIII)V"))
    private void apoli$overrideMountJumpBarProgressSprite(GuiGraphicsExtractor instance, Identifier texture, int i, int j, int k, int l, int x, int y, int width, int height, Operation<Void> original) {
       apoli$getOverrideHudTexturePower(this.minecraft.player).ifPresentOrElse(
           p -> p.drawTextureRegion(instance, texture, i, j, k, l, 0, 89, x, y, width, height),
           () -> original.call(instance, renderPipeline, texture, i, j, k, l, x, y, width, height)
       );
   }*/

   @WrapOperation(method = "extractVehicleHealth", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 0))
    private void apoli$overrideEmptyMountHeartSprite(GuiGraphicsExtractor instance, RenderPipeline renderPipeline, Identifier texture, int x, int y, int width, int height, Operation<Void> original) {
        apoli$getOverrideHudTexturePower(this.minecraft.player).ifPresentOrElse(
            p -> p.drawTexture(instance, texture, x, y, 52, 9, width, height),
            () -> original.call(instance, renderPipeline, texture, x, y, width, height)
        );
   }

    @WrapOperation(method = "extractVehicleHealth", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 1))
    private void apoli$overrideFullMountHeartSprite(GuiGraphicsExtractor instance, RenderPipeline renderPipeline, Identifier texture, int x, int y, int width, int height, Operation<Void> original) {
        apoli$getOverrideHudTexturePower(this.minecraft.player).ifPresentOrElse(
            p -> p.drawTexture(instance, texture, x, y, 88, 9, width, height),
            () -> original.call(instance, renderPipeline, texture, x, y, width, height)
        );
    }

    @WrapOperation(method = "extractVehicleHealth", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 2))
    private void apoli$overrideHalfMountHeartSprite(GuiGraphicsExtractor instance, RenderPipeline renderPipeline, Identifier texture, int x, int y, int width, int height, Operation<Void> original) {
        apoli$getOverrideHudTexturePower(this.minecraft.player).ifPresentOrElse(
            p -> p.drawTexture(instance, texture, x, y, 97, 9, width, height),
            () -> original.call(instance, renderPipeline, texture, x, y, width, height)
        );
    }

}
