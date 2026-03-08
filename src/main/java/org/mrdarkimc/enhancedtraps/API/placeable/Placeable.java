package org.mrdarkimc.enhancedtraps.API.placeable;

import org.bukkit.entity.Player;

public interface Placeable {
    //Placeable setItem(ItemStack stack);
    //ItemStack getItemstack();
    boolean canPlace(Player player);

    void spawn(Player player);
    //int getCooldown();

    //void use(Player player);
}
