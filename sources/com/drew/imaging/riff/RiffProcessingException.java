package com.drew.imaging.riff;

import com.drew.imaging.ImageProcessingException;
import com.drew.lang.annotations.Nullable;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/imaging/riff/RiffProcessingException.class */
public class RiffProcessingException extends ImageProcessingException {
    private static final long serialVersionUID = -1658134596321487960L;

    public RiffProcessingException(@Nullable String message) {
        super(message);
    }

    public RiffProcessingException(@Nullable String message, @Nullable Throwable cause) {
        super(message, cause);
    }

    public RiffProcessingException(@Nullable Throwable cause) {
        super(cause);
    }
}
