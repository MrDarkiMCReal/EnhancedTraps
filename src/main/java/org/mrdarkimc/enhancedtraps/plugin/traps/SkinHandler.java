package org.mrdarkimc.enhancedtraps.plugin.traps;


import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import org.mrdarkimc.enhancedtraps.plugin.traps.skins.BoxTrapSkin;

import java.util.HashMap;
import java.util.Map;

public class SkinHandler {
    private static BoxTrapSkin defaultSkin = null;
    public static Map<String, BoxTrapSkin> boxTrapList = new HashMap<>(); //эта мапа без .schem
    //public static Map<String, ParticleSkin> particleList = new HashMap<>();

//    public static void add(String name, Skinable s) {
//        if (s instanceof BoxTrapSkin skin)
//            boxTrapList.put(name, skin);
//        if (s instanceof ParticleSkin skin)
//            particleList.put(name, skin);
//    }
    public static void add(String name, BoxTrapSkin skin) {
            boxTrapList.put(name, skin);
    }

    @Nullable
    public static BoxTrapSkin defineBoxTrapSkin(Player player) {

        for (Map.Entry<String, BoxTrapSkin> entry : boxTrapList.entrySet()) {
            String permission = "enhancetraps." + entry.getKey();
            if (player.hasPermission(permission)) {
                return entry.getValue();
            }
        }
        return defaultSkin;
    }

}
