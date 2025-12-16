package com.drew.metadata.heif.boxes;

import com.drew.lang.SequentialReader;
import com.drew.metadata.heif.HeifDirectory;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/boxes/ImageRotationBox.class */
public class ImageRotationBox extends Box {
    int angle;

    public ImageRotationBox(SequentialReader reader, Box box) throws IOException {
        super(box);
        this.angle = reader.getUInt8() & 3;
    }

    public void addMetadata(HeifDirectory directory) {
        if (!directory.containsTag(6)) {
            directory.setInt(6, this.angle);
        }
    }
}
