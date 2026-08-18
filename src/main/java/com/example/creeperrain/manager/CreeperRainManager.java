package com.example.creeperrain.manager;

import com.example.creeperrain.CreeperRainPlugin;
import org.bukkit.*;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

public class CreeperRainManager {
    private final CreeperRainPlugin plugin;
    private BukkitTask timerTask;
    private BukkitTask rainTask;
    private boolean active;

    public CreeperRainManager(CreeperRainPlugin plugin) {
        this.plugin = plugin;
    }

    public void startScheduler() {
        long interval = plugin.getConfig().getLong("settings.interval-seconds", 300) * 20;
        timerTask = Bukkit.getScheduler().runTaskTimer(plugin, this::startRain, interval, interval);
    }

    public void startRain() {
        if (active) return;
        active = true;

        int duration = plugin.getConfig().getInt("settings.event-duration-seconds", 30) * 20;
        int delay = plugin.getConfig().getInt("settings.spawn-delay-ticks", 20);

        rainTask = Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            for (Player p : Bukkit.getOnlinePlayers()) {
                if (!p.isDead() && p.getGameMode() != GameMode.SPECTATOR) {
                    Location loc = p.getLocation().add(0, plugin.getConfig().getInt("settings.spawn-height",25),0);
                    Creeper c = p.getWorld().spawn(loc, Creeper.class);
                    c.setPowered(plugin.getConfig().getBoolean("settings.powered-creepers", false));
                }
            }
        }, 0, delay);

        Bukkit.getScheduler().runTaskLater(plugin, this::stopRain, duration);
    }

    public void stopRain() {
        active = false;
        if (rainTask != null) {
            rainTask.cancel();
            rainTask = null;
        }
    }

    public boolean isActive() {
        return active;
    }
}
