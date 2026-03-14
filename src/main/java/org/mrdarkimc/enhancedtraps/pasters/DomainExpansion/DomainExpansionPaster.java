//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.pasters.DomainExpansion;

import com.sk89q.worldedit.extent.clipboard.Clipboard;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.mrdarkimc.enhancedtraps.SatanicTraps;
import org.mrdarkimc.enhancedtraps.IBlockPaste;
import org.mrdarkimc.enhancedtraps.pasters.DomainExpansion.utils.AnimatedSphere;
import org.mrdarkimc.enhancedtraps.pasters.DomainExpansion.utils.Sphere;
import org.mrdarkimc.enhancedtraps.pasters.DomainExpansion.utils.SphereParticle;
import org.mrdarkimc.enhancedtraps.hooks.WGSchemLoader;
import org.mrdarkimc.enhancedtraps.regions.Regions;

//todo у каждого типа трапки свой кд
public class DomainExpansionPaster implements IBlockPaste {
    public DomainExpansionPaster() {
    }

    public void spawn(final Player player) {
        final Location loc = player.getLocation();
        this.playSoundToNearPlayers(player);
        SphereParticle.spawnParticleSphere(loc, 29.0, 1000, Particle.SOUL_FIRE_FLAME);
        Regions.createTimedProtectedRegion(loc, 37, 45);
        (new BukkitRunnable() {
            public void run() {
                (new Sphere()).spawn(player, loc);
            }
        }).runTaskLater(SatanicTraps.getInstance(), 10L);
        final Clipboard board = (Clipboard)WGSchemLoader.clipboardMap.get("AnimatedSphere.schem");
        (new BukkitRunnable() {
            public void run() {
                (new AnimatedSphere(board)).spawn(player, loc);
            }
        }).runTaskLater(SatanicTraps.getInstance(), 28L);
    }

    void playSoundToNearPlayers(Player player) {
        player.getWorld().getNearbyEntities(player.getLocation(), 45.0, 45.0, 45.0).stream().filter((e) -> {
            return e instanceof Player;
        }).map((e) -> {
            return (Player)e;
        }).forEach((p) -> {
            p.playSound(player.getLocation(), Sound.ENTITY_WARDEN_ROAR, 0.5F, 1.0F);
        });
    }
}
