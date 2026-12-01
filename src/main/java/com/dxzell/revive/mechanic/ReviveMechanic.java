package com.dxzell.revive.mechanic;

import com.dxzell.revive.service.KnockedPlayer;
import com.google.inject.Inject;
import org.bukkit.Bukkit;
import org.bukkit.entity.ArmorStand;

import java.util.UUID;

public class ReviveMechanic {

  @Inject
  public ReviveMechanic() {}

  public void applyRevive(KnockedPlayer knockedPlayer) {
    switch (knockedPlayer.knockType()) {
      case STATIC -> applyStaticRevive(knockedPlayer);
      case DYNAMIC -> applyDynamicRevive(knockedPlayer);
    }
  }

  private void applyStaticRevive(KnockedPlayer knockedPlayer) {
    UUID armorStandUUID = knockedPlayer.armorStandUUID();
    if (armorStandUUID == null) {
      throw new IllegalStateException(
          "Armor stand UUID cannot be null here! This method should only be called when the player is knocked 'static' and therefore has a personal armor stand.");
    }
    ArmorStand armorStand = (ArmorStand) Bukkit.getEntity(knockedPlayer.armorStandUUID());
    if (armorStand != null) armorStand.remove();
  }

  private void applyDynamicRevive(KnockedPlayer knockedPlayer) {}
}
