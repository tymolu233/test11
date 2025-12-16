package com.drew.metadata.mov.atoms;

import com.drew.lang.SequentialReader;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/FullAtom.class */
public class FullAtom extends Atom {
    int version;
    byte[] flags;

    public FullAtom(SequentialReader reader, Atom atom) throws IOException {
        super(atom);
        this.version = reader.getUInt8();
        this.flags = reader.getBytes(3);
    }
}
