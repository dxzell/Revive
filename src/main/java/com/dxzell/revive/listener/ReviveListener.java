package com.dxzell.revive.listener;

import com.dxzell.revive.api.ReviveAPI;
import com.dxzell.revive.mechanic.KnockType;
import com.dxzell.revive.service.KnockedPlayer;
import com.google.inject.Inject;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDismountEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;

public class ReviveListener implements Listener {

  private ReviveAPI reviveAPI;

  @Inject
  public ReviveListener(ReviveAPI reviveAPI) {
    this.reviveAPI = reviveAPI;
  }

  @EventHandler
  public void onMove(PlayerMoveEvent e) {
    KnockedPlayer knockedPlayer = reviveAPI.getKnockedPlayer(e.getPlayer());
    if (knockedPlayer != null) {
      switch (knockedPlayer.knockType()) {
        case STATIC -> e.setCancelled(true);
        case DYNAMIC -> System.out.println("TEST");
      }
    }
  }

  @EventHandler
  public void onInteract(PlayerInteractEvent e) {
    KnockedPlayer knockedPlayer = reviveAPI.getKnockedPlayer(e.getPlayer());
    if (knockedPlayer != null) {
      switch (knockedPlayer.knockType()) {
        case STATIC -> e.setCancelled(true);
        case DYNAMIC -> System.out.println("TEST");
      }
    }
  }

  @EventHandler
  public void onDamage(EntityDamageEvent e) {
    if (e.getEntity().getType() == EntityType.PLAYER) {
      Player damagedPlayer = (Player) e.getEntity();
      if ((damagedPlayer.getHealth() - e.getFinalDamage()) <= 0) {
        reviveAPI.knock(damagedPlayer);
        e.setCancelled(true);
      }
    }
  }

  @EventHandler
  public void onDismount(EntityDismountEvent e) {
    if (e.getEntity() instanceof Player player) {
      KnockedPlayer knockedPlayer = reviveAPI.getKnockedPlayer(player);
      if (knockedPlayer != null && knockedPlayer.knockType() == KnockType.STATIC) {
        e.setCancelled(true);
      }
    }
  }
}
