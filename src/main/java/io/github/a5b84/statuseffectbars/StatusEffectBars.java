package io.github.a5b84.statuseffectbars;

import io.github.a5b84.statuseffectbars.config.Config;
import java.util.Objects;
import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import net.fabricmc.api.ClientModInitializer;
import org.jspecify.annotations.Nullable;

public class StatusEffectBars implements ClientModInitializer {

  public static final String MOD_ID = "status-effect-bars";

  @Nullable private static Config config;

  public static Config getConfig() {
    return Objects.requireNonNull(config);
  }

  @Override
  public void onInitializeClient() {
    AutoConfig.register(Config.class, GsonConfigSerializer::new);
    config = AutoConfig.getConfigHolder(Config.class).getConfig();
  }
}
