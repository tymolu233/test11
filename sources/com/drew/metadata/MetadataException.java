package com.drew.metadata;

import com.drew.lang.CompoundException;
import com.drew.lang.annotations.Nullable;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/MetadataException.class */
public class MetadataException extends CompoundException {
    private static final long serialVersionUID = 8612756143363919682L;

    public MetadataException(@Nullable String msg) {
        super(msg);
    }

    public MetadataException(@Nullable Throwable exception) {
        super(exception);
    }

    public MetadataException(@Nullable String msg, @Nullable Throwable innerException) {
        super(msg, innerException);
    }
}
