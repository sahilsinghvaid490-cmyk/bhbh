package com.example.creeperrain;

import org.bukkit.plugin.java.JavaPlugin;
import com.example.creeperrain.manager.CreeperRainManager;
import com.example.creeperrain.command.CreeperRainCommand;

public class CreeperRainPlugin extends JavaPlugin {
    private CreeperRainManager manager;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        manager = new CreeperRainManager(this);
        getCommand("creeperrain").setExecutor(new CreeperRainCommand(manager));
        manager.startScheduler();
    }

    @Override
    public void onDisable() {
        if (manager != null) manager.stopRain();
    }

    public CreeperRainManager getManager() {
        return manager;
    }
}
