package com.noodlegamer76.shadered.gameloader.files.source.vpk;

import java.nio.file.Path;

public class VPKBuilder {
    private int signature;
    private int version;
    private VPKDirectoryTree tree;
    private Path path;

    public void setPath(Path path) {
        this.path = path;
    }

    public VPKBuilder setSignature(int signature) {
        this.signature = signature;
        return this;
    }

    public VPKBuilder setVersion(int version) {
        this.version = version;
        return this;
    }

    public void setTree(VPKDirectoryTree tree) {
        this.tree = tree;
    }

    public VPK build() {
        if (tree.isEmpty()) {
            tree = new VPKDirectoryTree();
        }
        return new VPK(signature, version, tree, path);
    }
}
