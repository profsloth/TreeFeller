package com.brandon.treeFeller;

import org.bukkit.plugin.java.JavaPlugin;

public final class TreeFeller extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic

        //register events
        getServer().getPluginManager().registerEvents(new Chop(), this);

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
