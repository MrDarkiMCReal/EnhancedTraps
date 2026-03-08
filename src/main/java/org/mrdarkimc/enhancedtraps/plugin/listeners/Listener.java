package org.mrdarkimc.enhancedtraps.plugin.listeners;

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
import org.mrdarkimc.enhancedtraps.EnhancedTraps;
import org.mrdarkimc.enhancedtraps.plugin.traps.TrapFactory;
import org.mrdarkimc.enhancedtraps.plugin.wrappers.WrapperHandler;

import java.util.List;

public class Listener implements org.bukkit.event.Listener, Reloadable {
    public List<String> blockedWorlds;

    public Listener() {
        Reloadable.register(this);
        deserealize();
    }
    public void deserealize(){
        blockedWorlds = EnhancedTraps.config.get().getStringList("general.blockedWorlds");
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
    public void wardenHeadListener (EntityDeathEvent e){
        if (e.getEntity().getType().equals(EntityType.WARDEN)){
            Location loc = e.getEntity().getLocation();


            loc.getWorld().dropItemNaturally(loc, TrapFactory.getDomainExpansion());
        }
    }


    @Override
    public void reload() {
        deserealize();
    }
}
