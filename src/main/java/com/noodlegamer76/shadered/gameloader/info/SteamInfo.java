package com.noodlegamer76.shadered.gameloader.info;

import com.noodlegamer76.shadered.Shadered;
import com.sun.jna.platform.win32.Advapi32Util;
import com.sun.jna.platform.win32.WinReg;

import javax.annotation.Nullable;
import java.nio.file.Path;
import java.rmi.registry.Registry;
import java.util.List;

public class SteamInfo {
    private static Path steamPathCache;

    @Nullable
    public static Path getSteamLocation() {
        if (steamPathCache != null) {
            return steamPathCache;
        }

        Path path = null;
        if (SystemInfo.isWindows()) {
            try {
                String keyPath = SystemInfo.buildWinRegistryPath("Software", "Valve", "Steam");
                String steamPath = Advapi32Util.registryGetStringValue(
                        SystemInfo.HKEY_CURRENT_USER,
                        keyPath,
                        "SteamPath"
                );
                path = Path.of(steamPath);
            }
            catch (Exception e) {
                Shadered.LOGGER.info("Could not find Windows installation of Steam");
            }
        }

        steamPathCache = path;
        return path;
    }

    @Nullable
    public static Path getGamesPath() {
        Path steamPath = getSteamLocation();
        if (steamPath == null) {
            return null;
        }
        return Path.of(steamPath.toString(), "steamapps/common");
    }
}
