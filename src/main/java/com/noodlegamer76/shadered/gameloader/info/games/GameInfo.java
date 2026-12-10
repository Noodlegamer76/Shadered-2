package com.noodlegamer76.shadered.gameloader.info.games;

import java.nio.file.Path;

public abstract class GameInfo {
    private Path gamePath;

    protected abstract Path gamePath();

    /**
     * @return Absolute path to the game folder
     */
    public Path getGamePath() {
        if (gamePath == null) {
            gamePath = gamePath();
        }
        return gamePath;
    }
}
