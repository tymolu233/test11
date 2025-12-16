package org.apache.fontbox.ttf;

import java.util.List;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/fontbox-2.0.30.jar:org/apache/fontbox/ttf/CmapLookup.class */
public interface CmapLookup {
    int getGlyphId(int i);

    List<Integer> getCharCodes(int i);
}
