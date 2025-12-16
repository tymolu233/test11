package com.drew.metadata.heif.boxes;

import com.drew.lang.ByteArrayReader;
import com.drew.lang.SequentialReader;
import com.drew.metadata.Metadata;
import com.drew.metadata.heif.HeifDirectory;
import com.drew.metadata.icc.IccReader;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/boxes/ColourInformationBox.class */
public class ColourInformationBox extends Box {
    String colourType;
    int colourPrimaries;
    int transferCharacteristics;
    int matrixCoefficients;
    int fullRangeFlag;

    public ColourInformationBox(SequentialReader reader, Box box, Metadata metadata) throws IOException {
        super(box);
        this.colourType = reader.getString(4);
        if (this.colourType.equals("nclx")) {
            this.colourPrimaries = reader.getUInt16();
            this.transferCharacteristics = reader.getUInt16();
            this.matrixCoefficients = reader.getUInt16();
            this.fullRangeFlag = (reader.getUInt8() & 128) >> 7;
            return;
        }
        if (this.colourType.equals("rICC")) {
            byte[] buffer = reader.getBytes((int) (this.size - 12));
            new IccReader().extract(new ByteArrayReader(buffer), metadata);
        } else if (this.colourType.equals("prof")) {
            byte[] buffer2 = reader.getBytes((int) (this.size - 12));
            new IccReader().extract(new ByteArrayReader(buffer2), metadata);
        }
    }

    public void addMetadata(HeifDirectory directory) {
    }
}
