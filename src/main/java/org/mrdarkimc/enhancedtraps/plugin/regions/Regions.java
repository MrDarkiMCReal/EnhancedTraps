package org.mrdarkimc.enhancedtraps.plugin.regions;

import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.scheduler.BukkitRunnable;
import org.mrdarkimc.SatanicLib.worldguard.RegionSupport;
import org.mrdarkimc.enhancedtraps.EnhancedTraps;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class Regions {
    public static ProtectedRegion createTimedProtectedRegion(Location center, int removeTime, int radius) {
        RegionManager manager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(this.adaptedWorld);

        ProtectedRegion region = RegionSupport.newRegionClaimer()
                .usingRegionName("EnhancedTraps")
                .usingWorld(center.getWorld())
                .createAt(center, radius)
                .blockAllCommandExcept(Set.of("spawn"))
                .addFlag(Flags.BUILD, StateFlag.State.DENY)
                .addFlag(Flags.PVP, StateFlag.State.ALLOW)
                .addFlag(Flags.OTHER_EXPLOSION, StateFlag.State.DENY)
                //.addFlag(Flags.BLOCK_PLACE, StateFlag.State.DENY)
                //.addFlag(Flags.USE, StateFlag.State.ALLOW)
                //.addFlag(Flags.CHEST_ACCESS, StateFlag.State.DENY)
                .withPrioity(10)
                .addFlag(EnhancedTraps.CAN_USE_TRAP, StateFlag.State.DENY)
                .buildAndClaim();
        String actualRegionName = region.getId();
        new BukkitRunnable() {

            @Override
            public void run() {
                manager.removeRegion(actualRegionName);
                Bukkit.getLogger().warning("[TRAPS-LOG-DELETE] Трапка удалена успешно: " + actualRegionName);
            }
        }.runTaskLater(EnhancedTraps.getInstance(), removeTime * 20L);
        return region;
    }
}
