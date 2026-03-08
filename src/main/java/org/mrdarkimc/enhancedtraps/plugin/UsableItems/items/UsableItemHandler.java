package org.mrdarkimc.enhancedtraps.plugin.UsableItems.items;

import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.mrdarkimc.enhancedtraps.EnhancedTraps;
import org.mrdarkimc.enhancedtraps.plugin.UsableItems.usables.Usable;

import java.util.HashMap;
import java.util.Map;

public class UsableItemHandler {
    public static final NamespacedKey customItem = new NamespacedKey(EnhancedTraps.getInstance(), "CustomItemType".toLowerCase());


    private static final Map<String, Usable> items= new HashMap<>();
    public static boolean registerNewUsable(NamespacedKey key, Usable usable){
        if (items.containsKey(key.getKey())){
            Bukkit.getLogger().warning("[SatanicCore] Usable item: " + key + " cannot be registered.");
            Bukkit.getLogger().warning("[SatanicCore] Its already exists with that type of key.");
            Bukkit.getLogger().warning("[SatanicCore] Ignoring this item");
            return false;
        }
        items.put(key.getKey(),usable);
        return true;
    }

    public static Usable getUsableByItemStack(ItemStack stack) {
        String name = stack.getItemMeta().getPersistentDataContainer().get(customItem, PersistentDataType.STRING);
        return items.get(name);
    }

//    public static PhysicalItem getItemDescription(ItemStack stack) {
//        String name = stack.getItemMeta().getPersistentDataContainer().get(customItem, PersistentDataType.STRING);
//        NamespacedKey namespacedKey = NamespacedKey.fromString(name, EnhancedTraps.getInstance());
//        return itemDescriptionMap.get(namespacedKey);
//    }
    public static ItemStack setCustomItem(ItemStack stack, NamespacedKey key) {
        ItemMeta itemMeta = stack.getItemMeta();
        itemMeta.getPersistentDataContainer().set(customItem, PersistentDataType.STRING, key.getKey().toLowerCase());
        stack.setItemMeta(itemMeta);
        return stack;
    }

}
