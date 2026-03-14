//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.traps.customEffects;

import org.bukkit.entity.Player;

public interface IEffect {
    void applyEffectTo(Player var1);

    public static enum Target {
        owner,
        enemy;

        private Target() {
        }
    }
}
