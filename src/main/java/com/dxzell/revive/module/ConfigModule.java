package com.dxzell.revive.module;

import com.dxzell.revive.config.SettingsConfig;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

public final class ConfigModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(SettingsConfig.class).in(Singleton.class);
    }
}
