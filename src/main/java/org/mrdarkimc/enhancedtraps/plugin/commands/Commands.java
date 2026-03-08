package org.mrdarkimc.enhancedtraps.plugin.commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;
import org.mrdarkimc.SatanicLib.Utils;
import org.mrdarkimc.SatanicLib.objectManager.interfaces.Reloadable;
import DomainExpansionUsable;
import org.mrdarkimc.enhancedtraps.EnhancedTraps;
import org.mrdarkimc.enhancedtraps.plugin.traps.TrapFactory;
import org.mrdarkimc.enhancedtraps.plugin.wrappers.WrapperHandler;

public class Commands implements CommandExecutor {
    //WorldGuardHook hook = EnhancedTraps.hook;

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
        if (!commandSender.hasPermission("enhancedtraps.admin.permission")){
            return true;
        }
        if (strings.length < 1) {
            commandSender.sendMessage(Utils.translateHex("   "));
            commandSender.sendMessage(Utils.translateHex("                   &#D40092MrDarkiMC's EnhancedTraps"));
            commandSender.sendMessage(Utils.translateHex("   "));
            commandSender.sendMessage(Utils.translateHex("    &#D40092/" + command.getName() + " try&r&7 - заспавнить трапку"));
            commandSender.sendMessage(Utils.translateHex("    &#D40092/" + command.getName() + " give ник кол-во&r&7 - дать трапку игроку"));
            commandSender.sendMessage(Utils.translateHex("    &#D40092/" + command.getName() + " update&r&7 - обновить скины игроку"));
            commandSender.sendMessage(Utils.translateHex("    &#D40092/" + command.getName() + " reload&r&7 - перезагрузить кэш"));
            commandSender.sendMessage(Utils.translateHex("    &#D40092ET-canUseTrap&7 - флаг для WorldGuard"));
            commandSender.sendMessage(Utils.translateHex("    &7После выдачи игроку прав, нужно вызвать /et update Ник"));
            commandSender.sendMessage(Utils.translateHex("   "));
            return true;
        }
        switch (strings[0]) {
            case "try":
                if (commandSender instanceof Player player) {
                    WrapperHandler.getWPlayer(player).useTrap();
                    //new WorldGuardHook().pasteSchem(player,player.getLocation());
                    //hook.pasteSchem(player,player.getLocation());
                    return true;
                }
            case "give": // /et give mrdarkimc 1 head
                    int amount = 1;
                    if (strings.length > 2) {
                        amount = Integer.parseInt(strings[2]);
                    }
                    Player giveTo = Bukkit.getPlayer(strings[1]);
                    if (giveTo !=null && giveTo.isOnline()) {
                        if (strings.length > 3){
                            giveTo.getInventory().addItem(TrapFactory.getDomainExpansion());
                            commandSender.sendMessage(ChatColor.YELLOW +  "[TRAPS] Трапка выдана игроку: " + giveTo.getName());
                            return true;
                        }
                        ItemStack trap = EnhancedTraps.factory.getTrap(amount);
                        giveTo.getInventory().addItem(trap);
                    }else {
                        commandSender.sendMessage(ChatColor.RED + "[TRAPS] Игрок не найден");
                    }
                    commandSender.sendMessage(ChatColor.YELLOW +  "[TRAPS] Трапка выдана игроку: " + giveTo.getName());
                    return true;
            case "reload": // /et give mrdarkimc 1
                EnhancedTraps.config.reloadConfig();
                Reloadable.reloadAll();
                commandSender.sendMessage(ChatColor.YELLOW + "[TRAPS] Кэш конфига перезагружен");
                return true;
            case "try2":
                new DomainExpansionUsable().spawn((Player) commandSender);
                return true;
            case "update":
                commandSender.sendMessage(ChatColor.YELLOW + "[Traps] Начинаю процесс обновления трапок. Старт через: 2 сек.");
                new BukkitRunnable(){

                    @Override
                    public void run() {
                        Player updateMe = Bukkit.getPlayer(strings[1]);
                        WrapperHandler.getWPlayer(updateMe).updateSkins();
                    }
                }.runTaskLater(EnhancedTraps.getInstance(),40);

                commandSender.sendMessage(ChatColor.YELLOW + "[Traps] Готово! Скины на трапки/партиклы у игрока обновлены согласно его правам.");
                return true;
        }
        return true;
    }
}
