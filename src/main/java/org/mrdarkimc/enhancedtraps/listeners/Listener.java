//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.listeners;

import java.util.List;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.mrdarkimc.SatanicLib.objectManager.interfaces.Reloadable;
import org.mrdarkimc.enhancedtraps.SatanicTraps;
import org.mrdarkimc.enhancedtraps.Items.ItemsHandler;
import org.mrdarkimc.enhancedtraps.traps.TrapFactory;
import org.mrdarkimc.enhancedtraps.wrappers.WrapperHandler;

public class Listener implements org.bukkit.event.Listener, Reloadable {
    public List<String> blockedWorlds;

    public Listener() {
        Reloadable.register(this);
        this.deserealize();
    }

    public void deserealize() {
        this.blockedWorlds = SatanicTraps.config.get().getStringList("general.blockedWorlds");
    }

    @EventHandler
    void onjoin(PlayerJoinEvent e) {
        WrapperHandler.addPlayer(e.getPlayer());
    }

    @EventHandler
    void onquit(PlayerQuitEvent e) {
        WrapperHandler.removePlayer(e.getPlayer());
    }

    @EventHandler
    void onInteract(PlayerInteractEvent event) {
        if ((event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK) && event.getHand().equals(EquipmentSlot.HAND)) {
            ItemStack stack = event.getPlayer().getInventory().getItemInMainHand();
            if (stack.getItemMeta() == null) {
                return;
            }

            if (!stack.getItemMeta().getPersistentDataContainer().has(ItemsHandler.customItem, PersistentDataType.STRING)) {
                return;
            }

            ItemsHandler.getByItemStack(stack).use(event.getPlayer());
        }

    }

    @EventHandler
    public void wardenHeadListener(EntityDeathEvent e) {
        if (e.getEntity().getType().equals(EntityType.WARDEN)) {
            Location loc = e.getEntity().getLocation();
            loc.getWorld().dropItemNaturally(loc, TrapFactory.getDomainExpansion());
        }

    }

    public void reload() {
        this.deserealize();
    }
}
