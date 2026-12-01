package com.dxzell.revive.api;

import com.dxzell.revive.service.KnockedPlayer;
import org.bukkit.entity.Player;

import java.util.List;

/** Provides access to essential operations such as knocking and reviving a player. */
public interface ReviveAPI {

  /**
   * Revives the given player if they are currently knocked.
   *
   * @param player the player to revive
   * @return true if the player was revived, false if they were not even knocked
   * @throws NullPointerException if player is null
   */
  boolean revive(Player player);

  /**
   * Knocks the given player if they are not already knocked.
   *
   * @param player the player to knock
   * @throws NullPointerException if player is null
   */
  void knock(Player player);

  /**
   * @param player the player to get the knocked player instance from
   * @return the knocked player instance or null if player is not knocked
   */
  KnockedPlayer getKnockedPlayer(Player player);

  List<KnockedPlayer> testCommand();
}
