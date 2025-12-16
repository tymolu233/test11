package com.drew.metadata.heif;

import com.drew.lang.annotations.Nullable;
import com.drew.metadata.TagDescriptor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/HeifDescriptor.class */
public class HeifDescriptor extends TagDescriptor<HeifDirectory> {
    public HeifDescriptor(HeifDirectory directory) {
        super(directory);
    }

    @Override // com.drew.metadata.TagDescriptor
    public String getDescription(int tagType) {
        switch (tagType) {
            case 4:
            case 5:
                return getPixelDescription(tagType);
            case 6:
                return getRotationDescription();
            default:
                return super.getDescription(tagType);
        }
    }

    public String getPixelDescription(int tagType) {
        return ((HeifDirectory) this._directory).getString(tagType) + " pixels";
    }

    @Nullable
    public String getRotationDescription() {
        Integer value = ((HeifDirectory) this._directory).getInteger(6);
        if (value == null) {
            return null;
        }
        return (value.intValue() * 90) + " degrees";
    }
}
