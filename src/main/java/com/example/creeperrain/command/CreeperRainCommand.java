package com.example.creeperrain.command;

import com.example.creeperrain.manager.CreeperRainManager;
import org.bukkit.command.*;

public class CreeperRainCommand implements CommandExecutor {
    private final CreeperRainManager manager;

    public CreeperRainCommand(CreeperRainManager manager) {
        this.manager = manager;
    }

    public boolean onCommand(CommandSender s, Command c, String l, String[] a) {
        if (!s.hasPermission("creeperrain.admin")) return true;
        if (a.length == 0) return false;

        switch(a[0].toLowerCase()) {
            case "start" -> manager.startRain();
            case "stop" -> manager.stopRain();
            default -> { }
        }
        return true;
    }
}
