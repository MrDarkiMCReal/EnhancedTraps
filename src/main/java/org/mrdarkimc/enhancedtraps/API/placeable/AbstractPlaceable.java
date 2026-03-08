package org.mrdarkimc.enhancedtraps.API.placeable;

import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.mrdarkimc.SatanicLib.CooldownHandler.CooldownHandler;
import org.mrdarkimc.SatanicLib.messages.KeyedMessage;
import org.mrdarkimc.enhancedtraps.EnhancedTraps;
import org.mrdarkimc.enhancedtraps.plugin.UsableItems.usables.AbstractUsable;

import java.util.List;

public abstract class AbstractPlaceable extends AbstractUsable implements Placeable {

    public static CooldownHandler<Player> trapcooldownhandler;
    static {
        trapcooldownhandler = new CooldownHandler();
    }
    public List<String> blockedWorlds;

    public AbstractPlaceable(int cooldown) {
        super(cooldown);
    }

    public void deserealize(){
        blockedWorlds = EnhancedTraps.config.get().getStringList("general.blockedWorlds");
    }
    public abstract List<String> getBlockedWorlds();
//    @Override
//    public final void use(Player player) {
//        spawn(player);
//    }

    @Override
    public boolean canPlace(Player player) {
        return isAllowedToPlaceTrap(player);
    }

    public boolean isAllowedToPlaceTrap(Player player) {
        World world = BukkitAdapter.adapt(player.getWorld());
        RegionManager manager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(world);
        Location loc = player.getLocation();
        boolean canPlace = true;
        if (getBlockedWorlds().contains(player.getWorld().getName())){
            canPlace = false;
            for (ProtectedRegion applicableRegion : manager.getApplicableRegions(BlockVector3.at(loc.getX(), loc.getY(), loc.getZ()))) {
                StateFlag.State flagState = applicableRegion.getFlag(EnhancedTraps.CAN_USE_TRAP);
                if (flagState == null){
                    continue;
                }
                if (flagState == StateFlag.State.DENY){
                    canPlace = false;
                    break;
                }
                if (flagState==StateFlag.State.ALLOW) {
                    canPlace = true;
                    break;
                }
            }
            if (!canPlace){
                new KeyedMessage(player,"messages.cant-Use-Trap-World",null).send();
                return false;
            }else return true;

        }
        for (ProtectedRegion applicableRegion : manager.getApplicableRegions(BlockVector3.at(loc.getX(), loc.getY(), loc.getZ()))) {
            StateFlag.State flagState = applicableRegion.getFlag(EnhancedTraps.CAN_USE_TRAP);
            if (flagState == StateFlag.State.DENY) {
                canPlace = false;
                break;
            }
            if (flagState == null || flagState.equals(StateFlag.State.ALLOW)) {
                return true;
            }

        }
        if (!canPlace) {
            new KeyedMessage(player,"messages.cant-Use-Trap-Here",null).send();
        }
        return canPlace;
    }
}
