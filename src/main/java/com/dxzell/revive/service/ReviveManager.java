package com.dxzell.revive.service;

import com.dxzell.revive.mechanic.KnockType;
import org.jspecify.annotations.Nullable;

import java.util.*;

/** Manages collections of players. */
final class ReviveManager {

  private final Map<UUID, KnockedPlayer> knockedPlayers = new HashMap<>();

  void addKnockedPlayer(UUID uuid, KnockType type, UUID armorStandUUID) {
    Objects.requireNonNull(uuid);
    Objects.requireNonNull(type);

    if (knockedPlayers.containsKey(uuid)) {
      throw new IllegalStateException("Player is already knocked: " + uuid);
    }

    knockedPlayers.put(uuid, new KnockedPlayer(uuid, type, armorStandUUID));
  }

  KnockedPlayer removeKnockedPlayer(UUID uuid) {
    Objects.requireNonNull(uuid);
    KnockedPlayer knockedPlayer = knockedPlayers.get(uuid);
    if (knockedPlayer == null) {
      throw new IllegalStateException("Player is not knocked: " + uuid);
    } else {
      knockedPlayers.remove(uuid);
      return knockedPlayer;
    }
  }

  @Nullable KnockedPlayer getKnockedPlayer(UUID uuid) {
    return knockedPlayers.get(uuid);
  }

  boolean isKnocked(UUID uuid) {
    return knockedPlayers.containsKey(uuid);
  }

  public List<KnockedPlayer> testCommand() {
    return new ArrayList<>(knockedPlayers.values());
  }
}
