package com.drew.metadata.mov.atoms;

import com.drew.lang.SequentialReader;
import com.drew.metadata.mov.QuickTimeContext;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/MediaHeaderAtom.class */
public class MediaHeaderAtom extends FullAtom {
    public MediaHeaderAtom(SequentialReader reader, Atom atom, QuickTimeContext context) throws IOException {
        super(reader, atom);
        context.creationTime = Long.valueOf(reader.getUInt32());
        context.modificationTime = Long.valueOf(reader.getUInt32());
        context.timeScale = Long.valueOf(reader.getUInt32());
        context.duration = Long.valueOf(reader.getUInt32());
        reader.getUInt16();
        reader.getUInt16();
    }
}
