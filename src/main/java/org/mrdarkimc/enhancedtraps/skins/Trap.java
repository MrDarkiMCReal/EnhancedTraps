package org.mrdarkimc.enhancedtraps.skins;

import org.mrdarkimc.enhancedtraps.hooks.WEPaster;
import org.mrdarkimc.enhancedtraps.skins.actions.TrapAction;

import java.util.List;

public interface Trap {
    public WEPaster getPaster();
    //вот тут наверное нужен Paster
    public List<TrapAction> getActions();
    public int getActiveTime();
    public int getCooldownTime();
}
