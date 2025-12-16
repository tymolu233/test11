package com.drew.metadata.mp4.media;

import com.drew.lang.SequentialReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.Metadata;
import com.drew.metadata.mp4.Mp4Context;
import com.drew.metadata.mp4.Mp4Dictionary;
import com.drew.metadata.mp4.Mp4MediaHandler;
import java.io.IOException;
import org.springframework.asm.Opcodes;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mp4/media/Mp4SoundHandler.class */
public class Mp4SoundHandler extends Mp4MediaHandler<Mp4SoundDirectory> {
    public Mp4SoundHandler(Metadata metadata, Mp4Context context) {
        super(metadata, context);
    }

    @Override // com.drew.imaging.mp4.Mp4Handler
    @NotNull
    public Mp4SoundDirectory getDirectory() {
        return new Mp4SoundDirectory();
    }

    @Override // com.drew.metadata.mp4.Mp4MediaHandler
    protected String getMediaInformation() {
        return "smhd";
    }

    @Override // com.drew.metadata.mp4.Mp4MediaHandler
    public void processSampleDescription(@NotNull SequentialReader reader) throws IOException {
        reader.skip(4L);
        reader.getUInt32();
        reader.getUInt32();
        String format = reader.getString(4);
        reader.skip(6L);
        reader.getUInt16();
        reader.skip(8L);
        int channelCount = reader.getUInt16();
        int sampleSize = reader.getInt16();
        reader.skip(2L);
        reader.skip(2L);
        reader.getUInt32();
        Mp4Dictionary.setLookup(301, format, this.directory);
        ((Mp4SoundDirectory) this.directory).setInt(302, channelCount);
        ((Mp4SoundDirectory) this.directory).setInt(303, sampleSize);
    }

    @Override // com.drew.metadata.mp4.Mp4MediaHandler
    public void processMediaInformation(@NotNull SequentialReader reader) throws IOException {
        reader.skip(4L);
        int balance = reader.getInt16();
        reader.skip(2L);
        double integer = balance & Opcodes.V_PREVIEW;
        double fraction = (balance & 65535) / Math.pow(2.0d, 4.0d);
        ((Mp4SoundDirectory) this.directory).setDouble(305, integer + fraction);
    }

    @Override // com.drew.metadata.mp4.Mp4MediaHandler
    protected void processTimeToSample(@NotNull SequentialReader reader, Mp4Context context) throws IOException {
        reader.skip(4L);
        long entryCount = reader.getUInt32();
        reader.skip(entryCount * 8);
        if (context.timeScale != null) {
            ((Mp4SoundDirectory) this.directory).setDouble(304, context.timeScale.longValue());
        }
    }
}
