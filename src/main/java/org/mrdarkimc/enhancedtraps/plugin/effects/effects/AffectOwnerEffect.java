package org.mrdarkimc.enhancedtraps.plugin.effects.effects;

import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.mrdarkimc.enhancedtraps.API.effects.OnUseEffect;

import java.util.List;

public class AffectOwnerEffect implements OnUseEffect {
    public List<PotionEffect> potionEffects;

    public AffectOwnerEffect(List<PotionEffect> potionEffects) {
        this.potionEffects = potionEffects;
    }

    @Override
    public void execute(Player player) {

    }

    @Override
    public void executeOnUse(Player player) {
        potionEffects.forEach(player::addPotionEffect);
    }
}
