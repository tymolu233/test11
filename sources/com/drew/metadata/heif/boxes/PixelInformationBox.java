package com.drew.metadata.heif.boxes;

import com.drew.lang.SequentialReader;
import com.drew.metadata.heif.HeifDirectory;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/boxes/PixelInformationBox.class */
public class PixelInformationBox extends FullBox {
    int numChannels;
    int[] channels;

    public PixelInformationBox(SequentialReader reader, Box box) throws IOException {
        super(reader, box);
        this.numChannels = reader.getUInt8();
        this.channels = new int[this.numChannels];
        for (int i = 0; i < this.channels.length; i++) {
            this.channels[i] = reader.getUInt8();
        }
    }

    public void addMetadata(HeifDirectory directory) {
        if (!directory.containsTag(7)) {
            directory.setIntArray(7, this.channels);
        }
    }
}
