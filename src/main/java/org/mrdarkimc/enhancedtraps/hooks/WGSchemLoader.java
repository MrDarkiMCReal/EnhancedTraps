//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.mrdarkimc.enhancedtraps.hooks;

import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormat;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormats;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.Bukkit;
import org.mrdarkimc.SatanicLib.objectManager.interfaces.Reloadable;
import org.mrdarkimc.enhancedtraps.SatanicTraps;

public class WGSchemLoader implements Reloadable {
    public static File schemFolder = new File(String.valueOf(SatanicTraps.getInstance().getDataFolder()) + "/schems/");
    public static Map<String, Clipboard> clipboardMap = new HashMap();

    public WGSchemLoader() {
        this.loadSchematicsToCache();
        Reloadable.register(this);
    }

    public void loadSchematicsToCache() {
        clipboardMap.clear();
        if (!schemFolder.exists()) {
            Bukkit.getLogger().warning(" ");
            Bukkit.getLogger().warning("[TRAPS] Папки со схемой не обнаружено!");
            Bukkit.getLogger().warning("[TRAPS] Создаю папку!");

            try {
                schemFolder.createNewFile();
            } catch (IOException var11) {
                throw new RuntimeException(var11);
            }

            Bukkit.getLogger().warning("[TRAPS] Успешно");
            Bukkit.getLogger().warning("[TRAPS] Положите схемы в папку и /et reload");
            Bukkit.getLogger().warning(" ");
        } else if (!schemFolder.isDirectory()) {
            Bukkit.getLogger().warning("[TRAPS] Путь должен быть /plugins/SatanicTraps/schems/trap.schem");
        } else {
            File[] schemlist = schemFolder.listFiles();
            if (schemlist != null && schemlist.length != 0) {
                File[] var2 = schemlist;
                int var3 = schemlist.length;

                for(int var4 = 0; var4 < var3; ++var4) {
                    File schem = var2[var4];
                    Bukkit.getLogger().info("[TRAPS] Загружаю в кэш схему: " + schem.getName());
                    ClipboardFormat format = ClipboardFormats.findByFile(schem);

                    try {
                        ClipboardReader reader = format.getReader(new FileInputStream(schem));

                        try {
                            clipboardMap.put(schem.getName(), reader.read());
                            Bukkit.getLogger().info("[TRAPS] " + schem.getName() + " загружена в кэш.");
                        } catch (Throwable var12) {
                            if (reader != null) {
                                try {
                                    reader.close();
                                } catch (Throwable var10) {
                                    var12.addSuppressed(var10);
                                }
                            }

                            throw var12;
                        }

                        if (reader != null) {
                            reader.close();
                        }
                    } catch (IOException var13) {
                        throw new RuntimeException(var13);
                    }
                }

            } else {
                Bukkit.getLogger().warning("[TRAPS] Папка со схемами пуста. Ничего не было загружено в кэш");
            }
        }
    }

    public void reload() {
        this.loadSchematicsToCache();
    }
}
