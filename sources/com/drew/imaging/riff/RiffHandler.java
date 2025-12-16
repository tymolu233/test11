package com.drew.imaging.riff;

import com.drew.lang.annotations.NotNull;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/imaging/riff/RiffHandler.class */
public interface RiffHandler {
    boolean shouldAcceptRiffIdentifier(@NotNull String str);

    boolean shouldAcceptChunk(@NotNull String str);

    boolean shouldAcceptList(@NotNull String str);

    void processChunk(@NotNull String str, @NotNull byte[] bArr);

    void addError(@NotNull String str);
}
