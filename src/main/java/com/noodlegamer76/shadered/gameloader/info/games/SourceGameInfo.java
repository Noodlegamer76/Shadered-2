package com.noodlegamer76.shadered.gameloader.info.games;

import java.nio.file.Path;
import java.util.List;

public abstract class SourceGameInfo extends GameInfo {
    public static final int MAX_NUM_LODS = 8;

    /**
     * Gets <a href="https://developer.valvesoftware.com/wiki/VPK_(file_format)">Valve Pack</a> (.vpk) files from the Source game
     * @return Returns a list of vpk file locations for this game
     */
    public abstract List<Path> vpkPaths();
}
