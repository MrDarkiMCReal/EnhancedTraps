package org.mrdarkimc.enhancedtraps.plugin.traps;

import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.mrdarkimc.SatanicLib.Utils;
import org.mrdarkimc.SatanicLib.objectManager.interfaces.Reloadable;
import org.mrdarkimc.enhancedtraps.EnhancedTraps;
import org.mrdarkimc.enhancedtraps.plugin.UsableItems.items.UsableItemHandler;


import java.util.List;

public class TrapFactory implements Reloadable {
    public TrapFactory() {
        deserealize();
        Reloadable.register(this);
    }
    public static NamespacedKey isCustomTrap = new NamespacedKey(EnhancedTraps.getInstance(),"isCustomTrap");
//    public static NamespacedKey trap3by3 = new NamespacedKey(EnhancedTraps.getInstance(),"trap3b3");
//    public static NamespacedKey domainExpansion = new NamespacedKey(EnhancedTraps.getInstance(),"domainExpansion");

    private ItemStack dontTouchMe;
    private void deserealize(){
        ConfigurationSection section = EnhancedTraps.config.get().getConfigurationSection("trapItem");
        Material material = Material.valueOf(section.getString("id").toUpperCase());
        int customModelData = section.getInt("CMD");
        String displayname = Utils.translateHex(PlaceholderAPI.setPlaceholders(null,section.getString("displayname")));
        List<String> lore = section.getStringList("lore");
        lore.replaceAll(this::setLineToPH);
        lore.replaceAll(Utils::translateHex);
        dontTouchMe = new ItemStack(material);
        ItemMeta meta = dontTouchMe.getItemMeta();
        meta.setDisplayName(displayname);
        if (customModelData!=-1){
            meta.setCustomModelData(customModelData);
        }
        meta.getPersistentDataContainer().set(UsableItemHandler.customItem, PersistentDataType.STRING, UsableItemHandler.boxTrap.getKey());
        meta.setLore(lore);
        dontTouchMe.setItemMeta(meta);
    }
    public static ItemStack getDomainExpansion(){
        var i = new ItemStack(Material.DIAMOND_SWORD);
        var meta = i.getItemMeta();
        meta.setCustomModelData(10030);
        meta.setDisplayName(Utils.translateHex("&#f0ffffГолова вардена"));
        meta.getPersistentDataContainer().set(UsableItemHandler.customItem,PersistentDataType.STRING, UsableItemHandler.domainExpansion.getKey());
        i.setItemMeta(meta);
        return i;
    }
    String setLineToPH(String string){
        return PlaceholderAPI.setPlaceholders(null,string);
    }
    public ItemStack getTrap(int amount){
        ItemStack stackToReturn = dontTouchMe.clone();
        stackToReturn.setAmount(amount);
        return stackToReturn;
    }

    @Override
    public void reload() {
        deserealize();
    }
}
