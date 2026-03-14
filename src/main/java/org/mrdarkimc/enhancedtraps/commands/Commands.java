//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.commands;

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
import org.mrdarkimc.enhancedtraps.SatanicTraps;
import org.mrdarkimc.enhancedtraps.pasters.DomainExpansion.DomainExpansionPaster;
import org.mrdarkimc.enhancedtraps.traps.TrapFactory;
import org.mrdarkimc.enhancedtraps.wrappers.WrapperHandler;

public class Commands implements CommandExecutor {
    public Commands() {
    }

    public boolean onCommand(CommandSender commandSender, Command command, String s, final String[] strings) {
        if (!commandSender.hasPermission("enhancedtraps.admin.permission")) {
            return true;
        } else if (strings.length < 1) {
            commandSender.sendMessage(Utils.translateHex("   "));
            commandSender.sendMessage(Utils.translateHex("                   &#D40092MrDarkiMC's SatanicTraps"));
            commandSender.sendMessage(Utils.translateHex("   "));
            commandSender.sendMessage(Utils.translateHex("    &#D40092/" + command.getName() + " try&r&7 - заспавнить трапку"));
            commandSender.sendMessage(Utils.translateHex("    &#D40092/" + command.getName() + " give ник кол-во&r&7 - дать трапку игроку"));
            commandSender.sendMessage(Utils.translateHex("    &#D40092/" + command.getName() + " update&r&7 - обновить скины игроку"));
            commandSender.sendMessage(Utils.translateHex("    &#D40092/" + command.getName() + " reload&r&7 - перезагрузить кэш"));
            commandSender.sendMessage(Utils.translateHex("    &#D40092ET-canUseTrap&7 - флаг для WorldGuard"));
            commandSender.sendMessage(Utils.translateHex("    &7После выдачи игроку прав, нужно вызвать /et update Ник"));
            commandSender.sendMessage(Utils.translateHex("   "));
            return true;
        } else {
            switch (strings[0]) {
                case "try":
                    if (commandSender instanceof Player) {
                        Player player = (Player)commandSender;
                        WrapperHandler.getWPlayer(player).useTrap();
                        return true;
                    }
                case "give":
                    int amount = 1;
                    if (strings.length > 2) {
                        amount = Integer.parseInt(strings[2]);
                    }

                    Player giveTo = Bukkit.getPlayer(strings[1]);
                    String var10001;
                    if (giveTo != null && giveTo.isOnline()) {
                        if (strings.length > 3) {
                            giveTo.getInventory().addItem(new ItemStack[]{TrapFactory.getDomainExpansion()});
                            var10001 = String.valueOf(ChatColor.YELLOW);
                            commandSender.sendMessage(var10001 + "[TRAPS] Трапка выдана игроку: " + giveTo.getName());
                            return true;
                        }

                        ItemStack trap = SatanicTraps.factory.getTrap(amount);
                        giveTo.getInventory().addItem(new ItemStack[]{trap});
                    } else {
                        commandSender.sendMessage(String.valueOf(ChatColor.RED) + "[TRAPS] Игрок не найден");
                    }

                    var10001 = String.valueOf(ChatColor.YELLOW);
                    commandSender.sendMessage(var10001 + "[TRAPS] Трапка выдана игроку: " + giveTo.getName());
                    return true;
                case "reload":
                    SatanicTraps.config.reloadConfig();
                    Reloadable.reloadAll();
                    commandSender.sendMessage(String.valueOf(ChatColor.YELLOW) + "[TRAPS] Кэш конфига перезагружен");
                    return true;
                case "try2":
                    (new DomainExpansionPaster()).spawn((Player)commandSender);
                    return true;
                case "update":
                    commandSender.sendMessage(String.valueOf(ChatColor.YELLOW) + "[Traps] Начинаю процесс обновления трапок. Старт через: 2 сек.");
                    (new BukkitRunnable() {
                        public void run() {
                            Player updateMe = Bukkit.getPlayer(strings[1]);
                            WrapperHandler.getWPlayer(updateMe).updateSkins();
                        }
                    }).runTaskLater(SatanicTraps.getInstance(), 40L);
                    commandSender.sendMessage(String.valueOf(ChatColor.YELLOW) + "[Traps] Готово! Скины на трапки/партиклы у игрока обновлены согласно его правам.");
                    return true;
                default:
                    return true;
            }
        }
    }
}
