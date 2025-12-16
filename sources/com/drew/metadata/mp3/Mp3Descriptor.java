package com.drew.metadata.mp3;

import com.drew.lang.annotations.Nullable;
import com.drew.metadata.TagDescriptor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mp3/Mp3Descriptor.class */
public class Mp3Descriptor extends TagDescriptor<Mp3Directory> {
    public Mp3Descriptor(Mp3Directory directory) {
        super(directory);
    }

    @Override // com.drew.metadata.TagDescriptor
    @Nullable
    public String getDescription(int tagType) {
        return super.getDescription(tagType);
    }
}
