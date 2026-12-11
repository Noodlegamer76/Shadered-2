package com.noodlegamer76.shadered.gameloader.files.source.vpk;

import com.noodlegamer76.shadered.Shadered;
import com.noodlegamer76.shadered.gameloader.files.ReadUtils;
import com.noodlegamer76.shadered.gameloader.files.source.mdl.MDLLoader;
import com.noodlegamer76.shadered.gameloader.files.source.vvd.VVDLoader;
import com.noodlegamer76.shadered.gameloader.minecraft.model.McModelBuilder;

import javax.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class VPKLoader {

    /**
     * Loads a <a href="https://developer.valvesoftware.com/wiki/VPK_(file_format)">Valve Pack</a> (.vpk) file.
     * @param path The path to the .vpk file.
     * @return returns the {@link VPK} for this file.
     */
    @Nullable
    public static VPK loadFile(Path path) {
        try (FileChannel ch = FileChannel.open(path, StandardOpenOption.READ)) {
            ByteBuffer header = ByteBuffer.allocate(Integer.BYTES * 7)
                    .order(ByteOrder.LITTLE_ENDIAN);

            readFully(ch, header, 0);

            VPKBuilder builder = new VPKBuilder();
            builder.setPath(path);
            builder.setSignature(header.getInt());
            int version = header.getInt();
            builder.setVersion(version);
            int treeSize = header.getInt();

            int treeOffset = version == 1 ? Integer.BYTES * 3 : Integer.BYTES * 7;

            ByteBuffer treeBuf = ByteBuffer.allocate(treeSize)
                    .order(ByteOrder.LITTLE_ENDIAN);

            readFully(ch, treeBuf, treeOffset);

            VPKDirectoryTree tree = readTree(treeBuf);

            builder.setTree(tree);

            return builder.build();
        }
        catch (IOException e) {
            Shadered.LOGGER.info("Failed to load vpk file " + path);
        }
        return null;
    }

    public static void loadAsset(McModelBuilder mcBuilder, Path vpkDir, VPKDirectoryEntry entry, String extension) {
        Path filePath = getAssetFilePath(vpkDir, entry);
        if (filePath == null) {
            Shadered.LOGGER.warn("Cannot find vpk asset file: " + filePath);
        }
        try (FileChannel ch = FileChannel.open(filePath, StandardOpenOption.READ)) {
            ByteBuffer buf = ByteBuffer.allocate(entry.entryLength())
                    .order(ByteOrder.LITTLE_ENDIAN);

            readFully(ch, buf, entry.entryOffset());

            if (extension.equals("mdl")) {
                MDLLoader.fromByteBuffer(mcBuilder, buf);
            }
            if (extension.equals("vvd")) {
                VVDLoader.fromByteBuffer(mcBuilder, buf);
            }
        }
        catch (IOException e) {
            Shadered.LOGGER.warn("Cannot open file: " + filePath);
            e.printStackTrace();
        }
    }

    public static ByteBuffer loadAssetBuffer(McModelBuilder mcBuilder, Path vpkDir, VPKDirectoryEntry entry, String extension) {
        Path filePath = getAssetFilePath(vpkDir, entry);
        if (filePath == null) {
            Shadered.LOGGER.warn("Cannot find vpk asset file: " + filePath);
        }
        try (FileChannel ch = FileChannel.open(filePath, StandardOpenOption.READ)) {
            ByteBuffer buf = ByteBuffer.allocate(entry.entryLength())
                    .order(ByteOrder.LITTLE_ENDIAN);

            readFully(ch, buf, entry.entryOffset());

            return buf;
        }
        catch (IOException e) {
            Shadered.LOGGER.warn("Cannot open file: " + filePath);
            e.printStackTrace();
        }

        return null;
    }

    @Nullable
    public static Path getAssetFilePath(Path vpkDir, VPKDirectoryEntry entry) {
        String fileName = vpkDir.getFileName().toString();
        if (fileName.endsWith("_dir.vpk") && entry.archiveIndex() != VPKDirectoryEntry.DIR) {
            String vpkIndex = getVpkIndex(entry.archiveIndex());
            fileName = vpkDir.getFileName().toString().replace("dir", vpkIndex);
        }
        else if (entry.archiveIndex() != VPKDirectoryEntry.DIR) {
            Shadered.LOGGER.warn("Could not find Valve Pack (.vpk) archive");
            return null;
        }
        else {
            fileName = vpkDir.toString();
        }
        String fullPath = vpkDir.toString().replace(vpkDir.getFileName().toString(), fileName);
        return Path.of(fullPath);
    }

    private static String getVpkIndex(int archiveIndex) {
        StringBuilder sb = new StringBuilder();
        int numLength = String.valueOf(archiveIndex).length();
        for (int i = numLength; i < 3; i++) {
            sb.append(0);
        }
        sb.append(archiveIndex);
        return sb.toString();
    }

    private static VPKDirectoryTree readTree(ByteBuffer buf) {
        VPKDirectoryTree tree = new VPKDirectoryTree();

        while (true) {
            String extension = ReadUtils.readString(buf);
            if (extension.isEmpty()) {
                break;
            }
            while (true) {
                String path = ReadUtils.readString(buf);
                if (path.isEmpty()) {
                    break;
                }
                while (true) {
                    String fileName = ReadUtils.readString(buf);
                    if (fileName.isEmpty()) {
                        break;
                    }
                    readFile(buf, tree, extension, path, fileName);
                }
            }
        }

        return tree;
    }

    private static void readFile(ByteBuffer buf, VPKDirectoryTree tree, String extension, String path, String fileName) {
        int crc = buf.getInt();
        short preloadBytes = buf.getShort();
        short archiveIndex = buf.getShort();
        int entryOffset = buf.getInt();
        int entryLength = buf.getInt();

        short terminator = buf.getShort();

        VPKDirectoryEntry entry = new VPKDirectoryEntry(crc, preloadBytes, archiveIndex, entryOffset, entryLength);
        tree.putDirectoryEntry(extension, path, fileName, entry);
    }

    public static void readFully(FileChannel ch, ByteBuffer buffer, long offset)
            throws IOException {
        while (buffer.hasRemaining()) {
            int n = ch.read(buffer, offset + buffer.position());
            if (n < 0) {
                throw new EOFException("Unexpected end of file");
            }
            if (n == 0) {
                Thread.yield();
            }
        }

        buffer.flip();
    }
}
