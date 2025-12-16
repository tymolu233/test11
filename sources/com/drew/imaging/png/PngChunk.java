package com.drew.imaging.png;

import com.drew.lang.annotations.NotNull;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/imaging/png/PngChunk.class */
public class PngChunk {

    @NotNull
    private final PngChunkType _chunkType;

    @NotNull
    private final byte[] _bytes;

    public PngChunk(@NotNull PngChunkType chunkType, @NotNull byte[] bytes) {
        this._chunkType = chunkType;
        this._bytes = bytes;
    }

    @NotNull
    public PngChunkType getType() {
        return this._chunkType;
    }

    @NotNull
    public byte[] getBytes() {
        return this._bytes;
    }
}
