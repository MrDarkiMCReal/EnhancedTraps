package org.mrdarkimc.enhancedtraps.plugin.traps.customEffects;

import org.bukkit.entity.Player;

public interface IEffectOld {
    enum Target {
        owner,enemy
    }
    void applyEffectTo(Player player);
}
