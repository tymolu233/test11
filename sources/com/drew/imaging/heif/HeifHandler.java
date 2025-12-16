package com.drew.imaging.heif;

import com.drew.lang.SequentialReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.Metadata;
import com.drew.metadata.heif.HeifDirectory;
import com.drew.metadata.heif.boxes.Box;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/imaging/heif/HeifHandler.class */
public abstract class HeifHandler<T extends HeifDirectory> {
    protected Metadata metadata;
    protected T directory = (T) getDirectory();

    protected abstract T getDirectory();

    protected abstract boolean shouldAcceptBox(@NotNull Box box);

    protected abstract boolean shouldAcceptContainer(@NotNull Box box);

    protected abstract HeifHandler<?> processBox(@NotNull Box box, @NotNull byte[] bArr) throws IOException;

    protected abstract void processContainer(@NotNull Box box, @NotNull SequentialReader sequentialReader) throws IOException;

    public HeifHandler(Metadata metadata) {
        this.metadata = metadata;
        metadata.addDirectory(this.directory);
    }
}
