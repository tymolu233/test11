package com.drew.metadata.exif.makernotes;

import com.drew.metadata.TagDescriptor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/exif/makernotes/NikonPictureControl2Descriptor.class */
public final class NikonPictureControl2Descriptor extends TagDescriptor<NikonPictureControl2Directory> {
    public NikonPictureControl2Descriptor(NikonPictureControl2Directory directory) {
        super(directory);
    }

    @Override // com.drew.metadata.TagDescriptor
    public String getDescription(int tagType) {
        switch (tagType) {
            case 48:
                return getPictureControlAdjustDescription();
            case 63:
                return getFilterEffectDescription();
            case 64:
                return getToningEffectDescription();
            default:
                return super.getDescription(tagType);
        }
    }

    public String getPictureControlAdjustDescription() {
        return getIndexedDescription(48, "Default Settings", "Quick Adjust", "Full Control");
    }

    public String getFilterEffectDescription() {
        byte[] value = ((NikonPictureControl2Directory) this._directory).getByteArray(63);
        if (value == null) {
            return null;
        }
        switch (value[0]) {
            case Byte.MIN_VALUE:
                return "Off";
            case -127:
                return "Yellow";
            case -126:
                return "Orange";
            case -125:
                return "Red";
            case -124:
                return "Green";
            case -1:
                return "N/A";
            default:
                return super.getDescription(63);
        }
    }

    public String getToningEffectDescription() {
        byte[] value = ((NikonPictureControl2Directory) this._directory).getByteArray(64);
        if (value == null) {
            return null;
        }
        switch (value[0]) {
            case Byte.MIN_VALUE:
                return "B&W";
            case -127:
                return "Sepia";
            case -126:
                return "Cyanotype";
            case -125:
                return "Red";
            case -124:
                return "Yellow";
            case -123:
                return "Green";
            case -122:
                return "Blue-green";
            case -121:
                return "Blue";
            case -120:
                return "Purple-blue";
            case -119:
                return "Red-purple";
            case -1:
                return "N/A";
            default:
                return super.getDescription(64);
        }
    }
}
