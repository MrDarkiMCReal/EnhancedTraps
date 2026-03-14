//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.traps.customEffects;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import org.bukkit.potion.PotionEffectType;
import org.mrdarkimc.enhancedtraps.SatanicTraps;

public class CustomEffectHandler {
    public CustomEffectHandler() {
    }

    public void deserealize(String trapSkiName, IEffect.Target target) {
        List<String> ownerEffects = SatanicTraps.config.get().getStringList("skins.blockSkins." + trapSkiName + ".custom-effects." + target.toString());
        Iterator var4 = ownerEffects.iterator();

        String[] parts;
        PotionEffectType type;
        do {
            if (!var4.hasNext()) {
                return;
            }

            String effect = (String)var4.next();
            if (effect.startsWith("[effectType] ")) {
            }

            parts = effect.split(":");
            type = PotionEffectType.getByName(parts[0]);
            int duration = Integer.parseInt(parts[1]);
            int level = Integer.parseInt(parts[2]);
        } while(type != null);

        throw new NoSuchElementException("[TRAPS] Внимание. Майнкрафт эффект: " + parts[0] + " не существует. (" + trapSkiName + ")");
    }
}
