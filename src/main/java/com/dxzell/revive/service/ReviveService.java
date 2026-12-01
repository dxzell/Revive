package com.dxzell.revive.service;

import com.dxzell.revive.api.ReviveAPI;
import com.dxzell.revive.config.SettingsConfig;
import com.dxzell.revive.mechanic.KnockMechanic;
import com.dxzell.revive.mechanic.KnockType;
import com.dxzell.revive.mechanic.ReviveMechanic;
import com.google.inject.Inject;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/** Handles the revive and knock mechanics. */
public final class ReviveService implements ReviveAPI {

  private final ReviveManager reviveManager;
  private final SettingsConfig settingsConfig;
  private final KnockMechanic knockMechanic;
  private final ReviveMechanic reviveMechanic;

  @Inject
  public ReviveService(SettingsConfig settingsConfig, KnockMechanic knockMechanic, ReviveMechanic reviveMechanic) {
    this.settingsConfig = settingsConfig;
    this.knockMechanic = knockMechanic;
    this.reviveMechanic = reviveMechanic;

    this.reviveManager = new ReviveManager();
  }

  @Override
  public boolean revive(Player player) {
    Objects.requireNonNull(player, "Player must not be null.");

    UUID uuid = player.getUniqueId();

    if (!reviveManager.isKnocked(uuid)) {
      return false;
    }

    KnockedPlayer knockedPlayer = reviveManager.removeKnockedPlayer(uuid);
    reviveMechanic.applyRevive(knockedPlayer);

    return true;
  }

  @Override
  public void knock(Player player) {
    Objects.requireNonNull(player, "Player must not be null.");

    UUID uuid = player.getUniqueId();

    if (reviveManager.isKnocked(uuid)) {
      return;
    }

    KnockType knockType = settingsConfig.getKnockType();
    UUID armorStandUUID =
        knockType == KnockType.STATIC ? knockMechanic.applyStaticKnock(player) : null;

    try {
      reviveManager.addKnockedPlayer(uuid, knockType, armorStandUUID);
    } catch (IllegalStateException ex) {
      if (armorStandUUID != null) {
        knockMechanic.removeStaticKnock(armorStandUUID);
      }

      throw ex;
    }

  }

  @Override
  public KnockedPlayer getKnockedPlayer(Player player) {
    return reviveManager.getKnockedPlayer(player.getUniqueId());
  }

  @Override
  public List<KnockedPlayer> testCommand() {
    return reviveManager.testCommand();
  }
}
