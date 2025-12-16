package com.drew.imaging.png;

import com.drew.imaging.ImageProcessingException;
import com.drew.lang.annotations.Nullable;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/imaging/png/PngProcessingException.class */
public class PngProcessingException extends ImageProcessingException {
    private static final long serialVersionUID = -687991554932005033L;

    public PngProcessingException(@Nullable String message) {
        super(message);
    }

    public PngProcessingException(@Nullable String message, @Nullable Throwable cause) {
        super(message, cause);
    }

    public PngProcessingException(@Nullable Throwable cause) {
        super(cause);
    }
}
