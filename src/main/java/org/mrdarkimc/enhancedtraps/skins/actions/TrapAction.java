package org.mrdarkimc.enhancedtraps.skins.actions;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.mrdarkimc.enhancedtraps.skins.Trap;

public interface TrapAction {
    //todo itemstack unsure
    public void spawn(Trap trap, ItemStack stack, Player player);
    public void undo();
}
