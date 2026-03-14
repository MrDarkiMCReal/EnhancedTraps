//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.Items.items;

import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.flags.StateFlag.State;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.mrdarkimc.SatanicLib.CooldownHandler.CooldownHandler;
import org.mrdarkimc.SatanicLib.messages.KeyedMessage;
import org.mrdarkimc.enhancedtraps.SatanicTraps;
import org.mrdarkimc.enhancedtraps.Items.ICustomItem;

//todo refactor  + в либу
public abstract class AbstractItem implements ICustomItem {
    public static CooldownHandler<Player> trapcooldownhandler = new CooldownHandler<>();
    public List<String> blockedWorlds;

    public AbstractItem() {
    }

    public void deserealize() {
        this.blockedWorlds = SatanicTraps.config.get().getStringList("general.blockedWorlds");
    }

    public abstract List<String> getBlockedWorlds();

//    public final void use(Player player) {
//        if (!canUseInWorld(player.getWorld())) {
//            new KeyedMessage(player, "messages.cant-Use-Trap-World", (Map) null).send();
//            return;
//        }
//        if (!canUseTrapHere(player.getLocation())) {
//            new KeyedMessage(player, "messages.cant-Use-Trap-Here", (Map) null).send();
//            return;
//        }
//        if (trapcooldownhandler.hasCooldown(player)) {
//            new KeyedMessage(player, "messages.cooldown", Map.of("{time}", trapcooldownhandler.getFormattedTime(player))).send();
//            return;
//        }
//        this.spawn(player);
//        this.getItemstack().setAmount(this.getItemstack().getAmount() - 1);
//        trapcooldownhandler.setCooldown(player, this.getCooldown());
//    }
    public final void use(Player player) {
        if (!isAllowedToPlaceTrap(player)) {
            return;
        }
        if (trapcooldownhandler.hasCooldown(player)) {
            new KeyedMessage(player, "messages.cooldown", Map.of("{time}", trapcooldownhandler.getFormattedTime(player))).send();
            return;
        }
        this.spawn(player);
        this.getItemstack().setAmount(this.getItemstack().getAmount() - 1);
        trapcooldownhandler.setCooldown(player, this.getCooldown());
    }

    //todo вот это в либу в region support
    public boolean isAllowedToPlaceTrap(Player player) {
        World world = BukkitAdapter.adapt(player.getWorld());
        RegionManager manager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(world);
        Location loc = player.getLocation();
        boolean canPlace = true;
        Iterator var6;
        ProtectedRegion applicableRegion;
        StateFlag.State flagState;
        if (this.getBlockedWorlds().contains(player.getWorld().getName())) {
            canPlace = false;
            var6 = manager.getApplicableRegions(BlockVector3.at(loc.getX(), loc.getY(), loc.getZ())).iterator();

            while (var6.hasNext()) {
                applicableRegion = (ProtectedRegion) var6.next();
                flagState = (StateFlag.State) applicableRegion.getFlag(SatanicTraps.CAN_USE_TRAP);
                if (flagState != null) {
                    if (flagState == State.DENY) {
                        canPlace = false;
                        break;
                    }

                    if (flagState == State.ALLOW) {
                        canPlace = true;
                        break;
                    }
                }
            }

            if (!canPlace) {
                (new KeyedMessage(player, "messages.cant-Use-Trap-World", (Map) null)).send();
                return false;
            } else {
                return true;
            }
        } else {
            var6 = manager.getApplicableRegions(BlockVector3.at(loc.getX(), loc.getY(), loc.getZ())).iterator();

            while (true) {
                if (var6.hasNext()) {
                    applicableRegion = (ProtectedRegion) var6.next();
                    flagState = (StateFlag.State) applicableRegion.getFlag(SatanicTraps.CAN_USE_TRAP);
                    if (flagState != State.DENY) {
                        if (flagState != null && !flagState.equals(State.ALLOW)) {
                            continue;
                        }

                        return true;
                    }

                    canPlace = false;
                }

                if (!canPlace) {
                    (new KeyedMessage(player, "messages.cant-Use-Trap-Here", (Map) null)).send();
                }

                return canPlace;
            }
        }
    }
}
