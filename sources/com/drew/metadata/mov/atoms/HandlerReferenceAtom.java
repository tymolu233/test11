package com.drew.metadata.mov.atoms;

import com.drew.lang.SequentialReader;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/HandlerReferenceAtom.class */
public class HandlerReferenceAtom extends FullAtom {
    String componentType;
    String componentSubtype;
    String componentName;

    public String getComponentType() {
        return this.componentSubtype;
    }

    public HandlerReferenceAtom(SequentialReader reader, Atom atom) throws IOException {
        super(reader, atom);
        this.componentType = reader.getString(4);
        this.componentSubtype = reader.getString(4);
        reader.skip(4L);
        reader.skip(4L);
        reader.skip(4L);
        this.componentName = reader.getString(reader.getUInt8());
    }
}
