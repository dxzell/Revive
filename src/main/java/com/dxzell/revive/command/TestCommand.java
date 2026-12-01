package com.dxzell.revive.command;

import com.dxzell.revive.api.ReviveAPI;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TestCommand implements CommandExecutor {

  private ReviveAPI reviveAPI;

  public TestCommand(ReviveAPI reviveAPI) {
    this.reviveAPI = reviveAPI;
  }

  @Override
  public boolean onCommand(CommandSender sender, Command cmd, String s, String[] args) {
    if (sender instanceof Player player) {
      if (cmd.getName().equalsIgnoreCase("test")) {
        switch(args.length) {
          case 0 -> reviveAPI.testCommand().forEach(entry -> player.sendMessage(entry.toString()));
          case 1 -> {
            if(args[0].equalsIgnoreCase("revive")) {
              reviveAPI.revive(player);
            }
          }
        }

      }
    }
    return false;
  }
}
