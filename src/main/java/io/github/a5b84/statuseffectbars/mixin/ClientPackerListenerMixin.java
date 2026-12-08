package io.github.a5b84.statuseffectbars.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import io.github.a5b84.statuseffectbars.EffectInheritor;
import io.github.a5b84.statuseffectbars.MobEffectInstanceDuck;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public abstract class ClientPackerListenerMixin {

  @Inject(method = "handleRespawn", at = @At(value = "RETURN"))
  private void inheritEffects(
      CallbackInfo ci,
      @Local(name = "oldPlayer") LocalPlayer oldPlayer,
      @Local(name = "newPlayer") LocalPlayer newPlayer) {
    Collection<MobEffectInstance> effects = oldPlayer.getActiveEffects();
    Map<Holder<MobEffect>, EffectInheritor.InheritedEffectInfo> infoByEffect =
        HashMap.newHashMap(effects.size());

    for (MobEffectInstance effect : effects) {
      if (!effect.isInfiniteDuration()) {
        infoByEffect.put(
            effect.getEffect(),
            new EffectInheritor.InheritedEffectInfo(
                effect.getAmplifier(),
                ((MobEffectInstanceDuck) effect).statusEffectBars_getMaxDuration()));
      }
    }

    ((EffectInheritor) newPlayer).statusEffectBars_setInfoByInheritedEffect(infoByEffect);
  }
}
