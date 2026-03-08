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
import org.mrdarkimc.SatanicLib.SatanicLib;
import org.mrdarkimc.SatanicLib.Utils;
import org.mrdarkimc.SatanicLib.configsetups.Configs;
import org.mrdarkimc.enhancedtraps.plugin.commands.Commands;
import org.mrdarkimc.enhancedtraps.plugin.hooks.WGSchemLoader;
import org.mrdarkimc.enhancedtraps.plugin.listeners.Listener;
import org.mrdarkimc.enhancedtraps.plugin.UsableItems.items.UsableItemHandler;
import org.mrdarkimc.enhancedtraps.plugin.traps.TrapFactory;
import org.mrdarkimc.enhancedtraps.plugin.traps.skins.BoxTrapSkin;

public final class EnhancedTraps extends JavaPlugin {
    private static EnhancedTraps instance;

    public static EnhancedTraps getInstance() {
        return instance;
    }

    public static Configs config;
    public static TrapFactory factory;

    public static StateFlag CAN_USE_TRAP;

    @Override
    public void onLoad() {

        FlagRegistry registry = WorldGuard.getInstance().getFlagRegistry();
        try {
            StateFlag flag = new StateFlag("ET-canUseTrap", false);
            registry.register(flag);
            CAN_USE_TRAP = flag; // only set our field if there was no error
        } catch (FlagConflictException e) {
            Bukkit.getLogger().info(ChatColor.RED + "[TRAPS] Почему то существует флаг ET-canUseTrap. Это как?");
        }
    }


    @Override
    public void onEnable() {
        SatanicLib.setupLib(this);
        instance = this;
        config = Configs.Defaults.setupConfig();
        Utils.startUp("EnhancedTraps Premium");
        //hook = new WorldGuardHook(); //for removal
        //hook.loadSchematicsToCache();
        new WGSchemLoader();
        new Deserealizer().deserealize();
        factory = new TrapFactory();
        getServer().getPluginCommand("et").setExecutor(new Commands());
        getServer().getPluginManager().registerEvents(new Listener(), this);
        createRecipe();
    }

    void createRecipe() {
        getServer().removeRecipe(TrapFactory.isCustomTrap);
        if (getServer().getRecipe(UsableItemHandler.boxTrap) != null)
            return;
        ShapedRecipe recipe = new ShapedRecipe(UsableItemHandler.boxTrap, EnhancedTraps.factory.getTrap(1));
        recipe.shape("AAA", "ABA", "AAA");
        recipe.setIngredient('A', Material.OBSIDIAN);
        recipe.setIngredient('B', Material.NETHERITE_INGOT);
        getServer().addRecipe(recipe);

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        getServer().removeRecipe(TrapFactory.isCustomTrap);
        BoxTrapSkin.undoAll();
    }
}
