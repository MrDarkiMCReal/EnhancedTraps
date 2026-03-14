//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.Items;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
//todo refactor  + в либу
public interface ICustomItem {
    ICustomItem setItem(ItemStack var1);

    ItemStack getItemstack();

    void spawn(Player var1);

    int getCooldown();

    void use(Player var1);
}
