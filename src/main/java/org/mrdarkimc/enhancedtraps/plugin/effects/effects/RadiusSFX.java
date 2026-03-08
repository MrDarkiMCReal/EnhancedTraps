package org.mrdarkimc.enhancedtraps.plugin.effects.effects;

import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.mrdarkimc.enhancedtraps.API.effects.effectlist.SoundEffect;

public class RadiusSFX extends SoundEffect {
    private int radius;
    public RadiusSFX(Sound sound, float volume, float pitch, int radius) {
        super(sound, volume, pitch);
        this.radius = radius;
    }

    public RadiusSFX(Sound sound, int radius) {
        super(sound);
        this.radius = radius;
    }

    @Override
    public void execute(Player player) {
        Location loc = player.getLocation();
        player.getWorld().getNearbyEntities(loc, radius,radius,radius)
                .stream()
                .filter(e -> e instanceof Player)
                .map(e -> (Player) e)
                .forEach(p -> p.playSound(loc, sound, volume, pitch));
    }
}
