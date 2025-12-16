package com.drew.metadata.mov.atoms;

import com.drew.lang.SequentialReader;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/Atom.class */
public class Atom {
    public long size;
    public String type;

    public Atom(SequentialReader reader) throws IOException {
        this.size = reader.getUInt32();
        if (this.size == 0) {
            this.size = reader.getUInt32();
        }
        this.type = reader.getString(4);
        if (this.size == 1) {
            this.size = reader.getInt64();
        } else if (this.size == 0) {
            this.size = -1L;
        }
    }

    public Atom(Atom atom) {
        this.size = atom.size;
        this.type = atom.type;
    }
}
