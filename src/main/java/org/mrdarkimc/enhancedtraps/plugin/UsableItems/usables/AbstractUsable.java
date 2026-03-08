package org.mrdarkimc.enhancedtraps.plugin.UsableItems.usables;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.mrdarkimc.SatanicLib.CooldownHandler.CooldownHandler;
import org.mrdarkimc.SatanicLib.messages.KeyedMessage;

import java.util.Map;
import java.util.UUID;

public abstract class AbstractUsable implements Usable{
    private static int cooldown;

    public AbstractUsable(int cooldown) {
        this.cooldown = cooldown;
    }

    private static CooldownHandler<UUID> handler = new CooldownHandler<>();
    @Override
    public boolean hasCooldown(Player player) {
        if (handler.hasCooldown(player.getUniqueId())) {
            String formattedTime = handler.getFormattedTime(player.getUniqueId());
            new KeyedMessage(player, "messages.cooldown", Map.of("{time}", formattedTime)).send();
            return true;
        }
        return false;
    }
    public static void setCooldown(Player player){
        handler.setCooldown(player.getUniqueId(), cooldown);
    }
    /**
     * To call this function use following command: super.use(player,stack);
     **/

    @Override
    public boolean use(Player player, ItemStack usedItem){
        if (handler.hasCooldown(player.getUniqueId())) {
            String formattedTime = handler.getFormattedTime(player.getUniqueId());
            new KeyedMessage(player, "messages.cooldown", Map.of("{time}", formattedTime)).send();
            return false;
        }
        player.setCooldown(usedItem.getType(),cooldown);
        setCooldown(player);
        usedItem.setAmount(usedItem.getAmount()-1);
        return true;
    }
}
