package com.drew.imaging.mp4;

import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.Metadata;
import com.drew.metadata.mp4.Mp4Context;
import com.drew.metadata.mp4.Mp4Directory;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/imaging/mp4/Mp4Handler.class */
public abstract class Mp4Handler<T extends Mp4Directory> {

    @NotNull
    protected Metadata metadata;

    @NotNull
    protected T directory = (T) getDirectory();

    @NotNull
    protected abstract T getDirectory();

    protected abstract boolean shouldAcceptBox(@NotNull String str);

    protected abstract boolean shouldAcceptContainer(@NotNull String str);

    protected abstract Mp4Handler<?> processBox(@NotNull String str, @Nullable byte[] bArr, long j, Mp4Context mp4Context) throws IOException;

    public Mp4Handler(@NotNull Metadata metadata) {
        this.metadata = metadata;
        metadata.addDirectory(this.directory);
    }

    protected Mp4Handler<?> processContainer(@NotNull String type, long boxSize, @NotNull Mp4Context context) throws IOException {
        return processBox(type, null, boxSize, context);
    }

    public void addError(@NotNull String message) {
        this.directory.addError(message);
    }
}
