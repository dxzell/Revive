package com.dxzell.revive;

import com.dxzell.revive.api.ReviveAPI;
import com.dxzell.revive.command.TestCommand;
import com.dxzell.revive.listener.ReviveListener;
import com.dxzell.revive.module.ConfigModule;
import com.dxzell.revive.module.ReviveModule;
import com.google.inject.Guice;
import com.google.inject.Injector;
import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class Revive extends JavaPlugin {

  @Getter private static Injector injector;

  @Override
  public void onEnable() {
    injector = Guice.createInjector(new ReviveModule(this), new ConfigModule());

    // Listener
    Bukkit.getPluginManager().registerEvents(injector.getInstance(ReviveListener.class), this);

    // Commands
    getCommand("test").setExecutor(new TestCommand(getReviveAPI()));
  }

  public ReviveAPI getReviveAPI() {
    return injector.getInstance(ReviveAPI.class);
  }

  @Override
  public void onDisable() {
    // Plugin shutdown logic
  }
}
