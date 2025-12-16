package com.drew.metadata.mp4.media;

import com.drew.lang.SequentialReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.Metadata;
import com.drew.metadata.mp4.Mp4BoxTypes;
import com.drew.metadata.mp4.Mp4Context;
import com.drew.metadata.mp4.Mp4MediaHandler;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mp4/media/Mp4HintHandler.class */
public class Mp4HintHandler extends Mp4MediaHandler<Mp4HintDirectory> {
    public Mp4HintHandler(Metadata metadata, Mp4Context context) {
        super(metadata, context);
    }

    @Override // com.drew.imaging.mp4.Mp4Handler
    @NotNull
    public Mp4HintDirectory getDirectory() {
        return new Mp4HintDirectory();
    }

    @Override // com.drew.metadata.mp4.Mp4MediaHandler
    protected String getMediaInformation() {
        return Mp4BoxTypes.BOX_HINT_MEDIA_INFO;
    }

    @Override // com.drew.metadata.mp4.Mp4MediaHandler
    protected void processSampleDescription(@NotNull SequentialReader reader) {
    }

    @Override // com.drew.metadata.mp4.Mp4MediaHandler
    protected void processMediaInformation(@NotNull SequentialReader reader) throws IOException {
        reader.skip(4L);
        int maxPduSize = reader.getUInt16();
        int avgPduSize = reader.getUInt16();
        long maxBitrate = reader.getUInt32();
        long avgBitrate = reader.getUInt32();
        ((Mp4HintDirectory) this.directory).setInt(101, maxPduSize);
        ((Mp4HintDirectory) this.directory).setInt(102, avgPduSize);
        ((Mp4HintDirectory) this.directory).setLong(103, maxBitrate);
        ((Mp4HintDirectory) this.directory).setLong(104, avgBitrate);
    }

    @Override // com.drew.metadata.mp4.Mp4MediaHandler
    protected void processTimeToSample(@NotNull SequentialReader reader, Mp4Context context) throws IOException {
    }
}
