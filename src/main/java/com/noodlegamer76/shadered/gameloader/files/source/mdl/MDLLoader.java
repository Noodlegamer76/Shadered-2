package com.noodlegamer76.shadered.gameloader.files.source.mdl;

import static com.noodlegamer76.shadered.gameloader.files.ReadUtils.*;

import com.noodlegamer76.shadered.gameloader.minecraft.model.McModelBuilder;
import org.joml.Vector3f;

import java.nio.ByteBuffer;

public class MDLLoader {

    /**
     * Loads a <a href="https://developer.valvesoftware.com/wiki/MDL">MDL</a> (.mdl) file
     *
     * @param buf the buffer that contains the data for the file
     */
    public static void fromByteBuffer(McModelBuilder mcBuilder, ByteBuffer buf) {
        //Evil header file, I want to head off a cliff.
        int id = buf.getInt();
        int version = buf.getInt();
        int checksum = buf.getInt();
        String name = readString(buf, 64);

        int dataLength = buf.getInt();

        Vector3f eyePosition = readVector3f(buf);
        Vector3f illumPosition = readVector3f(buf);
        Vector3f hullMin = readVector3f(buf);
        Vector3f hullMax = readVector3f(buf);
        Vector3f viewBbMin = readVector3f(buf);
        Vector3f viewBbMax = readVector3f(buf);

        int flags = buf.getInt();

        int boneCount = buf.getInt();
        int boneOffset = buf.getInt();

        int boneControllerCount = buf.getInt();
        int boneControllerOffset = buf.getInt();

        int hitboxCount = buf.getInt();
        int hitboxOffset = buf.getInt();

        int localAnimCount = buf.getInt();
        int localAnimOffset = buf.getInt();

        int localSeqCount = buf.getInt();
        int localSeqOffset = buf.getInt();

        int activityListVersion = buf.getInt();
        int eventsIndexed = buf.getInt();

        int textureCount = buf.getInt();
        int textureOffset = buf.getInt();

        int textureDirCount = buf.getInt();
        int textureDirOffset = buf.getInt();

        int skinReferenceCount = buf.getInt();
        int skinrFamilyCount = buf.getInt();
        int skinReferenceIndex = buf.getInt();

        int bodypartCount = buf.getInt();
        int bodypartOount = buf.getInt();

        int attachmentCount = buf.getInt();
        int attachmentOffset = buf.getInt();

        int localNodeCount = buf.getInt();
        int localNodeIndex = buf.getInt();
        int localNodeNameIndex = buf.getInt();

        int flexDescCount = buf.getInt();
        int flexDescIndex = buf.getInt();

        int flexControllerCount = buf.getInt();
        int flexControllerIndex = buf.getInt();

        int flexRulesCount = buf.getInt();
        int flexRulesIndex = buf.getInt();

        int ikChainCount = buf.getInt();
        int ikChainIndex = buf.getInt();

        int mouthsCount = buf.getInt();
        int mouthsIndex = buf.getInt();

        int localPoseParamCount = buf.getInt();
        int localPoseParamIndex = buf.getInt();

        int surfacePropIndex = buf.getInt();

        int keyValueIndex = buf.getInt();
        int keyValueCount = buf.getInt();

        int ikLockCount = buf.getInt();
        int ikLockIndex = buf.getInt();

        float mass = buf.getFloat();

        int contents = buf.getInt();

        int includeModelCount = buf.getInt();
        int includeModelIndex = buf.getInt();

        int virtualModel = buf.getInt();

        int animBlocksNameIndex = buf.getInt();
        int animBlocksCount = buf.getInt();
        int animBlocksIndex = buf.getInt();

        int animBlockModel = buf.getInt();

        int boneTableNameIndex = buf.getInt();

        int vertexBase = buf.getInt();
        int vertexOffset = buf.getInt();

        byte directionalDotProduct = buf.get();

        byte rootLod = buf.get();

        byte numAllowedRootLods = buf.get();

        byte unused0 = buf.get();
        int unused1 = buf.getInt();

        int flexControllerUiCount = buf.getInt();
        int flexControllerUiIndex = buf.getInt();

        float vertAnimFixedPointScale = buf.getFloat();

        int unused2 = buf.getInt();

        int studioHdr2Index = buf.getInt();

        int unused3 = buf.getInt();

        MDL mdl = new MDL(
                name,
                numAllowedRootLods
        );

        mcBuilder.setMdl(mdl);
    }
}
