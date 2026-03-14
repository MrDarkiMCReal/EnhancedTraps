package org.mrdarkimc.enhancedtraps.pasters.boxtrap;

import com.sk89q.worldedit.extent.clipboard.Clipboard;
import org.bukkit.Location;
import org.mrdarkimc.enhancedtraps.hooks.WEPaster;

public class BoxTrapPaster implements WEPaster {
    private final Clipboard clipboard;

    public BoxTrapPaster(Clipboard clipboard) {
        this.clipboard = clipboard;
    }

    @Override
    public void paste(Location loc) {

    }
}
