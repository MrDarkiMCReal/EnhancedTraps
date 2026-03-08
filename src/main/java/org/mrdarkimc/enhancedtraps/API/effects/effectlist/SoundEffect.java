package org.mrdarkimc.enhancedtraps.API.effects.effectlist;

import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.mrdarkimc.enhancedtraps.API.effects.IEffect;

public abstract class SoundEffect implements IEffect {
    public final Sound sound;
    public float volume;
    public final float pitch;

    public SoundEffect(Sound sound, float volume, float pitch) {
        this.sound = sound;
        this.volume = volume;
        this.pitch = pitch;
    }

    public SoundEffect(Sound sound) {
        this.sound = sound;
        this.volume = 1;
        this.pitch = 1;
    }

    @Override
    public void execute(Player player) {
        player.playSound(player.getLocation(), sound, volume, pitch);
    }
}
