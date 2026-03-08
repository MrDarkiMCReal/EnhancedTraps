package org.mrdarkimc.enhancedtraps.plugin.traps.skins;

import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.function.mask.BlockTypeMask;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.function.mask.Masks;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.session.ClipboardHolder;
import com.sk89q.worldedit.world.block.BlockType;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.mrdarkimc.enhancedtraps.API.effects.IEffect;
import org.mrdarkimc.enhancedtraps.EnhancedTraps;
import org.mrdarkimc.enhancedtraps.plugin.placeable.BoxTrap.BoxTrap;
import org.mrdarkimc.enhancedtraps.plugin.regions.Regions;

import java.util.*;
import java.util.stream.Stream;

public class BoxTrapSkin extends BoxTrap implements Skinable {
    private static final List<EditSession> sessions = new ArrayList<>();

    public static void undoAll() {
        sessions.forEach(s -> s.undo(s));
    }

    List<IEffect> onUseEffects;
    List<IEffect> onEndEffects;

    Clipboard clipboard;
    public static BlockType[] globalContents; // поле инициализируется в классе Deserealizer
    public int trapActiveTime; //todo deserealize

    public BoxTrapSkin(List<IEffect> onUse,List<IEffect> onEnd, Clipboard clipboard, int activeTime, int cooldown) {
        super(cooldown);
        this.onUseEffects =  onUse;
        this.onEndEffects = onEnd;
        this.clipboard = clipboard;
        this.trapActiveTime = activeTime;
    }


    @Override
    public void spawn(Player player) {

        Location loc = player.getLocation();
        double x = loc.getX();
        double y = loc.getY();
        double z = loc.getZ();

        com.sk89q.worldedit.world.World adapted = BukkitAdapter.adapt(loc.getWorld());
        try (EditSession editSession = WorldEdit.getInstance().newEditSession(adapted)) {
            onUseEffects.forEach(e -> e.execute(player));

            BlockType[] type = Stream.concat(Arrays.stream(globalContents), this.getDefaultTrapSkins()).toArray(BlockType[]::new);
            BlockTypeMask mask = new BlockTypeMask(editSession, type);
            Mask reversed = Masks.negate(mask);

            editSession.setMask(reversed);
            Operation operation = new ClipboardHolder(clipboard)
                    .createPaste(editSession)
                    .to(BlockVector3.at(x, y, z))
                    .ignoreAirBlocks(false)
                    .build();
            Operations.complete(operation);
            editSession.close();
            sessions.add(editSession);

            new BukkitRunnable() {
                @Override
                public void run() {
                    editSession.undo(editSession);
                    sessions.remove(editSession);
                    onEndEffects.forEach(e -> e.execute(player));
                }
            }.runTaskLater(EnhancedTraps.getInstance(), trapActiveTime * 20L);
        } catch (WorldEditException e) {
            Bukkit.getLogger().warning("WE exeption: location: " + loc + " Player: " + player.getName());
            throw new RuntimeException(e);
        }
        Regions.createTimedProtectedRegion(player.getLocation(), trapActiveTime, 6);
    }

}
