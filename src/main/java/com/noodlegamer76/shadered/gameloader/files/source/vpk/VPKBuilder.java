package com.noodlegamer76.shadered.gameloader.files.source.vpk;

public class VPKBuilder {
    private int signature;
    private int version;
    private VPKDirectoryTree tree;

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
        return new VPK(signature, version, tree);
    }
}
