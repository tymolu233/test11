package com.drew.metadata.eps;

import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.TagDescriptor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/eps/EpsDescriptor.class */
public class EpsDescriptor extends TagDescriptor<EpsDirectory> {
    public EpsDescriptor(@NotNull EpsDirectory directory) {
        super(directory);
    }

    @Override // com.drew.metadata.TagDescriptor
    public String getDescription(int tagType) {
        switch (tagType) {
            case 28:
            case 29:
                return getPixelDescription(tagType);
            case 30:
                return getColorTypeDescription();
            case 31:
            default:
                return ((EpsDirectory) this._directory).getString(tagType);
            case 32:
            case 33:
                return getByteSizeDescription(tagType);
        }
    }

    public String getPixelDescription(int tagType) {
        return ((EpsDirectory) this._directory).getString(tagType) + " pixels";
    }

    public String getByteSizeDescription(int tagType) {
        return ((EpsDirectory) this._directory).getString(tagType) + " bytes";
    }

    @Nullable
    public String getColorTypeDescription() {
        return getIndexedDescription(30, 1, "Grayscale", "Lab", "RGB", "CMYK");
    }
}
