//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.traps.customEffects;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.mrdarkimc.enhancedtraps.SatanicTraps;

public class MinecraftEffect implements IEffect {
    List<PotionEffect> potionEffects = new ArrayList();

    public MinecraftEffect(String trapSkiName, IEffect.Target target) {
        this.deserialize(trapSkiName, target);
    }

    public void deserialize(String trapSkinName, IEffect.Target target) {
        this.potionEffects.clear();
        String path = "skins.blockSkins." + trapSkinName + ".custom-effects." + target.toString();
        List<String> ownerEffects = SatanicTraps.config.get().getStringList(path);
        if (ownerEffects != null && !ownerEffects.isEmpty()) {
            Iterator var5 = ownerEffects.iterator();

            while(true) {
                while(var5.hasNext()) {
                    String ownerEffect = (String)var5.next();
                    String[] parts = ownerEffect.split(":");
                    if (parts.length == 3) {
                        PotionEffectType type = PotionEffectType.getByKey(NamespacedKey.fromString(parts[0].toLowerCase()));
                        if (type == null) {
                            throw new NoSuchElementException("[TRAPS] Внимание. Майнкрафт эффект: " + parts[0] + " не существует. (" + trapSkinName + ")");
                        }

                        int duration;
                        int level;
                        try {
                            duration = Integer.parseInt(parts[1]) * 20;
                            level = Integer.parseInt(parts[2]);
                        } catch (NumberFormatException var12) {
                            SatanicTraps.getInstance().getLogger().warning("[TRAPS] Ошибка парсинга чисел для эффекта: " + ownerEffect);
                            continue;
                        }

                        this.potionEffects.add(new PotionEffect(type, duration, level));
                    } else {
                        SatanicTraps.getInstance().getLogger().warning("[TRAPS] Неверный формат эффекта в конфиге: " + ownerEffect);
                    }
                }

                return;
            }
        }
    }

    public void applyEffectTo(Player player) {
        List<PotionEffect> effects = this.potionEffects;
        Objects.requireNonNull(player);
        effects.forEach(player::addPotionEffect);
    }
}
