package org.mrdarkimc.enhancedtraps.traps;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.mrdarkimc.SatanicLib.CooldownHandler.CooldownHandler;
import org.mrdarkimc.SatanicLib.registry.PerPlayerRegistry;
import org.mrdarkimc.SatanicLib.worldguard.RegionSupport;
import org.mrdarkimc.enhancedtraps.SatanicTraps;
import org.mrdarkimc.enhancedtraps.hooks.WEPaster;
import org.mrdarkimc.enhancedtraps.skins.Trap;
import org.mrdarkimc.enhancedtraps.skins.actions.TrapAction;
import org.mrdarkimc.enhancedtraps.wrappers.PlayerWrapper;
import org.mrdarkimc.enhancedtraps.wrappers.WrapperHandler;
import org.mrdarkimc.satanicitems.items.UsableItem;
import org.mrdarkimc.satanicitems.items.UseType;

import java.util.List;
public class BoxTrapItem implements UsableItem {
    private PerPlayerRegistry<Trap> registry = new PerPlayerRegistry<>();
    private CooldownHandler<Player> cooldown = new CooldownHandler<>();
    //todo часть вынести в abstract trap item
    @Override
    public void use(Player player) { //в аргументы добавить used item (itemstack) + UseType
        PlayerWrapper wPlayer = WrapperHandler.getWPlayer(player);

        Trap trap = wPlayer.getBoxtrap();

        WEPaster paster = trap.getPaster();
        paster.paste(player.getLocation());
        List<TrapAction> actions = trap.getActions();
        actions.forEach(e -> e.spawn(trap, stack, player));
        int activeTime = trap.getActiveTime();
        int cd = trap.getCooldownTime();
        Bukkit.getScheduler().runTaskLater(SatanicTraps.getInstance(),() -> paster.undo(),cd);
        actions.forEach(TrapAction::undo);
    }

    @Override
    public boolean canUse(Player player, List<UseType> list) {
        //not in rg
        //right click air or block
        // no shift
        if (!RegionSupport.isOwnerOrWirldRegion(player)) {
            //todo msg
            return false;
        }
        //if blockedworld
        //if blockedworld check flag that allows place trap
        //if trapRegion - false + msg
        return true;
    }
}
