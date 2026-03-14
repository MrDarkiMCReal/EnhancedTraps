//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps;

import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.flags.registry.FlagConflictException;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.plugin.java.JavaPlugin;
import org.mrdarkimc.SatanicEnhancements;
import org.mrdarkimc.SatanicLib.SatanicLib;
import org.mrdarkimc.SatanicLib.Utils;
import org.mrdarkimc.SatanicLib.configsetups.Configs;
import org.mrdarkimc.SatanicLib.configsetups.Configs.Defaults;
import org.mrdarkimc.enhancedtraps.Items.ItemsHandler;
import org.mrdarkimc.enhancedtraps.commands.Commands;
import org.mrdarkimc.enhancedtraps.hooks.WGSchemLoader;
import org.mrdarkimc.enhancedtraps.listeners.Listener;
import org.mrdarkimc.enhancedtraps.traps.TrapFactory;
import org.mrdarkimc.modules.BaseModule;
import org.mrdarkimc.modules.CustomItems.ItemsModule;

public final class SatanicTraps extends JavaPlugin {
    private static SatanicTraps instance;
    public static Configs config;
    public static TrapFactory factory;
    public static StateFlag CAN_USE_TRAP;

    public SatanicTraps() {
    }

    public static SatanicTraps getInstance() {
        return instance;
    }

    public void onLoad() {
        FlagRegistry registry = WorldGuard.getInstance().getFlagRegistry();

        try {
            StateFlag flag = new StateFlag("ET-canUseTrap", false);
            registry.register(flag);
            CAN_USE_TRAP = flag;
        } catch (FlagConflictException var3) {
            Bukkit.getLogger().info(String.valueOf(ChatColor.RED) + "[TRAPS] Почему то существует флаг ET-canUseTrap. Это как?");
        }

    }

    public void onEnable() {
        SatanicLib.setupLib(this);
        instance = this;
        config = Defaults.setupConfig();
        Utils.startUp("SatanicTraps Premium");
        new WGSchemLoader();
        (new Deserealizer()).deserealize();
        BaseModule module = SatanicEnhancements.getInstance().getModules().getModule("items");
        ItemsModule itemsModule = (ItemsModule) module;
        factory = new TrapFactory();
        this.getServer().getPluginCommand("et").setExecutor(new Commands());
        this.getServer().getPluginManager().registerEvents(new Listener(), this);
        this.createRecipe();
    }

    void createRecipe() {
        if (this.getServer().getRecipe(ItemsHandler.trap3by3) == null) {
            ShapedRecipe recipe = new ShapedRecipe(ItemsHandler.trap3by3, factory.getTrap(1));
            recipe.shape(new String[]{"AAA", "ABA", "AAA"});
            recipe.setIngredient('A', Material.OBSIDIAN);
            recipe.setIngredient('B', Material.NETHERITE_INGOT);
            this.getServer().addRecipe(recipe);
        }
    }

    public void onDisable() {
        this.getServer().removeRecipe(TrapFactory.isCustomTrap);
    }
}
