package org.apache.fontbox.ttf;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/fontbox-2.0.30.jar:org/apache/fontbox/ttf/GlyphDescription.class */
public interface GlyphDescription {
    int getEndPtOfContours(int i);

    byte getFlags(int i);

    short getXCoordinate(int i);

    short getYCoordinate(int i);

    boolean isComposite();

    int getPointCount();

    int getContourCount();

    void resolve();
}
