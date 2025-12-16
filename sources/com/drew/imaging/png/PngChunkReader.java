package com.drew.imaging.png;

import com.drew.lang.SequentialReader;
import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/imaging/png/PngChunkReader.class */
public class PngChunkReader {
    private static final byte[] PNG_SIGNATURE_BYTES = {-119, 80, 78, 71, 13, 10, 26, 10};

    public Iterable<PngChunk> extract(@NotNull SequentialReader reader, @Nullable Set<PngChunkType> desiredChunkTypes) throws IOException, PngProcessingException {
        byte[] chunkData;
        reader.setMotorolaByteOrder(true);
        if (!Arrays.equals(PNG_SIGNATURE_BYTES, reader.getBytes(PNG_SIGNATURE_BYTES.length))) {
            throw new PngProcessingException("PNG signature mismatch");
        }
        boolean seenImageHeader = false;
        boolean seenImageTrailer = false;
        List<PngChunk> chunks = new ArrayList<>();
        Set<PngChunkType> seenChunkTypes = new HashSet<>();
        while (!seenImageTrailer) {
            int chunkDataLength = reader.getInt32();
            if (chunkDataLength < 0) {
                throw new PngProcessingException("PNG chunk length exceeds maximum");
            }
            PngChunkType chunkType = new PngChunkType(reader.getBytes(4));
            boolean willStoreChunk = desiredChunkTypes == null || desiredChunkTypes.contains(chunkType);
            if (willStoreChunk) {
                chunkData = reader.getBytes(chunkDataLength);
            } else {
                chunkData = null;
                reader.skip(chunkDataLength);
            }
            reader.skip(4L);
            if (willStoreChunk && seenChunkTypes.contains(chunkType) && !chunkType.areMultipleAllowed()) {
                throw new PngProcessingException(String.format("Observed multiple instances of PNG chunk '%s', for which multiples are not allowed", chunkType));
            }
            if (chunkType.equals(PngChunkType.IHDR)) {
                seenImageHeader = true;
            } else if (!seenImageHeader) {
                throw new PngProcessingException(String.format("First chunk should be '%s', but '%s' was observed", PngChunkType.IHDR, chunkType));
            }
            if (chunkType.equals(PngChunkType.IEND)) {
                seenImageTrailer = true;
            }
            if (willStoreChunk) {
                chunks.add(new PngChunk(chunkType, chunkData));
            }
            seenChunkTypes.add(chunkType);
        }
        return chunks;
    }
}
