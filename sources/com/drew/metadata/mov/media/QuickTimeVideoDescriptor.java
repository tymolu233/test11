package com.drew.metadata.mov.media;

import com.drew.lang.annotations.NotNull;
import com.drew.metadata.mov.QuickTimeDescriptor;
import com.drew.metadata.mov.QuickTimeDirectory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/media/QuickTimeVideoDescriptor.class */
public class QuickTimeVideoDescriptor extends QuickTimeDescriptor {
    public QuickTimeVideoDescriptor(@NotNull QuickTimeVideoDirectory directory) {
        super(directory);
    }

    @Override // com.drew.metadata.mov.QuickTimeDescriptor, com.drew.metadata.TagDescriptor
    public String getDescription(int tagType) {
        switch (tagType) {
            case 4:
            case 5:
                return getPixelDescription(tagType);
            case 6:
            case 7:
            case 8:
            case 10:
            case 12:
            default:
                return super.getDescription(tagType);
            case 9:
                return getDepthDescription(tagType);
            case 11:
                return getGraphicsModeDescription();
            case 13:
                return getColorTableDescription(tagType);
        }
    }

    private String getPixelDescription(int tagType) {
        String value = ((QuickTimeDirectory) this._directory).getString(tagType);
        if (value == null) {
            return null;
        }
        return value + " pixels";
    }

    private String getDepthDescription(int tagType) {
        Integer value = ((QuickTimeDirectory) this._directory).getInteger(tagType);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 1:
            case 2:
            case 4:
            case 8:
            case 16:
            case 24:
            case 32:
                return value + "-bit color";
            case 3:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 33:
            case 35:
            case 37:
            case 38:
            case 39:
            default:
                return "Unknown (" + value + ")";
            case 34:
            case 36:
            case 40:
                return (value.intValue() - 32) + "-bit grayscale";
        }
    }

    private String getColorTableDescription(int tagType) {
        Integer value = ((QuickTimeDirectory) this._directory).getInteger(tagType);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case -1:
                Integer depth = ((QuickTimeDirectory) this._directory).getInteger(9);
                if (depth != null && depth.intValue() < 16) {
                    return "Default";
                }
                return "None";
            case 0:
                return "Color table within file";
            default:
                return "Unknown (" + value + ")";
        }
    }

    private String getGraphicsModeDescription() {
        Integer value = ((QuickTimeDirectory) this._directory).getInteger(11);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 0:
                return "Copy";
            case 32:
                return "Blend";
            case 36:
                return "Transparent";
            case 64:
                return "Dither copy";
            case 256:
                return "Straight alpha";
            case 257:
                return "Premul white alpha";
            case 258:
                return "Premul black alpha";
            case 259:
                return "Composition (dither copy)";
            case 260:
                return "Straight alpha blend";
            default:
                return "Unknown (" + value + ")";
        }
    }
}
