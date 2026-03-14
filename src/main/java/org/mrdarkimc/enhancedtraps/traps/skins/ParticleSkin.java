//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.traps.skins;

import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.entity.Player;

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

    public String getName() {
        return this.name;
    }

    public Object getSkin() {
        return this;
    }

    public void spawn(Player player) {
        if (this.particleType != null) {
            Location loc = player.getLocation();
            loc.getWorld().spawnParticle(this.particleType, loc, this.amount, this.offsetX, this.offsetY, this.offsetZ, this.speed);
        }
    }
}
