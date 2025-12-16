package com.drew.imaging.jpeg;

import com.drew.imaging.ImageProcessingException;
import com.drew.lang.annotations.Nullable;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/imaging/jpeg/JpegProcessingException.class */
public class JpegProcessingException extends ImageProcessingException {
    private static final long serialVersionUID = -7870179776125450158L;

    public JpegProcessingException(@Nullable String message) {
        super(message);
    }

    public JpegProcessingException(@Nullable String message, @Nullable Throwable cause) {
        super(message, cause);
    }

    public JpegProcessingException(@Nullable Throwable cause) {
        super(cause);
    }
}
