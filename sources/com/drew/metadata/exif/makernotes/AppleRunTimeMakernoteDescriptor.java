package com.drew.metadata.exif.makernotes;

import com.drew.lang.annotations.Nullable;
import com.drew.metadata.MetadataException;
import com.drew.metadata.TagDescriptor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/exif/makernotes/AppleRunTimeMakernoteDescriptor.class */
public class AppleRunTimeMakernoteDescriptor extends TagDescriptor<AppleRunTimeMakernoteDirectory> {
    public AppleRunTimeMakernoteDescriptor(AppleRunTimeMakernoteDirectory directory) {
        super(directory);
    }

    @Override // com.drew.metadata.TagDescriptor
    @Nullable
    public String getDescription(int tagType) {
        switch (tagType) {
            case 1:
                return getFlagsDescription();
            case 4:
                return getValueDescription();
            default:
                return super.getDescription(tagType);
        }
    }

    @Nullable
    public String getFlagsDescription() {
        try {
            int value = ((AppleRunTimeMakernoteDirectory) this._directory).getInt(1);
            StringBuilder sb = new StringBuilder();
            if ((value & 1) == 1) {
                sb.append("Valid");
            } else {
                sb.append("Invalid");
            }
            if ((value & 2) != 0) {
                sb.append(", rounded");
            }
            if ((value & 4) != 0) {
                sb.append(", positive infinity");
            }
            if ((value & 8) != 0) {
                sb.append(", negative infinity");
            }
            if ((value & 16) != 0) {
                sb.append(", indefinite");
            }
            return sb.toString();
        } catch (MetadataException e) {
            return null;
        }
    }

    @Nullable
    public String getValueDescription() {
        try {
            long value = ((AppleRunTimeMakernoteDirectory) this._directory).getLong(4);
            long scale = ((AppleRunTimeMakernoteDirectory) this._directory).getLong(3);
            return String.format("%d seconds", Long.valueOf(value / scale));
        } catch (MetadataException e) {
            return null;
        }
    }
}
