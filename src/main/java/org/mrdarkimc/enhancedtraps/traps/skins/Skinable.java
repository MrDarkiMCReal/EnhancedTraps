//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.traps.skins;

import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.block.BlockTypes;
import java.util.Arrays;
import java.util.stream.Stream;
import org.bukkit.entity.Player;

public interface Skinable {
    String getName();

    Object getSkin();

    void spawn(Player var1);

    default Stream<BlockType> getDefaultTrapSkins() {
        return Arrays.stream(new BlockType[]{BlockTypes.CHEST, BlockTypes.SHULKER_BOX, BlockTypes.TRAPPED_CHEST, BlockTypes.BARREL, BlockTypes.ENDER_CHEST, BlockTypes.BEDROCK});
    }
}
