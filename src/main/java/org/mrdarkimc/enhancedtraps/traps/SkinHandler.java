//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.traps;

import java.util.HashMap;
import java.util.Map;
import org.mrdarkimc.enhancedtraps.traps.skins.BlockSkinTrap;
import org.mrdarkimc.enhancedtraps.traps.skins.ParticleSkin;
import org.mrdarkimc.enhancedtraps.traps.skins.Skinable;

public class SkinHandler {
    public static Map<String, BlockSkinTrap> trapList = new HashMap();
    public static Map<String, ParticleSkin> particleList = new HashMap();

    public SkinHandler() {
    }

    public static void add(Skinable s) {
        if (s instanceof BlockSkinTrap) {
            trapList.put(s.getName(), (BlockSkinTrap)s);
        }

        if (s instanceof ParticleSkin) {
            particleList.put(s.getName(), (ParticleSkin)s);
        }

    }
}
