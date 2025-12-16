package com.drew.metadata.mov.atoms;

import com.drew.lang.SequentialReader;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/SampleDescription.class */
public class SampleDescription {
    long sampleDescriptionSize;
    String dataFormat;
    int dataReferenceIndex;

    public SampleDescription(SequentialReader reader) throws IOException {
        this.sampleDescriptionSize = reader.getUInt32();
        this.dataFormat = reader.getString(4);
        reader.skip(6L);
        this.dataReferenceIndex = reader.getUInt16();
    }
}
