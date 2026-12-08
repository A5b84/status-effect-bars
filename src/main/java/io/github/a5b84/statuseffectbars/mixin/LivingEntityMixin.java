package io.github.a5b84.statuseffectbars.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import io.github.a5b84.statuseffectbars.MobEffectInstanceDuck;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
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
      @Nullable @Local(name = "previousEffect") MobEffectInstance previousEffect) {
    if (previousEffect != null && previousEffect.getAmplifier() == newEffect.getAmplifier()) {
      MobEffectInstanceDuck duck = (MobEffectInstanceDuck) newEffect;
      MobEffectInstanceDuck oldDuck = (MobEffectInstanceDuck) previousEffect;
      if (duck.statusEffectBars_getMaxDuration() < oldDuck.statusEffectBars_getMaxDuration()) {
        duck.statusEffectBars_setMaxDuration(oldDuck.statusEffectBars_getMaxDuration());
      }
    }
  }
}
