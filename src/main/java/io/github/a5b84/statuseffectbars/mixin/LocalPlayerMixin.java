package io.github.a5b84.statuseffectbars.mixin;

import io.github.a5b84.statuseffectbars.EffectInheritor;
import io.github.a5b84.statuseffectbars.EmptyMap;
import java.util.Map;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin implements EffectInheritor {

  @Unique
  private Map<Holder<MobEffect>, InheritedEffectInfo> infoByInheritedEffect = EmptyMap.get();

  @Override
  public Map<Holder<MobEffect>, InheritedEffectInfo> statusEffectBars_getInfoByInheritedEffect() {
    return infoByInheritedEffect;
  }

  @Override
  public void statusEffectBars_setInfoByInheritedEffect(
      Map<Holder<MobEffect>, InheritedEffectInfo> infoByInheritedEffect) {
    this.infoByInheritedEffect = infoByInheritedEffect;
  }
}
