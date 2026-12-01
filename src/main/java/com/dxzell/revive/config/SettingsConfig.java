package com.dxzell.revive.config;

import com.dxzell.revive.Revive;
import com.dxzell.revive.mechanic.KnockType;
import com.google.inject.Inject;

import java.util.Objects;

/** Provides access to all the different customizable settings. */
public class SettingsConfig extends Config {

  @Inject
  private SettingsConfig(Revive plugin) {
    super(plugin, "settings.yml");
  }

  public KnockType getKnockType() {
    return Objects.requireNonNull(
                config.getString("knockdown-type"),
                "Error caused by invalid knock type value. Make sure that either 'static' or 'dynamic' is used.")
            .equalsIgnoreCase("static")
        ? KnockType.STATIC
        : KnockType.DYNAMIC;
  }
}
