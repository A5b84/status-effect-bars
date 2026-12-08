package io.github.a5b84.statuseffectbars;

import java.util.Map;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;

public interface EffectInheritor {

  Map<Holder<MobEffect>, InheritedEffectInfo> statusEffectBars_getInfoByInheritedEffect();

  void statusEffectBars_setInfoByInheritedEffect(
      Map<Holder<MobEffect>, InheritedEffectInfo> infoByInheritedEffect);

  record InheritedEffectInfo(int amplifier, int maxDuration) {}
}
