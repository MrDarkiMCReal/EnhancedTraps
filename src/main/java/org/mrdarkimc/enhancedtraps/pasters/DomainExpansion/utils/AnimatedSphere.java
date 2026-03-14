//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.pasters.DomainExpansion.utils;

import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.world.block.BlockTypes;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.mrdarkimc.enhancedtraps.SatanicTraps;

public class AnimatedSphere {
    Clipboard clipboard;

    public AnimatedSphere(Clipboard clipboard) {
        this.clipboard = clipboard;
    }

    public void spawn(Player player, Location loc) {
        //if (this.clipboard == null) {
        //    //new KeyedMessage(player,"messages.no-trap-found",null).send();
        //    //player.getInventory().getItemInMainHand().setAmount(player.getInventory().getItemInMainHand().getAmount() + 1);
        //}

        World adapted = BukkitAdapter.adapt(loc.getWorld());

        try {
            final EditSession editSession = WorldEdit.getInstance().newEditSession(adapted);

            try {
                BlockVector3 playerLocation = new BlockVector3((int)loc.getX(), (int)loc.getY(), (int)loc.getZ());
                (new HSphere(editSession, playerLocation, BlockTypes.SCULK.getDefaultState(), player)).makeSphere();
                Operation op = editSession.commit();
                Operations.complete(op);
                editSession.close();
                (new BukkitRunnable() {
                    public void run() {
                        editSession.undo(editSession);
                    }
                }).runTaskLater(SatanicTraps.getInstance(), 680L);
            } catch (Throwable var8) {
                if (editSession != null) {
                    try {
                        editSession.close();
                    } catch (Throwable var7) {
                        var8.addSuppressed(var7);
                    }
                }

                throw var8;
            }

            if (editSession != null) {
                editSession.close();
            }

        } catch (WorldEditException var9) {
            throw new RuntimeException(var9);
        }
    }
}
