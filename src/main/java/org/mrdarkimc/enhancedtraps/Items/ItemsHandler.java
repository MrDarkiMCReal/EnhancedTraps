//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.Items;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.mrdarkimc.enhancedtraps.SatanicTraps;
import org.mrdarkimc.enhancedtraps.Items.items.DomainExpansionItem;
import org.mrdarkimc.enhancedtraps.Items.items.Trap3by3Item;

public class ItemsHandler {
    public static final NamespacedKey customItem = new NamespacedKey(SatanicTraps.getInstance(), "CustomItem");
    public static final NamespacedKey trap3by3 = new NamespacedKey(SatanicTraps.getInstance(), "Trap3by3");
    public static final NamespacedKey domainExpansion = new NamespacedKey(SatanicTraps.getInstance(), "DomainExpansionPaster");
    static Map<String, Supplier<ICustomItem>> items = new HashMap();//каждый раз реинициализация? не жирновато ли?

    public ItemsHandler() {
    }

    public static ICustomItem getByString(String key) {
        return (ICustomItem)((Supplier)items.get(key)).get();
    }
    //каждый раз реинициализация? не жирновато ли?
    public static ICustomItem getByItemStack(ItemStack stack) {
        String key = (String)stack.getItemMeta().getPersistentDataContainer().get(customItem, PersistentDataType.STRING);
        ICustomItem item = (ICustomItem)((Supplier)items.get(key)).get();
        System.out.println("item is: " + String.valueOf(item));
        return item.setItem(stack);
    }
    //каждый раз реинициализация? не жирновато ли?
    static {
        items.put(trap3by3.getKey(), Trap3by3Item::new);
        items.put(domainExpansion.getKey(), DomainExpansionItem::new);
    }
}
