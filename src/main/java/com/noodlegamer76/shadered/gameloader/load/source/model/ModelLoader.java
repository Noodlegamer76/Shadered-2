package com.noodlegamer76.shadered.gameloader.load.source.model;

import com.noodlegamer76.shadered.Shadered;
import com.noodlegamer76.shadered.gameloader.files.source.mdl.MDL;
import com.noodlegamer76.shadered.gameloader.files.source.vpk.VPK;
import com.noodlegamer76.shadered.gameloader.files.source.vpk.VPKDirectoryEntry;
import com.noodlegamer76.shadered.gameloader.files.source.vpk.VPKDirectoryTree;
import com.noodlegamer76.shadered.gameloader.files.source.vpk.VPKLoader;
import com.noodlegamer76.shadered.gameloader.files.source.vvd.VVDLoader;
import com.noodlegamer76.shadered.gameloader.info.games.GameInfo;
import com.noodlegamer76.shadered.gameloader.info.games.GameInfos;
import com.noodlegamer76.shadered.gameloader.info.games.SourceGameInfo;
import com.noodlegamer76.shadered.gameloader.minecraft.model.McModel;
import com.noodlegamer76.shadered.gameloader.minecraft.model.McModelBuilder;
import org.lwjgl.BufferUtils;

import javax.annotation.Nullable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class ModelLoader {

    @Nullable
    public static McModel loadModel(VPK vpk, String path, String fileName) {
        VPKDirectoryTree tree = vpk.getDirectoryTree();
        VPKDirectoryEntry mdlEntry = tree.getDirectoryEntry("mdl", path, fileName);
        VPKDirectoryEntry vvdEntry = tree.getDirectoryEntry("vvd", path, fileName);
        VPKDirectoryEntry vtxEntry = tree.getDirectoryEntry("vtx", path, fileName);
        if (vvdEntry == null || mdlEntry == null) {
            Shadered.LOGGER.warn("Failed to load model: {}/{}", path, fileName);
            return null;
        }

        McModelBuilder mcBuilder = new McModelBuilder();

        Path vpkDir = vpk.getPath();
        VPKLoader.loadAsset(mcBuilder, vpkDir, mdlEntry, "mdl");

        ByteBuffer vvdBuf = VPKLoader.loadAssetBuffer(mcBuilder, vpkDir, vvdEntry, "vvd");
        ByteBuffer vtxBuf = VPKLoader.loadAssetBuffer(mcBuilder, vpkDir, vtxEntry, "vtx");

        loadGeometry(vvdBuf, vtxBuf);

        return null;
    }

    private static void loadGeometry(ByteBuffer vvd, ByteBuffer vtx) {
        int maxNumLods = SourceGameInfo.MAX_NUM_LODS;

        //VVD Header
        int	id = vvd.getInt();
        int	vvdVersion = vvd.getInt();
        int	checksum = vvd.getInt();
        int	vvdNumLODs = vvd.getInt();

        int[] numLODVertexes = new int[maxNumLods];

        for (int i = 0; i < maxNumLods; i++) {
            numLODVertexes[i] = vvd.getInt();
        }

        int	numFixups = vvd.getInt();
        int	fixupTableStart = vvd.getInt();
        int	vertexDataStart = vvd.getInt();
        int	tangentDataStart = vvd.getInt();

        //VTX Header
        int version = vtx.getInt();

        int vertCacheSize = vtx.getInt();
        int maxBonesPerStrip = Short.toUnsignedInt(vtx.getShort());
        int maxBonesPerTri = Short.toUnsignedInt(vtx.getShort());
        int maxBonesPerVert = vtx.getInt();

        int checkSum = vtx.getInt();

        int vtxNumLODs = vtx.getInt();

        int materialReplacementListOffset = vtx.getInt();

        int numBodyParts = vtx.getInt();
        int bodyPartOffset = vtx.getInt();

        vtx.position(bodyPartOffset);
        int numModels = vtx.getInt();
        int modelOffset = vtx.getInt();

        while (true) {

        }
    }
}
