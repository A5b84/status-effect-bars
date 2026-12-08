package io.github.a5b84.statuseffectbars.mixin;


import com.llamalad7.mixinextras.sugar.Local;
import io.github.a5b84.statuseffectbars.StatusEffectBarExtractor;
import io.github.a5b84.statuseffectbars.StatusEffectBars;
import java.util.Collection;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.EffectsInInventory;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Renders the duration bars under status effects. */
@Mixin(EffectsInInventory.class)
public abstract class EffectsInInventoryMixin {

  @Unique
  private final StatusEffectBarExtractor barExtractor =
      new StatusEffectBarExtractor(StatusEffectBars.getConfig());

  @Inject(
      method = "extractEffects",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/screens/inventory/EffectsInInventory;extractText(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/Font;IIII)V"))
  private void onDrawStatusEffectBackground(
      GuiGraphicsExtractor graphics,
      Collection<MobEffectInstance> activeEffects,
      int x0,
      int yStep,
      int maxWidth,
      CallbackInfo ci,
      @Local(name = "y0") int y0,
      @Local(name = "textureWidth") int textureWidth,
      @Local(name = "effect") MobEffectInstance effect) {
    barExtractor.extract(
        graphics,
        effect,
        x0,
        y0,
        textureWidth,
        EffectsInInventory.SPRITE_SQUARE_SIZE,
        config -> config.inventoryLayout);
  }
}
