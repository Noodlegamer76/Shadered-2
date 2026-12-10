package com.noodlegamer76.shadered.gameloader.info.games;

import com.noodlegamer76.shadered.gameloader.files.source.vpk.VPKLoader;

public class GameInfos {
    public static final GarrysModInfo GARRYS_MOD = new GarrysModInfo();

    public static void main(String[] args) {
        //test method
        VPKLoader.loadFile(GARRYS_MOD.VpkPaths().get(0));
    }
}
