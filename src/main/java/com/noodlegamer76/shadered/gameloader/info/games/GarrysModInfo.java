package com.noodlegamer76.shadered.gameloader.info.games;

import com.noodlegamer76.shadered.gameloader.files.source.vpk.VPKBuilder;
import com.noodlegamer76.shadered.gameloader.files.source.vpk.VPKLoader;
import com.noodlegamer76.shadered.gameloader.info.SteamInfo;

import java.nio.file.Path;
import java.util.List;

public class GarrysModInfo extends SourceGameInfo {
    @Override
    protected Path gamePath() {
        return Path.of(SteamInfo.getGamesPath().toString(), "GarrysMod");
    }

    GarrysModInfo() {

    }

    @Override
    public List<Path> VpkPaths() {
        return List.of(
                Path.of(getGamePath() + "/garrysmod/garrysmod_dir.vpk"),
                Path.of(getGamePath() + "/garrysmod/garrysmod_000.vpk"),
                Path.of(getGamePath() + "/garrysmod/garrysmod_001.vpk"),
                Path.of(getGamePath() + "/garrysmod/garrysmod_002.vpk"),
                Path.of(getGamePath() + "/garrysmod/fallbacks_dir.vpk"),
                Path.of(getGamePath() + "/garrysmod/fallbacks_000.vpk")
        );
    }
}
