package org.mrdarkimc.enhancedtraps.skins;

import org.mrdarkimc.enhancedtraps.hooks.WEPaster;
import org.mrdarkimc.enhancedtraps.skins.actions.TrapAction;

import java.util.List;

public class TrapImpl implements Trap {
    private final WEPaster paster;
    private final List<TrapAction> actions;
    private final int cooldownTime;
    private final int activeTime;

    public TrapImpl(WEPaster paster, List<TrapAction> actions, int cooldownTime, int activeTime) {
        this.paster = paster;
        this.actions = actions;
        this.cooldownTime = cooldownTime;
        this.activeTime = activeTime;
    }


    @Override
    public WEPaster getPaster() {
        return paster;
    }

    @Override
    public List<TrapAction> getActions() {
        return actions;
    }

    @Override
    public int getActiveTime() {
        return activeTime;
    }

    @Override
    public int getCooldownTime() {
        return cooldownTime;
    }
}
