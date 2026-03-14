//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.regions;

import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.flags.StateFlag.State;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.scheduler.BukkitRunnable;
import org.mrdarkimc.enhancedtraps.SatanicTraps;

public class Regions {
    public Regions() {
    }

    public static void createTimedProtectedRegion(Location center, int removeTime, int radius) {
        World world = BukkitAdapter.adapt(center.getWorld());
        double x = center.getX();
        double y = center.getY();
        double z = center.getZ();
        double minX = x - (double)radius;
        double minY = y - (double)radius;
        double minZ = z - (double)radius;
        double maxX = x + (double)radius;
        double maxY = y + (double)radius;
        double maxZ = z + (double)radius;
        final RegionManager manager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(world);
        String var10000 = UUID.randomUUID().toString();
        final String regionName = "SatanicTraps-" + var10000.substring(0, 8);
        ProtectedRegion region = new ProtectedCuboidRegion(regionName, BlockVector3.at(minX, minY, minZ), BlockVector3.at(maxX, maxY, maxZ));
        Set<String> allowedCommands = new HashSet();
        region.setFlag(Flags.ALLOWED_CMDS, allowedCommands);
        region.setFlag(Flags.BUILD, State.DENY);
        region.setFlag(Flags.PVP, State.ALLOW);
        region.setFlag(Flags.OTHER_EXPLOSION, State.DENY);
        region.setPriority(10);
        region.setFlag(SatanicTraps.CAN_USE_TRAP, State.DENY);
        manager.addRegion(region);
        StringBuilder loc = new StringBuilder();
        loc.append(center.getWorld().getName());
        loc.append(" ");
        loc.append(String.valueOf((int)x));
        loc.append(" ");
        loc.append((int)y);
        loc.append(" ");
        loc.append((int)z);
        Bukkit.getLogger().warning("[TRAPS-LOG-CREATE] Делаю Регион для трапки: " + regionName);
        Bukkit.getLogger().warning("[TRAPS-LOG-CREATE] Локация: " + loc.toString());
        (new BukkitRunnable() {
            public void run() {
                manager.removeRegion(regionName);
                Bukkit.getLogger().warning("[TRAPS-LOG-DELETE] Трапка удалена успешно: " + regionName);
            }
        }).runTaskLater(SatanicTraps.getInstance(), (long)removeTime * 20L);
    }
}
