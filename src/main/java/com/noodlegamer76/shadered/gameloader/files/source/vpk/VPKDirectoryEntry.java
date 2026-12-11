package com.noodlegamer76.shadered.gameloader.files.source.vpk;

/**
 * Represents the VPKDirectoryEntry of the <a href="https://developer.valvesoftware.com/wiki/VPK_(file_format)">Valve Pack</a> (.vpk) file format
 * @param crc A 32bit CRC of the file's data.
 * @param preloadBytes The number of bytes contained in the index file.
 * @param archiveIndex A zero based index of the archive this file's data is contained in. If 0x7fff, the data follows the directory.
 * @param entryOffset If ArchiveIndex is 0x7fff, the offset of the file data relative to the end of the directory (see the header for more details). Otherwise, the offset of the data from the start of the specified archive.
 * @param entryLength If zero, the entire file is stored in the preload data. Otherwise, the number of bytes stored starting at EntryOffset.
 */
public record VPKDirectoryEntry(int crc, short preloadBytes, int archiveIndex, int entryOffset, int entryLength) {
    public static final short TERMINATOR = (short) 0xffff;
    public static final short DIR = 0x7FFF;
}
