//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.pasters.DomainExpansion.utils;

import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.block.BlockTypes;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.mrdarkimc.enhancedtraps.SatanicTraps;

public class HSphere {
    int affected = 0;
    double radiusX = 30.5;
    double radiusY = 30.5;
    double radiusZ = 30.5;
    double invRadiusX;
    double invRadiusY;
    double invRadiusZ;
    int ceilRadiusX;
    int ceilRadiusY;
    int ceilRadiusZ;
    double nextXn;
    boolean filled;
    EditSession session;
    BlockVector3 pos;
    Pattern block;
    Player player;

    public HSphere(EditSession session, BlockVector3 pos, Pattern block, Player player) {
        this.invRadiusX = 1.0 / this.radiusX;
        this.invRadiusY = 1.0 / this.radiusY;
        this.invRadiusZ = 1.0 / this.radiusZ;
        this.ceilRadiusX = (int)Math.ceil(this.radiusX);
        this.ceilRadiusY = (int)Math.ceil(this.radiusY);
        this.ceilRadiusZ = (int)Math.ceil(this.radiusZ);
        this.nextXn = 0.0;
        this.filled = false;
        this.session = session;
        this.pos = pos;
        this.block = block;
        this.player = player;
    }

    public int makeSphere() throws MaxChangedBlocksException {
        (new BukkitRunnable() {
            int x = 0;

            public void run() {
                for(int i = 0; i < 5; ++i) {
                    double xn = HSphere.this.nextXn;
                    HSphere.this.nextXn = (double)(this.x + 1) * HSphere.this.invRadiusX;
                    double nextYn = 0.0;

                    for(int y = 0; y <= HSphere.this.ceilRadiusY; ++y) {
                        double yn = nextYn;
                        nextYn = (double)(y + 1) * HSphere.this.invRadiusY;
                        double nextZn = 0.0;

                        for(int z = 0; z <= HSphere.this.ceilRadiusZ; ++z) {
                            double zn = nextZn;
                            nextZn = (double)(z + 1) * HSphere.this.invRadiusZ;
                            double distanceSq = HSphere.lengthSq(xn, yn, zn);
                            if (distanceSq > 1.0) {
                                if (z != 0) {
                                    break;
                                }

                                if (y == 0) {
                                    return;
                                }
                            } else {
                                try {
                                    if (HSphere.this.filled || !(HSphere.lengthSq(HSphere.this.nextXn, yn, zn) <= 1.0) || !(HSphere.lengthSq(xn, nextYn, zn) <= 1.0) || !(HSphere.lengthSq(xn, yn, nextZn) <= 1.0)) {
                                        if (HSphere.this.session.setBlock(HSphere.this.pos.add(this.x, y, z), HSphere.this.block)) {
                                            ++HSphere.this.affected;
                                        }

                                        if (HSphere.this.session.setBlock(HSphere.this.pos.add(-this.x, y, z), HSphere.this.block)) {
                                            ++HSphere.this.affected;
                                        }

                                        if (HSphere.this.session.setBlock(HSphere.this.pos.add(this.x, -y, z), HSphere.this.block)) {
                                            ++HSphere.this.affected;
                                        }

                                        if (HSphere.this.session.setBlock(HSphere.this.pos.add(this.x, y, -z), HSphere.this.block)) {
                                            ++HSphere.this.affected;
                                        }

                                        if (HSphere.this.session.setBlock(HSphere.this.pos.add(-this.x, -y, z), HSphere.this.block)) {
                                            ++HSphere.this.affected;
                                        }

                                        if (HSphere.this.session.setBlock(HSphere.this.pos.add(this.x, -y, -z), HSphere.this.block)) {
                                            ++HSphere.this.affected;
                                        }

                                        if (HSphere.this.session.setBlock(HSphere.this.pos.add(-this.x, y, -z), HSphere.this.block)) {
                                            ++HSphere.this.affected;
                                        }

                                        if (HSphere.this.session.setBlock(HSphere.this.pos.add(-this.x, -y, -z), HSphere.this.block)) {
                                            ++HSphere.this.affected;
                                        }
                                    }
                                } catch (MaxChangedBlocksException var19) {
                                    var19.printStackTrace();
                                }
                            }
                        }
                    }

                    HSphere.this.playSoundToNearPlayers(HSphere.this.player, Sound.BLOCK_SCULK_SPREAD);
                    Operation v = HSphere.this.session.commit();

                    try {
                        Operations.complete(v);
                    } catch (WorldEditException var18) {
                        throw new RuntimeException(var18);
                    }

                    ++this.x;
                    if (this.x >= HSphere.this.ceilRadiusX - 5) {
                        try {
                            HSphere.this.session.makeSphere(HSphere.this.pos, BlockTypes.OBSIDIAN.getDefaultState(), 31.0, false);
                            HSphere.this.session.makeSphere(HSphere.this.pos, BlockTypes.OBSIDIAN.getDefaultState(), 32.0, false);
                        } catch (MaxChangedBlocksException var17) {
                            var17.printStackTrace();
                        }
                    }

                    if (this.x >= HSphere.this.ceilRadiusX) {
                        this.cancel();
                        HSphere.this.playSoundToNearPlayers(HSphere.this.player, Sound.ENTITY_WITHER_BREAK_BLOCK);
                    }
                }

            }
        }).runTaskTimer(SatanicTraps.getInstance(), 0L, 3L);
        return this.affected;
    }

    private static double lengthSq(double x, double y, double z) {
        return x * x + y * y + z * z;
    }

    void playSoundToNearPlayers(Player player, Sound sound) {
        player.getWorld().getNearbyEntities(player.getLocation(), 45.0, 45.0, 45.0).stream().filter((e) -> {
            return e instanceof Player;
        }).map((e) -> {
            return (Player)e;
        }).forEach((p) -> {
            p.playSound(player.getLocation(), sound, 0.65F, 1.0F);
        });
    }
}
