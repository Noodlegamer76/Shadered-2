package com.noodlegamer76.shadered.gameloader.files.source.vpk;

import com.noodlegamer76.shadered.Shadered;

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
     * Loads a <a href="https://developer.valvesoftware.com/wiki/VPK_(file_format)">Valve Pack</a> (.vpk) file
     * @param path The path to the .vpk file
     * @return returns the .vpk file
     */
    @Nullable
    public static VPK loadFile(Path path) {
        try (FileChannel ch = FileChannel.open(path, StandardOpenOption.READ)) {
            ByteBuffer header = ByteBuffer.allocate(Integer.BYTES * 6)
                    .order(ByteOrder.LITTLE_ENDIAN);

            readFully(ch, header, 0);

            VPKBuilder builder = new VPKBuilder();
            builder.setSignature(header.getInt());
            int version = header.getInt();
            builder.setVersion(version);
            int treeSize = header.getInt();

            int treeOffset = version == 1 ? Integer.BYTES * 3 : Integer.BYTES * 7;

            ByteBuffer treeBuf = ByteBuffer.allocate(treeSize)
                    .order(ByteOrder.LITTLE_ENDIAN);

            readFully(ch, treeBuf, treeOffset);

            VPKDirectoryTree tree = readTree(treeBuf);
            System.out.println(tree);


        }
        catch (IOException e) {
            Shadered.LOGGER.info("Failed to load vpk file " + path);
        }
        return null;
    }

    private static VPKDirectoryTree readTree(ByteBuffer buf) {
        VPKDirectoryTree tree = new VPKDirectoryTree();

        while (true) {
            String extension = readString(buf);
            if (extension.isEmpty()) {
                break;
            }
            while (true) {
                String path = readString(buf);
                if (path.isEmpty()) {
                    break;
                }
                while (true) {
                    String fileName = readString(buf);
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

    private static String readString(ByteBuffer buf) {
        StringBuilder sb = new StringBuilder();
        while (buf.hasRemaining()) {
            byte b = buf.get();

            if (b == 0) {
                return sb.toString();
            }

            sb.append((char) Byte.toUnsignedInt(b));
        }

        throw new IllegalStateException("Unterminated string in VPK directory");
    }

    static void readFully(FileChannel ch, ByteBuffer buffer, long offset)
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
