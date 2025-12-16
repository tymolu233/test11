package com.drew.metadata.mp4;

import com.drew.imaging.mp4.Mp4Handler;
import com.drew.lang.DateUtil;
import com.drew.lang.SequentialByteArrayReader;
import com.drew.lang.SequentialReader;
import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.Metadata;
import com.drew.metadata.mp4.media.Mp4MediaDirectory;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mp4/Mp4MediaHandler.class */
public abstract class Mp4MediaHandler<T extends Mp4MediaDirectory> extends Mp4Handler<T> {
    protected abstract String getMediaInformation();

    protected abstract void processSampleDescription(@NotNull SequentialReader sequentialReader) throws IOException;

    protected abstract void processMediaInformation(@NotNull SequentialReader sequentialReader) throws IOException;

    protected abstract void processTimeToSample(@NotNull SequentialReader sequentialReader, Mp4Context mp4Context) throws IOException;

    public Mp4MediaHandler(Metadata metadata, Mp4Context context) {
        super(metadata);
        if (context.creationTime != null) {
            ((Mp4MediaDirectory) this.directory).setDate(101, DateUtil.get1Jan1904EpochDate(context.creationTime.longValue()));
        }
        if (context.modificationTime != null) {
            ((Mp4MediaDirectory) this.directory).setDate(102, DateUtil.get1Jan1904EpochDate(context.modificationTime.longValue()));
        }
        if (context.language != null) {
            ((Mp4MediaDirectory) this.directory).setString(104, context.language);
        }
    }

    @Override // com.drew.imaging.mp4.Mp4Handler
    public boolean shouldAcceptBox(@NotNull String type) {
        return type.equals(getMediaInformation()) || type.equals("stsd") || type.equals("stts");
    }

    @Override // com.drew.imaging.mp4.Mp4Handler
    public boolean shouldAcceptContainer(@NotNull String type) {
        return type.equals("stbl") || type.equals("minf");
    }

    @Override // com.drew.imaging.mp4.Mp4Handler
    public Mp4Handler<?> processBox(@NotNull String type, @Nullable byte[] payload, long boxSize, Mp4Context context) throws IOException {
        if (payload != null) {
            SequentialReader reader = new SequentialByteArrayReader(payload);
            if (type.equals(getMediaInformation())) {
                processMediaInformation(reader);
            } else if (type.equals("stsd")) {
                processSampleDescription(reader);
            } else if (type.equals("stts")) {
                processTimeToSample(reader, context);
            }
        }
        return this;
    }
}
