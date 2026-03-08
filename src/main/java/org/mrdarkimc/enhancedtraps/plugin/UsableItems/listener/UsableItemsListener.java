package org.mrdarkimc.enhancedtraps.plugin.UsableItems.listener;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.mrdarkimc.enhancedtraps.plugin.UsableItems.items.UsableItemHandler;
import org.mrdarkimc.enhancedtraps.plugin.UsableItems.usables.Usable;

import java.util.List;

//todo redo in lib. но надо что бы либа была полноценным плагином
public class UsableItemsListener implements Listener {
    private UsableItemsListener() {
    }

    private static UsableItemsListener singleton;

    public static UsableItemsListener register() {
        if (singleton != null) return singleton;
        return new UsableItemsListener(); //бредик, кто его регать будет?
    }

    //private final CooldownHandler<Player> itemCooldown = new CooldownHandler<>();

    @EventHandler
    void onInteract(PlayerInteractEvent event) {
        if ((event.getAction() == Action.RIGHT_CLICK_AIR) || (event.getAction() == Action.RIGHT_CLICK_BLOCK)) {
            Material type = event.getClickedBlock().getType(); //задефать сундуки, шалкера, юзабельные блоки двери кнопки рычаги
            if (type != null) {
                //List<Material> blockedBlocks = List.of(Material.CHEST, Material.ENDER_CHEST, Material.SHULKER_BOX);
                List<String> blocked = List.of("CHEST", "ENDER_CHEST", "SHULKER_BOX", "DOOR", "BUTTON");
                for (String s : blocked) {
                    if (s.contains(type.toString())) {
                        return;
                    }
                }
            }
            if (event.getHand().equals(EquipmentSlot.HAND)) {
                Player player = event.getPlayer();
                ItemStack stack = event.getPlayer().getInventory().getItemInMainHand();
                if (stack.getItemMeta() == null)
                    return;
                if (!stack.getItemMeta().getPersistentDataContainer().has(UsableItemHandler.customItem, PersistentDataType.STRING))
                    return;


//                UsableItem usable = UsableItemHandler.getUsableByStack(stack);
//                usable.use(player);

                Usable usable2 = UsableItemHandler.getUsableByItemStack(stack);
                usable2.use(player, stack);

//                Placeable placeable = UsableItemHandler.getUsableByItemStack(stack);
//                if (placeable== null)//todo потенциально может не работать из-за этого
//                    return;
//                if (placeable.canPlace(player)) {
//                    if (itemCooldown.hasCooldown(player)) {
//                        String formattedTime = itemCooldown.getFormattedTime(player);
//                        new KeyedMessage(player, "messages.cooldown", Map.of("{time}", formattedTime)).send();
//                        return;
//                    }
//                    ItemDescription description = UsableItemHandler.getItemDescription(stack);
//                    placeable.spawn(player);
//                    stack.setAmount(stack.getAmount() - 1);
//                    itemCooldown.setCooldown(player, description.getCooldown());
//                    player.setCooldown(stack.getType(),description.getCooldown());
                }
            }
        }
    }

