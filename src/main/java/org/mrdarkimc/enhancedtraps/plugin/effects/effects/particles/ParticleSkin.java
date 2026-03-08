package org.mrdarkimc.enhancedtraps.plugin.effects.effects.particles;

import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.entity.Player;
import org.mrdarkimc.enhancedtraps.API.effects.Skinable;

public class ParticleSkin implements Skinable {
    String name;
    Particle particleType;
    int amount;
    double offsetX;
    double offsetY;
    double offsetZ;
    double speed;

    public ParticleSkin(String name, Particle particleType, int amount, double offsetX, double offsetY, double offsetZ, double speed) {
        this.name = name;
        this.particleType = particleType;
        this.amount = amount;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.offsetZ = offsetZ;
        this.speed = speed;
    }

    @Override
    public String getName() {
        return name;
    }

//    @Override
//    public Object getSkin() {
//        return this;
//    }

    @Override
    public void spawn(Player player) {
        if (particleType == null) {
            return;
        }
        Location loc = player.getLocation();
        loc.getWorld().spawnParticle(particleType, loc, amount, offsetX, offsetY, offsetZ, speed);
    }
}
