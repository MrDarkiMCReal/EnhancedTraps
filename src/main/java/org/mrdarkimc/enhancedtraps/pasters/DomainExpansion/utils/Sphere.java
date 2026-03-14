//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.pasters.DomainExpansion.utils;

import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.function.mask.BlockTypeMask;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.function.mask.Masks;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.regions.factory.SphereRegionFactory;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.block.BlockTypes;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.mrdarkimc.enhancedtraps.SatanicTraps;

public class Sphere {
    public Sphere() {
    }

    public void spawn(final Player player, Location loc) {
        final double x = loc.getX();
        final double y = loc.getY();
        final double z = loc.getZ();
        World adapted = BukkitAdapter.adapt(loc.getWorld());
        final EditSession editSession = WorldEdit.getInstance().newEditSession(adapted);

        try {
            BlockType[] type = new BlockType[]{BlockTypes.get("air")};
            BlockTypeMask mask = new BlockTypeMask(editSession, type);
            final Mask reversed = Masks.negate(mask);
            editSession.setMask(reversed);
            BlockType[] removal = new BlockType[]{BlockTypes.get("tall_grass"), BlockTypes.get("short_grass"), BlockTypes.get("grass"), BlockTypes.get("dandelion"), BlockTypes.get("azure_bluet"), BlockTypes.get("corn_flower"), BlockTypes.get("poppy"), BlockTypes.get("oxeye_daisy"), BlockTypes.get("rose_bush"), BlockTypes.get("oak_log"), BlockTypes.get("birch_log"), BlockTypes.get("stripped_jungle_log"), BlockTypes.get("acacia_log"), BlockTypes.get("stripped_birch_log"), BlockTypes.get("stripped_cherry_log"), BlockTypes.get("cherry_log"), BlockTypes.get("stripped_oak_log"), BlockTypes.get("spruce_log"), BlockTypes.get("stripped_spruce_log"), BlockTypes.get("jungle_log"), BlockTypes.get("stripped_acacia_log"), BlockTypes.get("dark_oak_log"), BlockTypes.get("stripped_dark_oak_log"), BlockTypes.get("mangrove_log"), BlockTypes.get("stripped_mangrove_log"), BlockTypes.get("oak_leaves"), BlockTypes.get("acacia_leaves"), BlockTypes.get("dark_oak_leaves"), BlockTypes.get("cherry_leaves"), BlockTypes.get("flowering_azalea_leaves"), BlockTypes.get("azalea_leaves"), BlockTypes.get("mangrove_leaves"), BlockTypes.get("jungle_leaves"), BlockTypes.get("birch_leaves")};
            final BlockTypeMask removalMask = new BlockTypeMask(editSession, removal);
            (new BukkitRunnable() {
                int i = 5;

                public void run() {
                    Region region = (new SphereRegionFactory()).createCenteredAt(new BlockVector3((int)x, (int)y, (int)z), (double)this.i);

                    try {
                        editSession.replaceBlocks(region, removalMask, BlockTypes.AIR.getDefaultState());
                        editSession.replaceBlocks(region, reversed, BlockTypes.SCULK.getDefaultState());
                    } catch (MaxChangedBlocksException var5) {
                        throw new RuntimeException(var5);
                    }

                    Operation op = editSession.commit();

                    try {
                        Operations.complete(op);
                    } catch (WorldEditException var4) {
                        throw new RuntimeException(var4);
                    }

                    Sphere.this.playSoundToNearPlayers(player);
                    this.i += 5;
                    if (this.i > 30) {
                        this.cancel();
                    }

                }
            }).runTaskTimer(SatanicTraps.getInstance(), 0L, 3L);
            editSession.close();
            (new BukkitRunnable() {
                public void run() {
                    editSession.undo(editSession);
                    player.getWorld().getNearbyEntities(player.getLocation(), 40.0, 40.0, 40.0).stream().filter((e) -> {
                        return e instanceof Player;
                    }).map((e) -> {
                        return (Player)e;
                    }).forEach((p) -> {
                        p.playSound(player.getLocation(), Sound.BLOCK_AMETHYST_BLOCK_BREAK, 1.0F, 1.0F);
                    });
                }
            }).runTaskLater(SatanicTraps.getInstance(), 700L);
        } catch (Throwable var17) {
            if (editSession != null) {
                try {
                    editSession.close();
                } catch (Throwable var16) {
                    var17.addSuppressed(var16);
                }
            }

            throw var17;
        }

        if (editSession != null) {
            editSession.close();
        }

    }

    void playSoundToNearPlayers(Player player) {
        player.getWorld().getNearbyEntities(player.getLocation(), 45.0, 45.0, 45.0).stream().filter((e) -> {
            return e instanceof Player;
        }).map((e) -> {
            return (Player)e;
        }).forEach((p) -> {
            p.playSound(player.getLocation(), Sound.BLOCK_SCULK_SPREAD, 1.0F, 1.0F);
        });
    }
}
