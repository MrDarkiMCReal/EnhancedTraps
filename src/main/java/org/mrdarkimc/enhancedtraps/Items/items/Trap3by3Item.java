//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.Items.items;

import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.mrdarkimc.enhancedtraps.SatanicTraps;
import org.mrdarkimc.enhancedtraps.Items.ICustomItem;
import org.mrdarkimc.enhancedtraps.wrappers.WrapperHandler;

public class Trap3by3Item extends AbstractItem implements ICustomItem {
    ItemStack stack;
    int cooldown;
    public List<String> blockedWorlds;

    public Trap3by3Item() {
        this.deserealize();
    }

    public void deserealize() {
        this.blockedWorlds = SatanicTraps.config.get().getStringList("general.blockedWorlds");
        this.cooldown = SatanicTraps.config.get().getInt("general.cooldown", 45);
    }

    public List<String> getBlockedWorlds() {
        return this.blockedWorlds;
    }

    public ICustomItem setItem(ItemStack stack) {
        this.stack = stack;
        return this;
    }

    public ItemStack getItemstack() {
        return this.stack;
    }

    public void spawn(Player player) {
        WrapperHandler.getWPlayer(player).getTrapSkin().spawn(player);
    }

    public int getCooldown() {
        return this.cooldown;
    }
}
