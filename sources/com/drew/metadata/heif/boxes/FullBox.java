package com.drew.metadata.heif.boxes;

import com.drew.lang.SequentialReader;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/boxes/FullBox.class */
public class FullBox extends Box {
    byte[] flags;
    int version;

    public FullBox(SequentialReader reader, Box box) throws IOException {
        super(box);
        this.version = reader.getUInt8();
        this.flags = reader.getBytes(3);
    }

    public FullBox(FullBox box) {
        super(box);
        this.version = box.version;
        this.flags = box.flags;
    }
}
