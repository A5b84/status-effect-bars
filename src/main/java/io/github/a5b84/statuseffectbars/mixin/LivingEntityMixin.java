package io.github.a5b84.statuseffectbars.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import io.github.a5b84.statuseffectbars.EffectInheritor;
import io.github.a5b84.statuseffectbars.MobEffectInstanceDuck;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Prevents effects' max duration from being overwritten. */
@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

  @Inject(method = "forceAddEffect", at = @At(value = "TAIL"))
  private void onForceAddEffect(
      MobEffectInstance newEffect,
      Entity source,
      CallbackInfo ci,
      @Nullable @Local(name = "previousEffect") MobEffectInstance oldEffect) {
    int maxDuration = popInheritedMaxDuration(newEffect);

    if (maxDuration < 0
        && oldEffect != null
        && oldEffect.getAmplifier() == newEffect.getAmplifier()) {
      maxDuration = ((MobEffectInstanceDuck) oldEffect).statusEffectBars_getMaxDuration();
    }

    if (maxDuration >= 0) {
      MobEffectInstanceDuck newEffectDuck = (MobEffectInstanceDuck) newEffect;
      if (maxDuration > newEffectDuck.statusEffectBars_getMaxDuration()) {
        newEffectDuck.statusEffectBars_setMaxDuration(maxDuration);
      }
    }
  }

  @Unique
  private int popInheritedMaxDuration(MobEffectInstance effect) {
    if (this instanceof EffectInheritor inheritor) {
      EffectInheritor.InheritedEffectInfo info =
          inheritor.statusEffectBars_getInfoByInheritedEffect().remove(effect.getEffect());
      if (info != null && info.amplifier() == effect.getAmplifier()) {
        return info.maxDuration();
      }
    }

    return -1;
  }
}
