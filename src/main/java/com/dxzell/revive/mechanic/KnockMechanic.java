package com.dxzell.revive.mechanic;

import com.google.inject.Inject;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.ArmorStand;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

import java.util.Objects;
import java.util.UUID;

public final class KnockMechanic {

  @Inject
  public KnockMechanic() {}

  public UUID applyStaticKnock(Player player) {
    Objects.requireNonNull(player, "Player must not be null.");

    Location location = player.getLocation().subtract(0, 1, 0);

    ArmorStand armorStand =
        player.getWorld().spawn(location, ArmorStand.class, this::setAttributes);

    if (!armorStand.addPassenger(player)) {
      armorStand.remove();

      throw new IllegalStateException("Could not mount player on armor stand.");
    }

    return armorStand.getUniqueId();
  }

  private void setAttributes(ArmorStand armorStand) {
    armorStand.setVisible(false);
    armorStand.setInvulnerable(true);
    armorStand.setCollidable(false);
    armorStand.setGravity(false);
    armorStand.setBasePlate(false);
    armorStand.setSilent(true);
    armorStand.setPersistent(false);
  }

  public void removeStaticKnock(UUID armorStandUUID) {
    Entity entity = Bukkit.getEntity(armorStandUUID);

    if (entity instanceof ArmorStand) {
      entity.remove();
    }
  }
}
