package com.angga7togk.scoreboard;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.angga7togk.core.Core;

import cn.nukkit.Player;
import cn.nukkit.utils.Config;
import me.iwareq.scoreboard.Scoreboard;
import me.iwareq.scoreboard.packet.data.DisplaySlot;

public class ScoreboardManager {

  private static Config cfg;

  private static Map<String, Scoreboard> scoreboards = new HashMap<>();

  static {
    Loader loader = Loader.getInstance();
    loader.saveResource("config.yml");
    cfg = new Config(loader.getDataFolder() + "/config.yml", Config.YAML);
  }

  public static void hide(Player player) {
    if (scoreboards.containsKey(player.getName().toLowerCase())) {
      scoreboards.get(player.getName().toLowerCase()).hide(player);
    }
  }

  public static void show(Player player) {
    if (scoreboards.containsKey(player.getName().toLowerCase())) {
      scoreboards.get(player.getName().toLowerCase()).show(player);
    } else {
      createScoreboard(player);
    }
  }

  public static void createScoreboard(Player player) {
    String title = cfg.getString("scoreboard.title");

    Scoreboard scoreboard = new Scoreboard(title, DisplaySlot.SIDEBAR, 20);

    scoreboard.setHandler(pl -> {
      cfg.reload();
      List<String> lines = cfg.getStringList("scoreboard.lines");
      for (String line : lines) {
        scoreboard.addLine(Core.get().getPlaceholder().translate(pl, line));
      }
    });
    scoreboard.show(player);
    scoreboards.put(player.getName().toLowerCase(), scoreboard);
  }

  public static void removeScoreboard(Player player) {
    scoreboards.remove(player.getName().toLowerCase());
  }

}
