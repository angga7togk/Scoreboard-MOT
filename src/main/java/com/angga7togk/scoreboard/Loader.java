package com.angga7togk.scoreboard;

import cn.nukkit.Player;
import cn.nukkit.command.Command;
import cn.nukkit.command.CommandSender;
import cn.nukkit.event.EventHandler;
import cn.nukkit.event.Listener;
import cn.nukkit.event.player.PlayerLoginEvent;
import cn.nukkit.event.player.PlayerQuitEvent;
import cn.nukkit.plugin.PluginBase;
import lombok.Getter;

public class Loader extends PluginBase implements Listener {

    @Getter
    private static Loader instance;

    @Override
    public void onLoad() {
        instance = this;
        super.onLoad();
    }

    @Override
    public void onEnable() {
        this.getServer().getPluginManager().registerEvents(this, this);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("scoreboard")) {
            if (args.length >= 1) {
                if (sender instanceof Player) {
                    Player player = (Player) sender;
                    if (args[0].equalsIgnoreCase("hide")) {
                        ScoreboardManager.hide(player);
                        sender.sendMessage("§aScoreboard hidden.");
                    } else {
                        ScoreboardManager.show(player);
                        sender.sendMessage("§aScoreboard shown.");
                    }
                } else {
                    sender.sendMessage("§cThis command can only be used in-game.");
                    return false;
                }

            }

        }
        return true;
    }

    @EventHandler
    public void onLogin(PlayerLoginEvent event) {
        Player player = event.getPlayer();
        ScoreboardManager.show(player);
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        ScoreboardManager.hide(player);
        ScoreboardManager.removeScoreboard(player);
    }
}