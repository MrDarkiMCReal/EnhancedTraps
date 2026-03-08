package org.mrdarkimc.enhancedtraps.plugin.wrappers;

import org.bukkit.entity.Player;
import org.mrdarkimc.SatanicLib.objectManager.interfaces.Reloadable;
import org.mrdarkimc.enhancedtraps.plugin.traps.SkinHandler;
import org.mrdarkimc.enhancedtraps.plugin.traps.skins.BoxTrapSkin;
import org.mrdarkimc.enhancedtraps.plugin.traps.skins.ParticleSkin;

import java.util.Map;


public class PlayerWrapper implements Reloadable {

    Player player;
    BoxTrapSkin trapSkin = null;
    ParticleSkin particleSkin = null;
    public Player getPlayer(){
        return player;
    }

    public PlayerWrapper(Player player) {
        this.player = player;
        Reloadable.register(this);
        updateSkins();
    }
    public void useTrap(){
        if (trapSkin == null)
            return;
//        ItemStack stack = player.getInventory().getItemInMainHand();
//        CooldownHandlerOld.setCooldown(player, trapSkin.getCooldown());
//        //player.setCooldown(Material.NETHER_STAR,trapSkin.getCooldown());
//        stack.setAmount(stack.getAmount()-1);
        trapSkin.spawn(player);
        particleSkin.spawn(player);
    }
    public void calculateTrapSkin(){
        for (Map.Entry<String, BoxTrapSkin> trap : SkinHandler.boxTrapList.entrySet()) {
            String trapname = trap.getKey();
            if (player.hasPermission("enhancedtraps." + trapname)){
                trapSkin = trap.getValue();
                return;
            }
        }
    }

    public BoxTrapSkin getTrapSkin() {
        return trapSkin;
    }

    public void calculateParticleSkin(){
        for (Map.Entry<String, ParticleSkin> trap : SkinHandler.particleList.entrySet()) {

            String particlename = trap.getKey();
            if (player.hasPermission("enhancedtraps." + particlename)){
                particleSkin = trap.getValue();
                return;
            }
        }
            particleSkin = new ParticleSkin("empty",null,0,0,0,0,0);
    }
    public void updateSkins(){
        calculateParticleSkin();
        calculateTrapSkin();
    }


    @Override
    public void reload() {
        updateSkins();
    }
}
