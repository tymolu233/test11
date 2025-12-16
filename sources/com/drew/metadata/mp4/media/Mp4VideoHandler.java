package com.drew.metadata.mp4.media;

import com.drew.lang.SequentialReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.Metadata;
import com.drew.metadata.mp4.Mp4Context;
import com.drew.metadata.mp4.Mp4Dictionary;
import com.drew.metadata.mp4.Mp4MediaHandler;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mp4/media/Mp4VideoHandler.class */
public class Mp4VideoHandler extends Mp4MediaHandler<Mp4VideoDirectory> {
    public Mp4VideoHandler(Metadata metadata, Mp4Context context) {
        super(metadata, context);
    }

    @Override // com.drew.metadata.mp4.Mp4MediaHandler
    protected String getMediaInformation() {
        return "vmhd";
    }

    @Override // com.drew.imaging.mp4.Mp4Handler
    @NotNull
    public Mp4VideoDirectory getDirectory() {
        return new Mp4VideoDirectory();
    }

    @Override // com.drew.metadata.mp4.Mp4MediaHandler
    public void processSampleDescription(@NotNull SequentialReader reader) throws IOException {
        reader.skip(4L);
        reader.getUInt32();
        reader.getUInt32();
        String format = reader.getString(4);
        reader.skip(6L);
        reader.getUInt16();
        reader.getInt16();
        reader.getInt16();
        reader.getString(4);
        reader.getInt32();
        reader.getInt32();
        int width = reader.getUInt16();
        int height = reader.getUInt16();
        long horizresolution = reader.getUInt32();
        long vertresolution = reader.getUInt32();
        reader.skip(4L);
        reader.getUInt16();
        String compressorname = reader.getString(32);
        int depth = reader.getUInt16();
        reader.skip(2L);
        Mp4Dictionary.setLookup(Mp4VideoDirectory.TAG_COMPRESSION_TYPE, format, this.directory);
        ((Mp4VideoDirectory) this.directory).setInt(204, width);
        ((Mp4VideoDirectory) this.directory).setInt(205, height);
        String compressorName = compressorname.trim();
        if (!compressorName.isEmpty()) {
            ((Mp4VideoDirectory) this.directory).setString(208, compressorName);
        }
        ((Mp4VideoDirectory) this.directory).setInt(Mp4VideoDirectory.TAG_DEPTH, depth);
        double horizontalInteger = (horizresolution & (-65536)) >> 16;
        double horizontalFraction = (horizresolution & 65535) / Math.pow(2.0d, 4.0d);
        ((Mp4VideoDirectory) this.directory).setDouble(206, horizontalInteger + horizontalFraction);
        double verticalInteger = (vertresolution & (-65536)) >> 16;
        double verticalFraction = (vertresolution & 65535) / Math.pow(2.0d, 4.0d);
        ((Mp4VideoDirectory) this.directory).setDouble(207, verticalInteger + verticalFraction);
    }

    @Override // com.drew.metadata.mp4.Mp4MediaHandler
    public void processMediaInformation(@NotNull SequentialReader reader) throws IOException {
        reader.skip(4L);
        int graphicsMode = reader.getUInt16();
        int[] opcolor = {reader.getUInt16(), reader.getUInt16(), reader.getUInt16()};
        ((Mp4VideoDirectory) this.directory).setIntArray(Mp4VideoDirectory.TAG_OPCOLOR, opcolor);
        ((Mp4VideoDirectory) this.directory).setInt(Mp4VideoDirectory.TAG_GRAPHICS_MODE, graphicsMode);
    }

    @Override // com.drew.metadata.mp4.Mp4MediaHandler
    public void processTimeToSample(@NotNull SequentialReader reader, Mp4Context context) throws IOException {
        reader.skip(4L);
        float sampleCount = 0.0f;
        long entryCount = reader.getUInt32();
        for (int i = 0; i < entryCount; i++) {
            sampleCount += reader.getUInt32();
            reader.skip(4L);
        }
        if (context.timeScale != null && context.duration != null) {
            float frameRate = context.timeScale.longValue() / (context.duration.longValue() / sampleCount);
            ((Mp4VideoDirectory) this.directory).setFloat(Mp4VideoDirectory.TAG_FRAME_RATE, frameRate);
        }
    }
}
