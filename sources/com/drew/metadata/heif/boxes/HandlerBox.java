package com.drew.metadata.heif.boxes;

import com.drew.lang.Charsets;
import com.drew.lang.SequentialReader;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/boxes/HandlerBox.class */
public class HandlerBox extends FullBox {
    String handlerType;
    String name;

    public HandlerBox(SequentialReader reader, Box box) throws IOException {
        super(reader, box);
        reader.skip(4L);
        this.handlerType = reader.getString(4);
        reader.skip(12L);
        this.name = reader.getNullTerminatedString(((int) box.size) - 32, Charsets.UTF_8);
    }

    public String getHandlerType() {
        return this.handlerType;
    }
}
