//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.traps;

import java.util.List;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.mrdarkimc.SatanicLib.Utils;
import org.mrdarkimc.SatanicLib.objectManager.interfaces.Reloadable;
import org.mrdarkimc.enhancedtraps.SatanicTraps;
import org.mrdarkimc.enhancedtraps.Items.ItemsHandler;

public class TrapFactory implements Reloadable {
    public static NamespacedKey isCustomTrap = new NamespacedKey(SatanicTraps.getInstance(), "isCustomTrap");
    private ItemStack dontTouchMe;

    public TrapFactory() {
        this.deserealize();
        Reloadable.register(this);
    }

    private void deserealize() {
        ConfigurationSection section = SatanicTraps.config.get().getConfigurationSection("trapItem");
        Material material = Material.valueOf(section.getString("id").toUpperCase());
        int customModelData = section.getInt("CMD");
        String displayname = Utils.translateHex(PlaceholderAPI.setPlaceholders((Player)null, section.getString("displayname")));
        List<String> lore = section.getStringList("lore");
        lore.replaceAll(this::setLineToPH);
        lore.replaceAll(Utils::translateHex);
        this.dontTouchMe = new ItemStack(material);
        ItemMeta meta = this.dontTouchMe.getItemMeta();
        meta.setDisplayName(displayname);
        if (customModelData != -1) {
            meta.setCustomModelData(customModelData);
        }

        meta.getPersistentDataContainer().set(ItemsHandler.customItem, PersistentDataType.STRING, ItemsHandler.trap3by3.getKey());
        meta.setLore(lore);
        this.dontTouchMe.setItemMeta(meta);
    }

    public static ItemStack getDomainExpansion() {
        ItemStack i = new ItemStack(Material.DIAMOND_SWORD);
        ItemMeta meta = i.getItemMeta();
        meta.setCustomModelData(10030);
        meta.setDisplayName(Utils.translateHex("&#f0ffffГолова вардена"));
        meta.getPersistentDataContainer().set(ItemsHandler.customItem, PersistentDataType.STRING, ItemsHandler.domainExpansion.getKey());
        i.setItemMeta(meta);
        return i;
    }

    String setLineToPH(String string) {
        return PlaceholderAPI.setPlaceholders((Player)null, string);
    }

    public ItemStack getTrap(int amount) {
        ItemStack stackToReturn = this.dontTouchMe.clone();
        stackToReturn.setAmount(amount);
        return stackToReturn;
    }

    public void reload() {
        this.deserealize();
    }
}
