package com.drew.metadata.exif;

import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/exif/ExifThumbnailDescriptor.class */
public class ExifThumbnailDescriptor extends ExifDescriptorBase<ExifThumbnailDirectory> {
    public ExifThumbnailDescriptor(@NotNull ExifThumbnailDirectory directory) {
        super(directory);
    }

    @Override // com.drew.metadata.exif.ExifDescriptorBase, com.drew.metadata.TagDescriptor
    @Nullable
    public String getDescription(int tagType) {
        switch (tagType) {
            case 513:
                return getThumbnailOffsetDescription();
            case 514:
                return getThumbnailLengthDescription();
            default:
                return super.getDescription(tagType);
        }
    }

    @Nullable
    public String getThumbnailLengthDescription() {
        String value = ((ExifThumbnailDirectory) this._directory).getString(514);
        if (value == null) {
            return null;
        }
        return value + " bytes";
    }

    @Nullable
    public String getThumbnailOffsetDescription() {
        Integer offset = ((ExifThumbnailDirectory) this._directory).getAdjustedThumbnailOffset();
        if (offset == null) {
            return null;
        }
        return offset.intValue() + " bytes";
    }
}
