package com.noodlegamer76.shadered.gameloader.files;

import org.joml.Vector3f;

import java.nio.ByteBuffer;

public class ReadUtils {

    /**
     * Reads a string made of 1 byte chars
     * @param buf Buffer to read from
     * @return the String in the buffer
     */
    public static String readString(ByteBuffer buf) {
        StringBuilder sb = new StringBuilder();
        while (buf.hasRemaining()) {
            byte b = buf.get();

            if (b == 0) {
                return sb.toString();
            }

            sb.append((char) Byte.toUnsignedInt(b));
        }

        throw new IllegalStateException("Unterminated string in buffer");
    }

    /**
     * Reads a string made of 1 byte chars with padding
     * @param buf Buffer to read from
     * @return the String in the buffer
     */
    public static String readString(ByteBuffer buf, int maxSize) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < maxSize; i++) {
            if (!buf.hasRemaining()) {
                throw new IllegalStateException("Unterminated string in buffer");
            }
            byte b = buf.get();

            if (b == 0) {
                buf.position(buf.position() + maxSize - i - 1);
                break;
            }

            sb.append((char) Byte.toUnsignedInt(b));
        }
        return sb.toString();
    }

    public static Vector3f readVector3f(ByteBuffer buf) {
        float x = buf.getFloat();
        float y = buf.getFloat();
        float z = buf.getFloat();
        return new Vector3f(x, y, z);
    }
}
