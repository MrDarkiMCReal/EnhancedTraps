package org.mrdarkimc.enhancedtraps.plugin.effects.effects.particles;

import net.md_5.bungee.api.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.Particle;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.mrdarkimc.enhancedtraps.API.effects.Skinable;
import org.mrdarkimc.enhancedtraps.EnhancedTraps;
import org.mrdarkimc.enhancedtraps.plugin.traps.SkinHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class ParticleSpawner {
    public static final String particle_permission = "enhancedtraps.particle.";

    static {
        deserealizeParticleSkins();
    }

    private static List<Skinable> registeredSkins = new ArrayList<>();

    public static void spawn(Player player) {
        Skinable skin = defineSkin(player);
        skin.spawn(player);
    }

    public static Skinable defineSkin(Player player) {
        for (Skinable skin : registeredSkins) {
            if (player.hasPermission(particle_permission + skin.getName()))
                return skin;
        }
        return new Skinable() {

            @Override
            public String getName() {
                return "default";
            }

            @Override
            public void spawn(Player player) {
            }
        };
    }

    private static void deserealizeParticleSkins() {
        SkinHandler.particleList.clear();
        FileConfiguration config = EnhancedTraps.config.get();
        ConfigurationSection section = config.getConfigurationSection("skins.particleSkins");
        Set<String> tags = section.getKeys(false);
        for (String tag : tags) {

            Particle particle = Particle.valueOf(section.getString(tag + ".particle_type").toUpperCase());
            int amount = section.getInt(tag + ".amount");
            double offsetX = section.getDouble(tag + ".offsetX");
            double offsetY = section.getDouble(tag + ".offsetY");
            double offsetZ = section.getDouble(tag + ".offsetZ");
            double speed = section.getDouble(tag + ".speed");

            Skinable particleSkin = new ParticleSkin(tag, particle, amount, offsetX, offsetY, offsetZ, speed);
            registeredSkins.add(particleSkin);

            Bukkit.getLogger().info(ChatColor.YELLOW + "[TRAPS] Зарегистрирован партикл: " + tag);
        }
        Bukkit.getLogger().info(ChatColor.YELLOW + "[TRAPS] Зарегистрировано " + tags.size() + "  партиклов ");
    }
}
