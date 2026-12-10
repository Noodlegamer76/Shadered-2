package com.noodlegamer76.shadered.gameloader.files.source.vpk;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents the tree of the <a href="https://developer.valvesoftware.com/wiki/VPK_(file_format)">Valve Pack</a> (.vpk) file format
 */
public class VPKDirectoryTree {
    private final Map<String, Map<String, Map<String, VPKDirectoryEntry>>> tree = new HashMap<>();

    public void putDirectoryEntry(String extension, String path, String fileName, VPKDirectoryEntry entry) {
        if (!tree.containsKey(extension)) {
            tree.put(extension, new HashMap<>());
        }

        var paths = tree.get(extension);
        if (!paths.containsKey(path)) {
            paths.put(path, new HashMap<>());
        }

        var fileNames = paths.get(path);
        if (!fileNames.containsKey(path)) {
            fileNames.put(fileName, entry);
        }
    }

    @Nullable
    public VPKDirectoryEntry getDirectoryEntry(String extension, String path, String fileName) {
        if (tree.containsKey(extension)) {
            var paths = tree.get(extension);
            if (paths.containsKey(path)) {
                var fileNames = paths.get(path);
                return fileNames.get(fileName);
            }
        }
        return null;
    }

    public boolean isEmpty() {
        return tree.isEmpty();
    }
}
