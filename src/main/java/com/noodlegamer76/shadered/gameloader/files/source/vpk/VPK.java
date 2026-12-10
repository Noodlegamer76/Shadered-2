package com.noodlegamer76.shadered.gameloader.files.source.vpk;

import java.util.HashMap;
import java.util.Map;

public class VPK {
    private final int signature;
    private final int version;
    private final VPKDirectoryTree directoryTree;

    public VPK(int signature, int version, VPKDirectoryTree directoryTree) {
        this.signature = signature;
        this.version = version;
        this.directoryTree = directoryTree;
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
}
