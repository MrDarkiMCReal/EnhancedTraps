//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.traps.skins;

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
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.session.ClipboardHolder;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.flags.StateFlag.State;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;

import java.util.*;
import java.util.logging.Logger;
import java.util.stream.Stream;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.mrdarkimc.SatanicLib.messages.KeyedMessage;
import org.mrdarkimc.SatanicLib.worldguard.RegionSupport;
import org.mrdarkimc.enhancedtraps.SatanicTraps;
import org.mrdarkimc.enhancedtraps.traps.customEffects.IEffect;
import org.mrdarkimc.enhancedtraps.traps.customEffects.MinecraftEffect;
import org.mrdarkimc.enhancedtraps.traps.customEffects.IEffect.Target;

public class BlockSkinTrap implements Skinable {
    String name;
    @Deprecated
    int cooldown;
    Sound soundSpawn;
    Sound soundEnd;
    IEffect owner;
    IEffect enemy;
    List<String> actions;
    Clipboard clipboard;
    public static BlockType[] globalContents;
    public int trapActiveTime;

    public BlockSkinTrap(String name, Clipboard clipboard) {
        //todo почему то все то, что тут сделано не юзается. например кд. о это не точно, надо проверить
        this.name = name;
        this.clipboard = clipboard;
        //this.cooldown = SatanicTraps.config.get().getInt("skins.blockSkins." + name + ".cooldown");
        this.soundSpawn = Sound.valueOf(SatanicTraps.config.get().getString("skins.blockSkins." + name + ".sound.spawn").toUpperCase());
        this.soundEnd = Sound.valueOf(SatanicTraps.config.get().getString("skins.blockSkins." + name + ".sound.end").toUpperCase());
        this.trapActiveTime = SatanicTraps.config.get().getInt("skins.blockSkins." + name + ".trapActiveTime");
        adjustTimings();

        this.owner = new MinecraftEffect(name, Target.owner);
        this.enemy = new MinecraftEffect(name, Target.enemy);
    }
    private void adjustTimings(){
        if (this.trapActiveTime >= this.cooldown) {
            Bukkit.getLogger().info(String.valueOf(ChatColor.RED) + "[TRAPS] Время действия должно быть меньше, чем КД");
            Logger var10000 = Bukkit.getLogger();
            String var10001 = String.valueOf(ChatColor.RED);
            var10000.info(var10001 + "[TRAPS] Устанавливаю новые значения на трапку: " + name);
            Bukkit.getLogger().info(String.valueOf(ChatColor.RED) + "[TRAPS] КД:45");
            Bukkit.getLogger().info(String.valueOf(ChatColor.RED) + "[TRAPS] Время действия:15");
            this.trapActiveTime = 15;
            this.cooldown = 45;
        }
    }

   //public int getCooldown() {
   //    return this.cooldown;
   //}

    public String getName() {
        return this.name;
    }

    public Clipboard getSkin() {
        return this.clipboard;
    }

    public void createClaimZone(Location location) {
        World world = BukkitAdapter.adapt(location.getWorld());
        final RegionManager manager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(world);
        Set<String> allowedCommands = new HashSet();

        ProtectedRegion region = RegionSupport.newRegionClaimer()
                .usingWorld(location.getWorld())
                .createAt(location, 4)
                .usingRegionName("SatanicTraps")
                .addFlag(Flags.ALLOWED_CMDS, allowedCommands)
                .addFlag(Flags.BUILD, State.DENY)
                .addFlag(Flags.PVP, State.ALLOW)
                .addFlag(Flags.OTHER_EXPLOSION, State.DENY)
                .withPrioity(10)
                .addFlag(SatanicTraps.CAN_USE_TRAP, State.DENY)
                .buildAndClaim();


        (new BukkitRunnable() {
            public void run() {
                manager.removeRegion(region.getId());
                Bukkit.getLogger().warning("[TRAPS-LOG-DELETE] Трапка удалена успешно: " + region.getId());
            }
        }).runTaskLater(SatanicTraps.getInstance(), (long)this.trapActiveTime * 20L);
    }

    public void spawn(final Player player) {
        if (this.clipboard == null ){
            new KeyedMessage(player,"messages.no-trap-found",null).send();
            return; //делаем так, потому, что если нет клипборда на этом типе трапок то значит не удалось заспавнить трапку, пишем игроку ошибку
        }
        //if (this.clipboard == null && SatanicTraps.config.get().getBoolean("messages.no-trap-found.enable")) {
        //    player.sendMessage(Utils.translateHex(SatanicTraps.config.get().getString("messages.no-trap-found.message")));
        //    player.getInventory().getItemInMainHand().setAmount(player.getInventory().getItemInMainHand().getAmount() + 1);
        //}

        Location loc = player.getLocation();
        double x = loc.getX();
        double y = loc.getY();
        double z = loc.getZ();
        World adapted = BukkitAdapter.adapt(loc.getWorld());

        try {
            final EditSession editSession = WorldEdit.getInstance().newEditSession(adapted);

            try {
                this.playSoundToNearPlayers(player);
                this.applyNegateEffectToEnemies(player);
                this.owner.applyEffectTo(player);
                BlockType[] type = (BlockType[])Stream.concat(Arrays.stream(globalContents), this.getDefaultTrapSkins()).toArray((x$0) -> {
                    return new BlockType[x$0];
                });
                BlockTypeMask mask = new BlockTypeMask(editSession, type);
                Mask reversed = Masks.negate(mask);
                editSession.setMask(reversed);
                Operation operation = (new ClipboardHolder(this.clipboard)).createPaste(editSession).to(BlockVector3.at(x, y, z)).ignoreAirBlocks(false).build();
                Operations.complete(operation);
                editSession.close();
                (new BukkitRunnable() {
                    public void run() {
                        editSession.undo(editSession);
                        player.getWorld().getNearbyEntities(player.getLocation(), 10.0, 10.0, 10.0).stream().filter((e) -> {
                            return e instanceof Player;
                        }).map((e) -> {
                            return (Player)e;
                        }).forEach((p) -> {
                            p.playSound(player.getLocation(), BlockSkinTrap.this.soundEnd, 1.0F, 1.0F);
                        });
                    }
                }).runTaskLater(SatanicTraps.getInstance(), (long)this.trapActiveTime * 20L);
            } catch (Throwable var16) {
                if (editSession != null) {
                    try {
                        editSession.close();
                    } catch (Throwable var15) {
                        var16.addSuppressed(var15);
                    }
                }

                throw var16;
            }

            if (editSession != null) {
                editSession.close();
            }
        } catch (WorldEditException var17) {
            throw new RuntimeException(var17);
        }

        this.createClaimZone(player.getLocation());
    }

    void playSoundToNearPlayers(Player player) {
        player.getWorld().getNearbyEntities(player.getLocation(), 10.0, 10.0, 10.0).stream().filter((e) -> {
            return e instanceof Player;
        }).map((e) -> {
            return (Player)e;
        }).forEach((p) -> {
            p.playSound(player.getLocation(), this.soundSpawn, 1.0F, 1.0F);
        });
    }

    void applyNegateEffectToEnemies(Player player) {
        player.getWorld().getNearbyEntities(player.getLocation(), 1.5, 1.5, 1.5).stream().filter((e) -> {
            return e instanceof Player;
        }).map((e) -> {
            return (Player)e;
        }).forEach((p) -> {
            if (!p.equals(player)) {
                this.enemy.applyEffectTo(p);
            }

        });
    }

    public CuboidRegion getLocalRegion3x3ByLocation(Location loc) {
        double x = loc.getX();
        double y = loc.getY();
        double z = loc.getZ();
        double minX = x - 2.0;
        double minY = y - 1.0;
        double minZ = z - 2.0;
        double maxX = x + 2.0;
        double maxY = y + 3.0;
        double maxZ = z + 2.0;
        World world = BukkitAdapter.adapt(loc.getWorld());
        return new CuboidRegion(world, BlockVector3.at(minX, minY, minZ), BlockVector3.at(maxX, maxY, maxZ));
    }
}
