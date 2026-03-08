package org.mrdarkimc.enhancedtraps.plugin.placeable.DomainExpansion;

import com.sk89q.worldedit.extent.clipboard.Clipboard;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;
import org.mrdarkimc.enhancedtraps.API.placeable.AbstractPlaceable;
import org.mrdarkimc.enhancedtraps.EnhancedTraps;
import org.mrdarkimc.enhancedtraps.plugin.UsableItems.usables.Usable;
import org.mrdarkimc.enhancedtraps.plugin.hooks.WGSchemLoader;
import org.mrdarkimc.enhancedtraps.plugin.placeable.DomainExpansion.utils.AnimatedSphere;
import org.mrdarkimc.enhancedtraps.plugin.placeable.DomainExpansion.utils.Sphere;
import org.mrdarkimc.enhancedtraps.plugin.placeable.DomainExpansion.utils.SphereParticle;
import org.mrdarkimc.enhancedtraps.plugin.regions.Regions;

import java.util.ArrayList;
import java.util.List;

public class DomainExpansionUsable extends AbstractPlaceable {
    private List<String> blockedWorlds = new ArrayList<>();

    public DomainExpansionUsable(int cooldown) {
        super(cooldown);
    }

    @Override
    public void spawn(Player player) {
        Location loc = player.getLocation();
        playSoundToNearPlayers(player);
        SphereParticle.spawnParticleSphere(loc, 29, 1000, Particle.SOUL_FIRE_FLAME);
        Regions.createTimedProtectedRegion(loc, 37, 45);
        new BukkitRunnable() {
            @Override
            public void run() {
                new Sphere().spawn(player, loc);
            }
        }.runTaskLater(EnhancedTraps.getInstance(), 10);

        Clipboard board = WGSchemLoader.clipboardMap.get("AnimatedSphere.schem");
        new BukkitRunnable() {
            @Override
            public void run() {
                new AnimatedSphere(board).spawn(player, loc);
            }
        }.runTaskLater(EnhancedTraps.getInstance(), 10 + (6 * 3L));
    }

    void playSoundToNearPlayers(Player player) {
        player.getWorld().getNearbyEntities(player.getLocation(), 45, 45, 45)
                .stream()
                .filter(e -> e instanceof Player)
                .map(e -> (Player) e)
                .forEach(p -> p.playSound(player.getLocation(), Sound.ENTITY_WARDEN_ROAR, 0.5F, 1));
    }

    @Override
    public List<String> getBlockedWorlds() {
        return blockedWorlds;
    }


    @Override
    public boolean use(Player player, ItemStack usedItem) {
        if (!super.use(player,usedItem)) return false;
        spawn(player); return true;
    }
}
