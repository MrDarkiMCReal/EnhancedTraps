//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps;

import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.block.BlockTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.Particle;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.mrdarkimc.SatanicLib.objectManager.interfaces.Reloadable;
import org.mrdarkimc.enhancedtraps.hooks.WGSchemLoader;
import org.mrdarkimc.enhancedtraps.traps.SkinHandler;
import org.mrdarkimc.enhancedtraps.traps.skins.BlockSkinTrap;
import org.mrdarkimc.enhancedtraps.traps.skins.ParticleSkin;

public class Deserealizer implements Reloadable {
    public Deserealizer() {
        Reloadable.register(this);
    }

    public void deserealize() {
        this.deserealizeBlockSkinTraps();
        this.deserealizeParticleSkins();
    }

    private void deserealizeBlockSkinTraps() {
        SkinHandler.trapList.clear();
        Set<String> tags = SatanicTraps.config.get().getConfigurationSection("skins.blockSkins").getKeys(false);
        List<BlockType> strContents = new ArrayList();
        Iterator var3 = WGSchemLoader.clipboardMap.entrySet().iterator();

        while(var3.hasNext()) {
            Map.Entry<String, Clipboard> nameWithExtension = (Map.Entry)var3.next();
            Bukkit.getLogger().info("[TRAPS] Создаю скин: " + (String)nameWithExtension.getKey());
            String name = ((String)nameWithExtension.getKey()).replace(".schematics", "");
            name = name.replace(".schem", "");
            if (tags.contains(name)) {
                Clipboard clipboard = (Clipboard)nameWithExtension.getValue();
                List<BlockType> skinContents = SatanicTraps.config.get().getStringList("skins.blockSkins." + name + ".contents").stream().map(String::toLowerCase).map(BlockTypes::get).toList();
                strContents.addAll(skinContents);
                SkinHandler.add(new BlockSkinTrap(name, clipboard));
                Bukkit.getLogger().info("[TRAPS] Скин создан успешно: " + (String)nameWithExtension.getKey());
            } else {
                Logger var10000 = Bukkit.getLogger();
                String var10001 = String.valueOf(ChatColor.RED);
                var10000.info(var10001 + "[TRAPS] Схема: " + (String)nameWithExtension.getKey());
                Bukkit.getLogger().info(String.valueOf(ChatColor.RED) + "[TRAPS] Не была загружена в кеш. Т.к в конфиге не указан скин с таким названием");
                var10000 = Bukkit.getLogger();
                var10001 = String.valueOf(ChatColor.RED);
                var10000.info(var10001 + "[TRAPS] Название скина в конфиге должно быть: " + name);
            }
        }

        BlockSkinTrap.globalContents = (BlockType[])strContents.toArray((x$0) -> {
            return new BlockType[x$0];
        });
    }

    private void deserealizeParticleSkins() {
        SkinHandler.particleList.clear();
        FileConfiguration config = SatanicTraps.config.get();
        ConfigurationSection section = config.getConfigurationSection("skins.particleSkins");
        Set<String> tags = section.getKeys(false);
        Iterator var4 = tags.iterator();

        Logger var10000;
        String var10001;
        while(var4.hasNext()) {
            String tag = (String)var4.next();
            Particle particle = Particle.valueOf(section.getString(tag + ".particle_type").toUpperCase());
            int amount = section.getInt(tag + ".amount");
            double offsetX = section.getDouble(tag + ".offsetX");
            double offsetY = section.getDouble(tag + ".offsetY");
            double offsetZ = section.getDouble(tag + ".offsetZ");
            double speed = section.getDouble(tag + ".speed");
            SkinHandler.add(new ParticleSkin(tag, particle, amount, offsetX, offsetY, offsetZ, speed));
            var10000 = Bukkit.getLogger();
            var10001 = String.valueOf(ChatColor.YELLOW);
            var10000.info(var10001 + "[TRAPS] Зарегистрирован партикл: " + tag);
        }

        var10000 = Bukkit.getLogger();
        var10001 = String.valueOf(ChatColor.YELLOW);
        var10000.info(var10001 + "[TRAPS] Зарегистрировано " + tags.size() + "  партиклов ");
    }

    public void reload() {
        this.deserealize();
    }
}
