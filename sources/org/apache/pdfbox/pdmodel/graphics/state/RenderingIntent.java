package org.apache.pdfbox.pdmodel.graphics.state;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/graphics/state/RenderingIntent.class */
public enum RenderingIntent {
    ABSOLUTE_COLORIMETRIC("AbsoluteColorimetric"),
    RELATIVE_COLORIMETRIC("RelativeColorimetric"),
    SATURATION("Saturation"),
    PERCEPTUAL("Perceptual");

    private final String value;

    public static RenderingIntent fromString(String value) {
        for (RenderingIntent instance : values()) {
            if (instance.value.equals(value)) {
                return instance;
            }
        }
        return RELATIVE_COLORIMETRIC;
    }

    RenderingIntent(String value) {
        this.value = value;
    }

    public String stringValue() {
        return this.value;
    }
}
