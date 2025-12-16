package com.drew.metadata.heif.boxes;

import com.drew.lang.SequentialReader;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/boxes/PrimaryItemBox.class */
public class PrimaryItemBox extends FullBox {
    long itemID;

    public PrimaryItemBox(SequentialReader reader, Box box) throws IOException {
        super(reader, box);
        if (this.version == 0) {
            this.itemID = reader.getUInt16();
        } else {
            this.itemID = reader.getUInt32();
        }
    }
}
