package org.mrdarkimc.enhancedtraps.API.effects.effectlist;

import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.mrdarkimc.enhancedtraps.API.effects.IEffect;

import java.util.List;
import java.util.Objects;

public class MinecraftEffect implements IEffect {
    private List<PotionEffect> ownerEffects;
    private List<PotionEffect> enemyEffects;
    int radius;

    public MinecraftEffect(List<PotionEffect> ownerEffects, List<PotionEffect> enemyEffects, int radius) {
        this.ownerEffects = ownerEffects;
        this.enemyEffects = enemyEffects;
        this.radius = radius;
    }

    @Override
    public void execute(Player player) {
        if (ownerEffects.isEmpty()) return;
        ownerEffects.forEach(player::addPotionEffect);
        if (enemyEffects.isEmpty()) return;
        player.getNearbyEntities(radius, radius, radius).stream()
                .filter(e -> e instanceof Player)
                .map(e -> ((Player) e).getPlayer())
                .filter(Objects::nonNull)
                .forEach(e -> ownerEffects.forEach(e::addPotionEffect));
    }


}
