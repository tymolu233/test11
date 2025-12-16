package com.drew.metadata.heif.boxes;

import com.drew.lang.SequentialReader;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/boxes/AuxiliaryTypeProperty.class */
public class AuxiliaryTypeProperty extends FullBox {
    String auxType;
    int[] auxSubtype;

    public AuxiliaryTypeProperty(SequentialReader reader, Box box) throws IOException {
        super(reader, box);
        this.auxType = getZeroTerminatedString(((int) box.size) - 12, reader);
    }

    private String getZeroTerminatedString(int maxLengthBytes, SequentialReader reader) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < maxLengthBytes; i++) {
            stringBuilder.append((char) reader.getByte());
            if (stringBuilder.charAt(stringBuilder.length() - 1) == 0) {
                break;
            }
        }
        return stringBuilder.toString().trim();
    }
}
