package com.drew.metadata.heif.boxes;

import com.drew.lang.SequentialReader;
import com.drew.metadata.heif.HeifDirectory;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/boxes/ImageSpatialExtentsProperty.class */
public class ImageSpatialExtentsProperty extends FullBox {
    long width;
    long height;

    public ImageSpatialExtentsProperty(SequentialReader reader, Box box) throws IOException {
        super(reader, box);
        this.width = reader.getUInt32();
        this.height = reader.getUInt32();
    }

    public void addMetadata(HeifDirectory directory) {
        if (!directory.containsTag(4) && !directory.containsTag(5)) {
            directory.setLong(4, this.width);
            directory.setLong(5, this.height);
        }
    }
}
