package org.mrdarkimc.enhancedtraps.plugin.effects.effects;

import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;

import java.util.List;

public class AffectEnemyEffect extends AffectOwnerEffect {
    private int radius;
    public AffectEnemyEffect(List<PotionEffect> potionEffects, int radius) {
        super(potionEffects);
        this.radius = radius;
    }


    @Override
    public void execute(Player player) {
        player.getWorld().getNearbyEntities(player.getLocation(), radius, radius, radius)
                .stream()
                .filter(e -> e instanceof Player)
                .map(e -> (Player) e)
                .forEach(p -> {
                    if (!p.equals(player)) {
                        super.execute(p);
                    }
                });

    }
}
