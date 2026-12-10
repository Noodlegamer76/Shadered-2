package com.noodlegamer76.shadered.gameloader.info;

import com.sun.jna.platform.win32.WinReg;

import java.util.Arrays;

public class SystemInfo {
    static final WinReg.HKEY HKEY_CURRENT_USER = new WinReg.HKEY(0x80000001);
    static final String WIN_REG_PATH_SEPARATOR = "\\\\";

    public static String getPlatformPath() {
        String os = System.getProperty("os.name").toLowerCase();
        String arch = System.getProperty("os.arch").toLowerCase();

        boolean is64Bit = arch.contains("64") || arch.equals("amd64") || arch.equals("x86_64");

        if (os.contains("win")) {
            return is64Bit ? "windows/x86_64" : "windows/x86";
        } else if (os.contains("mac")) {
            return (arch.contains("aarch64") || arch.contains("arm"))
                    ? "osx/arm64"
                    : "osx/x86_64";
        } else if (os.contains("linux")) {
            if (arch.contains("arm") || arch.contains("aarch64")) {
                return is64Bit ? "linux/arm64" : "linux/arm32";
            }
            return is64Bit ? "linux/x86_64" : "linux/x86";
        }

        return "[OS NOT FOUND]";
    }

    public static boolean isWindows() {
        return getPlatformPath().startsWith("windows");
    }

    public static String buildWinRegistryPath(String... segments) {
        StringBuilder path = new StringBuilder();
        for(int i = 0; i < segments.length; i++) {
            path.append(segments[i]);
            if (i < segments.length - 1) {
                path.append(WIN_REG_PATH_SEPARATOR);
            }
        }

        return path.toString();
    }
}
