package com.dxzell.revive.module;

import com.dxzell.revive.Revive;
import com.dxzell.revive.api.ReviveAPI;
import com.dxzell.revive.service.ReviveService;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

public final class ReviveModule extends AbstractModule {

  private final Revive plugin;

  public ReviveModule(Revive plugin) {
    this.plugin = plugin;
  }

  @Override
  protected void configure() {
    bind(Revive.class).toInstance(plugin);
    bind(ReviveAPI.class).to(ReviveService.class).in(Singleton.class);
  }
}
