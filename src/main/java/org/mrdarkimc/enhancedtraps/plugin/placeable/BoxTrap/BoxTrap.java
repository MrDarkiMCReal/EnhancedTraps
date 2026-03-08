package org.mrdarkimc.enhancedtraps.plugin.placeable.BoxTrap;

import org.bukkit.entity.Player;

import org.bukkit.inventory.ItemStack;
import org.mrdarkimc.SatanicLib.messages.Message;
import org.mrdarkimc.enhancedtraps.API.placeable.AbstractPlaceable;
import org.mrdarkimc.enhancedtraps.EnhancedTraps;
import org.mrdarkimc.enhancedtraps.plugin.traps.SkinHandler;
import org.mrdarkimc.enhancedtraps.plugin.traps.skins.BoxTrapSkin;


import java.util.List;

public class BoxTrap extends AbstractPlaceable {
    public List<String> blockedWorlds;

    {
        deserealize();
    }

    public BoxTrap(int cooldown) {
        super(cooldown);
    }

    public void deserealize() {
        blockedWorlds = EnhancedTraps.config.get().getStringList("general.blockedWorlds");
        //cooldown  = EnhancedTraps.config.get().getInt("general.cooldown",20); //todo
    }

    @Override
    public List<String> getBlockedWorlds() {
        return blockedWorlds;
    }


    @Override
    public void spawn(Player player) {
        BoxTrapSkin boxTrapSkin = SkinHandler.defineBoxTrapSkin(player);
        if (boxTrapSkin != null) {
            boxTrapSkin.spawn(player);
            return;
        }
        new Message(player, "&cВладелец накосячил. Я извиняюсь, но скин на трапку не удалось определить. Это значит, что я забыл выдать права. Напишите создателю пожалуйста.", null).send();
    }

    @Override
    public boolean use(Player player, ItemStack usedItem) {
        if (!super.use(player,usedItem)) return false;
        if (!canPlace(player)) return false;
        BoxTrapSkin boxTrapSkin = SkinHandler.defineBoxTrapSkin(player);
        if (boxTrapSkin != null) {
            boxTrapSkin.spawn(player);
            return true;
        }
        new Message(player, "&cВладелец накосячил. Я извиняюсь, но скин на трапку не удалось определить. Это значит, что я забыл выдать права. Напишите создателю пожалуйста.", null).send();
        return false;
    }
}
