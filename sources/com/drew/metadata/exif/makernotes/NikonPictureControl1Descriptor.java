package com.drew.metadata.exif.makernotes;

import com.drew.metadata.TagDescriptor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/exif/makernotes/NikonPictureControl1Descriptor.class */
public final class NikonPictureControl1Descriptor extends TagDescriptor<NikonPictureControl1Directory> {
    public NikonPictureControl1Descriptor(NikonPictureControl1Directory directory) {
        super(directory);
    }

    @Override // com.drew.metadata.TagDescriptor
    public String getDescription(int tagType) {
        switch (tagType) {
            case 48:
                return getPictureControlAdjustDescription();
            case 55:
                return getFilterEffectDescription();
            case 56:
                return getToningEffectDescription();
            default:
                return super.getDescription(tagType);
        }
    }

    public String getPictureControlAdjustDescription() {
        return getIndexedDescription(48, "Default Settings", "Quick Adjust", "Full Control");
    }

    public String getFilterEffectDescription() {
        Integer value = ((NikonPictureControl1Directory) this._directory).getInteger(55);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 128:
                return "Off";
            case 129:
                return "Yellow";
            case 130:
                return "Orange";
            case 131:
                return "Red";
            case 132:
                return "Green";
            case 255:
                return "N/A";
            default:
                return super.getDescription(55);
        }
    }

    public String getToningEffectDescription() {
        Integer value = ((NikonPictureControl1Directory) this._directory).getInteger(56);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 128:
                return "B&W";
            case 129:
                return "Sepia";
            case 130:
                return "Cyanotype";
            case 131:
                return "Red";
            case 132:
                return "Yellow";
            case 133:
                return "Green";
            case 134:
                return "Blue-green";
            case 135:
                return "Blue";
            case 136:
                return "Purple-blue";
            case 137:
                return "Red-purple";
            case 255:
                return "N/A";
            default:
                return super.getDescription(56);
        }
    }
}
