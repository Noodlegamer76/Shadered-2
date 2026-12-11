package com.noodlegamer76.shadered.gameloader.files.source.vpk;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents a <a href="https://developer.valvesoftware.com/wiki/VPK_(file_format)">Valve Pack</a> (.vpk) file
 */
public class VPK {
    private final int signature;
    private final int version;
    private final VPKDirectoryTree directoryTree;
    private final Path path;

    public VPK(int signature, int version, VPKDirectoryTree directoryTree, Path path) {
        this.signature = signature;
        this.version = version;
        this.directoryTree = directoryTree;
        this.path = path;
    }

    public int getSignature() {
        return signature;
    }

    public int getVersion() {
        return version;
    }

    public VPKDirectoryTree getDirectoryTree() {
        return directoryTree;
    }

    public Path getPath() {
        return path;
    }
}
