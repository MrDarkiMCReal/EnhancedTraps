package org.mrdarkimc.enhancedtraps.plugin.UsableItems.usables;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public interface Usable {
    boolean use(Player player, ItemStack usedItem);
    boolean hasCooldown(Player player);
}
