package org.mrdarkimc.enhancedtraps.plugin.items;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.mrdarkimc.enhancedtraps.EnhancedTraps;
import org.mrdarkimc.enhancedtraps.plugin.UsableItems.items.UsableItemHandler;
import org.mrdarkimc.enhancedtraps.plugin.placeable.BoxTrap.BoxTrap;
import org.mrdarkimc.enhancedtraps.plugin.placeable.DomainExpansion.DomainExpansionUsable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TrapItemFactory {
    /**
     * Класс отвечает за физические предметы и за их фичу(usable) при использовании.<br>
     * <br>
     * Каждый NameSpaceKey это кастомный предмет.<br>
     * <br>
     * UsableItemHandler.registerNewUsable вызывается, что бы зарегистрировать юзабельную функцию<br>
     * <br>
     * deserealize используется что бы десериализировать физический предмет и кэшировать его<br>
     */
    private static Map<String, ItemStack> items = new HashMap<>();
    public static final NamespacedKey boxTrap = new NamespacedKey(EnhancedTraps.getInstance(), "Trap3by3".toLowerCase()); //стринг ключ должен совпадать с тем, что есть в конфиге
    public static final NamespacedKey domainExpansion = new NamespacedKey(EnhancedTraps.getInstance(), "DomainExpansionUsable".toLowerCase());
    public static final NamespacedKey autoShelter = new NamespacedKey(EnhancedTraps.getInstance(), "autoshelter".toLowerCase());

    {
        UsableItemHandler.registerNewUsable(boxTrap, new BoxTrap(45));
        deserialize(boxTrap);
        UsableItemHandler.registerNewUsable(domainExpansion, new DomainExpansionUsable(45));
        deserialize(domainExpansion);
        //UsableItemHandler.registerNewUsable(autoShelter, new AutoShelter()); //todo
    }
    /**
     * Создание нового предмета.<br>
     * <br>
     * Добавляем namespacekey.<br>
     * <br>
     * Вызываем register и deserialize<br>
     * <br>
     * в конфиге ставим название ключ предмета такой же как ключ у namespacekey<br>
     */
//    public static void addNewItem(String name, ItemStack stack, NamespacedKey triggerKey, Usable usable) {
//        UsableItemHandler.setCustomItem(stack, triggerKey);
//        UsableItemHandler.registerNewUsable(triggerKey, usable);
//        items.put(name, stack);
//    }


    public static ItemStack getItem(String name) {
        ItemStack stack = items.get(name);
        return stack != null ? stack.clone() : null;
    }
    public static ItemStack getItem(NamespacedKey key) {
        ItemStack stack = items.get(key.getKey());
        return stack != null ? stack.clone() : null;
    }

    private ItemStack deserialize(NamespacedKey key) {
        ConfigurationSection item = EnhancedTraps.config.get().getConfigurationSection("items." + key.getKey().toLowerCase());
        Material material = Material.valueOf(item.getString("id"));
        String displayname = item.getString("displayname");
        List<String> lore = item.getStringList("lore");
        int CMD = item.getInt("CMD");
        ItemStack stack = new ItemStack(material);
        ItemMeta itemMeta = stack.getItemMeta();
        if (lore != null && !lore.isEmpty()) {
            itemMeta.setLore(lore);
        }
        if (CMD != -1) {
            itemMeta.setCustomModelData(CMD);
        }
        itemMeta.setDisplayName(displayname);
        //itemMeta.getPersistentDataContainer().set(UsableItemHandler.customItem, PersistentDataType.STRING, name);
        stack.setItemMeta(itemMeta);
        UsableItemHandler.setCustomItem(stack, key);
        items.put(boxTrap.getKey(), stack);
        return stack;
    }
}
