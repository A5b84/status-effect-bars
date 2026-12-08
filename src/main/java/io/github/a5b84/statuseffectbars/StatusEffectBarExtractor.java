package io.github.a5b84.statuseffectbars;

import io.github.a5b84.statuseffectbars.config.Config;
import io.github.a5b84.statuseffectbars.config.Config.LayoutConfig;
import java.util.function.Function;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;

public class StatusEffectBarExtractor {

  private final Config config;

  public StatusEffectBarExtractor(Config config) {
    this.config = config;
  }

  @SuppressWarnings("SuspiciousNameCombination")
  public void extract(
      GuiGraphicsExtractor graphics,
      MobEffectInstance effect,
      int x,
      int y,
      int width,
      int height,
      Function<Config, LayoutConfig> layoutConfigGetter) {
    LayoutConfig layoutConfig = layoutConfigGetter.apply(config);
    if (!layoutConfig.enabled
        || effect.getDuration() > config.maxRemainingDuration
        || effect.isInfiniteDuration()) {
      return;
    }

    int maxDuration = ((MobEffectInstanceDuck) effect).statusEffectBars_getMaxDuration();
    if (effect.isAmbient() && maxDuration - effect.getDuration() < config.minAmbientAge) {
      return;
    }

    if (layoutConfig.direction.swapXY) {
      int tmp = width;
      width = height;
      height = tmp;
    }

    // start--------+-----end
    // |            |       |
    // +---------middle-----+
    // or
    // start----+
    // |        |
    // |        |
    // +---middle
    // |        |
    // end------+
    int startX, middleX, endX;
    int startY, middleY, endY;

    startX = layoutConfig.collinearOffset + layoutConfig.collinearPadding;
    endX = layoutConfig.collinearOffset + width - layoutConfig.collinearPadding;
    if (layoutConfig.direction.reverseAxis) {
      int tmp = startX;
      startX = endX;
      endX = tmp;
    }

    float tickDelta = graphics.deltaTracker().getGameTimeDeltaPartialTick(false);
    float progress = (effect.getDuration() - tickDelta) / maxDuration;
    middleX = Mth.lerpInt(progress, startX, endX);

    startY = layoutConfig.orthogonalOffset;
    if (layoutConfig.relativeToEnd) {
      startY = height - (startY + layoutConfig.thickness);
    }
    middleY = startY + layoutConfig.thickness;
    endY = startY;

    if (layoutConfig.direction.swapXY) {
      // Swapping X and Y to make the bar vertical instead of horizontal
      int tmp;

      tmp = startX;
      startX = startY;
      startY = tmp;

      tmp = middleX;
      middleX = middleY;
      middleY = tmp;

      tmp = endX;
      endX = endY;
      endY = tmp;
    }

    startX += x;
    middleX += x;
    endX += x;
    startY += y;
    middleY += y;
    endY += y;

    graphics.fill(startX, startY, middleX, middleY, config.getColor(effect));
    graphics.fill(middleX, middleY, endX, endY, config.backgroundColor);
  }
}
