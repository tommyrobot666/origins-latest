//package io.github.apace100.apoli.mixin;
//
//import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
//import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
//import io.github.apace100.apoli.component.PowerHolderComponent;
//import io.github.apace100.apoli.power.type.EffectImmunityPowerType;
//import net.minecraft.core.registries.BuiltInRegistries;
//import net.minecraft.world.entity.Entity;
//import net.minecraft.world.entity.LivingEntity;
//import org.spongepowered.asm.mixin.Mixin;
//
//TODO why does it target a not existing class?
//@Mixin(targets = "net.minecraft.entity.effect.InstantHealthOrDamageMobEffect")
//public abstract class InstantHealthOrDamageMobEffectMixin {
//
//    @WrapMethod(method = "applyInstantEffect")
//    private void apoli$instantEffectImmunity(Entity source, Entity attacker, LivingEntity target, int amplifier, double proximity, Operation<Void> original) {
//
//        if (!PowerHolderComponent.hasPowerType(target, EffectImmunityPowerType.class, p -> p.doesApply(BuiltInRegistries.MOB_EFFECT.get((InstantMobEffect) (Object) this)))) {
//            original.call(source, attacker, target, amplifier, proximity);
//        }
//
//    }
//
//}
