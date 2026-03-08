package org.mrdarkimc.enhancedtraps;

import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.block.BlockTypes;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.mrdarkimc.SatanicLib.objectManager.interfaces.Reloadable;
import org.mrdarkimc.enhancedtraps.API.effects.IEffect;
import org.mrdarkimc.enhancedtraps.API.effects.effectlist.MinecraftEffect;
import org.mrdarkimc.enhancedtraps.plugin.effects.effects.RadiusSFX;
import org.mrdarkimc.enhancedtraps.plugin.hooks.WGSchemLoader;
import org.mrdarkimc.enhancedtraps.plugin.traps.skins.BoxTrapSkin;
import org.mrdarkimc.enhancedtraps.plugin.traps.SkinHandler;
import org.mrdarkimc.enhancedtraps.plugin.traps.skins.ParticleSkin;

import java.util.*;

public class Deserealizer implements Reloadable {
    public Deserealizer() {
        Reloadable.register(this);
    }

    public void deserealize() {
        //deserealizeBlockSkinTraps();
        //deserealizeParticleSkins();
        loadTraps();
    }

    private void deserealizeBlockSkinTraps() {
        SkinHandler.boxTrapList.clear();


        Set<String> tags = EnhancedTraps.config.get().getConfigurationSection("skins.blockSkins").getKeys(false);


        List<BlockType> strContents = new ArrayList<>();
        for (Map.Entry<String, Clipboard> nameWithExtension : WGSchemLoader.clipboardMap.entrySet()) {
            Bukkit.getLogger().info("[TRAPS] Создаю скин: " + nameWithExtension.getKey());
            String name = nameWithExtension.getKey().replace(".schematics", "");
            name = name.replace(".schem", "");
            if (tags.contains(name)) {
                Clipboard clipboard = nameWithExtension.getValue();

                List<BlockType> skinContents = EnhancedTraps.config.get()
                        .getStringList("skins.blockSkins." + name + ".contents")
                        .stream()
                        .map(String::toLowerCase)
                        .map(BlockTypes::get)
                        .toList();
                strContents.addAll(skinContents);

                //SkinHandler.add(name,new BoxTrapSkin(name, clipboard));
                Bukkit.getLogger().info("[TRAPS] Скин создан успешно: " + nameWithExtension.getKey());
            } else {
                Bukkit.getLogger().info(ChatColor.RED + "[TRAPS] Схема: " + nameWithExtension.getKey());
                Bukkit.getLogger().info(ChatColor.RED + "[TRAPS] Не была загружена в кеш. Т.к в конфиге не указан скин с таким названием");
                Bukkit.getLogger().info(ChatColor.RED + "[TRAPS] Название скина в конфиге должно быть: " + name);

            }


        }
        BoxTrapSkin.globalContents = strContents.toArray(BlockType[]::new);
    }

    public void loadTraps() {
        ConfigurationSection section = EnhancedTraps.config.get().getConfigurationSection("skins.blockSkins");
        Set<String> traps = section.getKeys(false);
        for (String trap : traps) {
            Clipboard clipboard = WGSchemLoader.clipboardMap.get(trap + ".schem");
            int trapActiveTime = section.getInt("trapActiveTime");
            int cooldown = section.getInt("cooldown");
            int soundRadius = section.getInt("sound.radius");
            RadiusSFX startSound = getSound(section.getString("sound.start"), soundRadius);
            RadiusSFX endSound = getSound(section.getString("sound.end"), soundRadius);
            ParticleSkin particleStart = getParticle(section.getString("particle.start"));
            //ParticleSkin particleEnd = getParticle(section.getString("particle.end"));
            int radius = section.getInt("custom-effects.radius");
            List<PotionEffect> owner = getEffectList(trap, "owner");
            List<PotionEffect> enemy = getEffectList(trap, "enemy");
            MinecraftEffect minecraftEffect = new MinecraftEffect(owner, enemy, radius);
            List<IEffect> onUse = List.of(startSound,particleStart,minecraftEffect);
            List<IEffect> onEnd = List.of(endSound);
            //new BoxTrapSkin(onUse,onEnd,clipboard,trapActiveTime);


            SkinHandler.add(trap,new BoxTrapSkin(onUse,onEnd,clipboard,trapActiveTime, cooldown));
        }

    }


    public List<PotionEffect> getEffectList(String trapSkinName, String target) {
        String path = "skins.blockSkins." + trapSkinName + ".custom-effects." + target;
        List<String> ownerEffects = EnhancedTraps.config.get().getStringList(path);
        List<PotionEffect> effects = new ArrayList<>();
        if (ownerEffects == null || ownerEffects.isEmpty()) {
            return Collections.emptyList();
        }

        for (String ownerEffect : ownerEffects) {
            String[] parts = ownerEffect.split(":");
            if (parts.length != 3) {
                EnhancedTraps.getInstance().getLogger().warning("[TRAPS] Неверный формат эффекта в конфиге: " + ownerEffect);
                continue;
            }

            PotionEffectType type = PotionEffectType.getByKey(NamespacedKey.fromString(parts[0].toLowerCase()));

            if (type == null) {
                throw new NoSuchElementException("[TRAPS] Внимание. Майнкрафт эффект: " + parts[0] + " не существует. (" + trapSkinName + ")");
            }

            int duration;
            int level;
            try {
                duration = Integer.parseInt(parts[1]) * 20;
                level = Integer.parseInt(parts[2]);
            } catch (NumberFormatException e) {
                EnhancedTraps.getInstance().getLogger().warning("[TRAPS] Ошибка парсинга чисел для эффекта: " + ownerEffect);
                continue;
            }

            effects.add(new PotionEffect(type, duration, level));
        }
        return effects;
    }

    public ParticleSkin getParticle(String key) {
        FileConfiguration config = EnhancedTraps.config.get();
        ConfigurationSection section = config.getConfigurationSection("skins.particleSkins");
        Particle particle = Particle.valueOf(section.getString(key + ".particle_type").toUpperCase());

        int amount = section.getInt(key + ".amount");
        double offsetX = section.getDouble(key + ".offsetX");
        double offsetY = section.getDouble(key + ".offsetY");
        double offsetZ = section.getDouble(key + ".offsetZ");
        double speed = section.getDouble(key + ".speed");
        return new ParticleSkin(key, particle, amount, offsetX, offsetY, offsetZ, speed);
    }

    public RadiusSFX getSound(String sound, int radius) {
        String[] split = sound.split(":");
        Sound sound1 = Sound.valueOf(split[0]);
        float volume = 1;
        float pitch = 1;
        volume = Float.parseFloat(split[1]);
        pitch = Float.parseFloat(split[2]);
        return new RadiusSFX(sound1, volume, pitch, radius);
    }

    private void deserealizeParticleSkins() {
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
            SkinHandler.add(tag,new ParticleSkin(tag, particle, amount, offsetX, offsetY, offsetZ, speed));
            Bukkit.getLogger().info(ChatColor.YELLOW + "[TRAPS] Зарегистрирован партикл: " + tag);
        }
        Bukkit.getLogger().info(ChatColor.YELLOW + "[TRAPS] Зарегистрировано " + tags.size() + "  партиклов ");
    }

    @Override
    public void reload() {
        deserealize();
    }
}
