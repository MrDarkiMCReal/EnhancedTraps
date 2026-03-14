//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.Items.items;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.mrdarkimc.enhancedtraps.pasters.DomainExpansion.DomainExpansionPaster;
import org.mrdarkimc.enhancedtraps.Items.ICustomItem;

public class DomainExpansionItem extends AbstractItem implements ICustomItem {
    private ItemStack stack;
    private List<String> blockedworlds = new ArrayList();

    public DomainExpansionItem() {
    }

    public ICustomItem setItem(ItemStack stack) {
        this.stack = stack;
        return this;
    }

    public ItemStack getItemstack() {
        return this.stack;
    }

    public void spawn(Player player) {
        (new DomainExpansionPaster()).spawn(player);
    }

    public int getCooldown() {
        return 600;
    }

    public List<String> getBlockedWorlds() {
        return this.blockedworlds;
    }
}
