package com.drew.metadata.heif.boxes;

import com.drew.lang.SequentialReader;
import com.drew.metadata.mp4.Mp4BoxTypes;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/boxes/Box.class */
public class Box {
    public long size;
    public String type;
    String usertype;

    public Box(SequentialReader reader) throws IOException {
        this.size = reader.getUInt32();
        this.type = reader.getString(4);
        if (this.size == 1) {
            this.size = reader.getInt64();
        } else if (this.size == 0) {
            this.size = -1L;
        }
        if (this.type.equals(Mp4BoxTypes.BOX_USER_DEFINED)) {
            this.usertype = reader.getString(16);
        }
    }

    public Box(Box box) {
        this.size = box.size;
        this.type = box.type;
        this.usertype = box.usertype;
    }
}
