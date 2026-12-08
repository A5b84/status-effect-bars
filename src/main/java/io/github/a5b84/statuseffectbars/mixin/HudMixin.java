package io.github.a5b84.statuseffectbars.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import io.github.a5b84.statuseffectbars.StatusEffectBarExtractor;
import io.github.a5b84.statuseffectbars.StatusEffectBars;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Renders the duration bars under status effects. */
@Mixin(Hud.class)
public abstract class HudMixin {

  @Unique private static final int ICON_SIZE = 24;

  @Unique
  private final StatusEffectBarExtractor barExtractor =
      new StatusEffectBarExtractor(StatusEffectBars.getConfig());

  @Inject(
      method = "extractEffects",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/Hud;getMobEffectSprite(Lnet/minecraft/core/Holder;)Lnet/minecraft/resources/Identifier;",
              ordinal = 0))
  private void onExtractEffects(
      GuiGraphicsExtractor graphics,
      CallbackInfo ci,
      @Local(name = "instance") MobEffectInstance instance,
      @Local(name = "x") int x,
      @Local(name = "y") int y) {
    barExtractor.extract(
        graphics, instance, x, y, ICON_SIZE, ICON_SIZE, config -> config.hudLayout);
  }
}
