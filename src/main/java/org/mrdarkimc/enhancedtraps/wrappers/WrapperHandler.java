//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.wrappers;

import java.util.HashMap;
import java.util.Map;
import org.bukkit.entity.Player;

public class WrapperHandler {
    private static Map<Player, PlayerWrapper> onlinePlayers = new HashMap();

    public WrapperHandler() {
    }

    public static void addPlayer(Player player) {
        onlinePlayers.put(player, new PlayerWrapper(player));
    }

    public static void removePlayer(Player player) {
        onlinePlayers.remove(player);
    }

    public static PlayerWrapper getWPlayer(Player player) {
        return (PlayerWrapper)onlinePlayers.get(player);
    }
}
