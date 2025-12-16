package com.drew.metadata.avi;

import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.TagDescriptor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/avi/AviDescriptor.class */
public class AviDescriptor extends TagDescriptor<AviDirectory> {
    public AviDescriptor(@NotNull AviDirectory directory) {
        super(directory);
    }

    @Override // com.drew.metadata.TagDescriptor
    @Nullable
    public String getDescription(int tagType) {
        switch (tagType) {
            case 6:
            case 7:
                return getSizeDescription(tagType);
            default:
                return super.getDescription(tagType);
        }
    }

    public String getSizeDescription(int tagType) {
        return ((AviDirectory) this._directory).getString(tagType) + " pixels";
    }
}
