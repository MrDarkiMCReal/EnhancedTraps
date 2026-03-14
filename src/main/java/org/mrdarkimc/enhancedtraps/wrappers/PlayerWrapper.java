//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.wrappers;

import java.util.Iterator;
import java.util.Map;
import org.bukkit.Particle;
import org.bukkit.entity.Player;
import org.mrdarkimc.SatanicLib.objectManager.interfaces.Reloadable;
import org.mrdarkimc.enhancedtraps.traps.SkinHandler;
import org.mrdarkimc.enhancedtraps.traps.skins.BlockSkinTrap;
import org.mrdarkimc.enhancedtraps.traps.skins.ParticleSkin;

public class PlayerWrapper implements Reloadable {
    Player player;
    BlockSkinTrap trapSkin = null;
    ParticleSkin particleSkin = null;

    public Player getPlayer() {
        return this.player;
    }

    public PlayerWrapper(Player player) {
        this.player = player;
        Reloadable.register(this);
        this.updateSkins();
    }

    public void useTrap() {
        if (this.trapSkin != null) {
            this.trapSkin.spawn(this.player);
            this.particleSkin.spawn(this.player);
        }
    }

    public void calculateTrapSkin() {
        Iterator var1 = SkinHandler.trapList.entrySet().iterator();

        Map.Entry trap;
        String trapname;
        do {
            if (!var1.hasNext()) {
                return;
            }

            trap = (Map.Entry)var1.next();
            trapname = (String)trap.getKey();
        } while(!this.player.hasPermission("enhancedtraps." + trapname));

        this.trapSkin = (BlockSkinTrap)trap.getValue();
    }

    public BlockSkinTrap getTrapSkin() {
        return this.trapSkin;
    }

    public void calculateParticleSkin() {
        Iterator var1 = SkinHandler.particleList.entrySet().iterator();

        Map.Entry trap;
        String particlename;
        do {
            if (!var1.hasNext()) {
                this.particleSkin = new ParticleSkin("empty", (Particle)null, 0, 0.0, 0.0, 0.0, 0.0);
                return;
            }

            trap = (Map.Entry)var1.next();
            particlename = (String)trap.getKey();
        } while(!this.player.hasPermission("enhancedtraps." + particlename));

        this.particleSkin = (ParticleSkin)trap.getValue();
    }

    public void updateSkins() {
        this.calculateParticleSkin();
        this.calculateTrapSkin();
    }

    public void reload() {
        this.updateSkins();
    }
}
