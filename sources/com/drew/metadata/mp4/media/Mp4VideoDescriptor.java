package com.drew.metadata.mp4.media;

import com.drew.lang.annotations.NotNull;
import com.drew.metadata.TagDescriptor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mp4/media/Mp4VideoDescriptor.class */
public class Mp4VideoDescriptor extends TagDescriptor<Mp4VideoDirectory> {
    public Mp4VideoDescriptor(@NotNull Mp4VideoDirectory directory) {
        super(directory);
    }

    @Override // com.drew.metadata.TagDescriptor
    public String getDescription(int tagType) {
        switch (tagType) {
            case 204:
            case 205:
                return getPixelDescription(tagType);
            case 206:
            case 207:
            case 208:
            case Mp4VideoDirectory.TAG_COMPRESSION_TYPE /* 210 */:
            case Mp4VideoDirectory.TAG_OPCOLOR /* 212 */:
            default:
                return super.getDescription(tagType);
            case Mp4VideoDirectory.TAG_DEPTH /* 209 */:
                return getDepthDescription();
            case Mp4VideoDirectory.TAG_GRAPHICS_MODE /* 211 */:
                return getGraphicsModeDescription();
            case Mp4VideoDirectory.TAG_COLOR_TABLE /* 213 */:
                return getColorTableDescription();
        }
    }

    private String getPixelDescription(int tagType) {
        String value = ((Mp4VideoDirectory) this._directory).getString(tagType);
        if (value == null) {
            return null;
        }
        return value + " pixels";
    }

    private String getDepthDescription() {
        Integer value = ((Mp4VideoDirectory) this._directory).getInteger(Mp4VideoDirectory.TAG_DEPTH);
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

    private String getColorTableDescription() {
        Integer value = ((Mp4VideoDirectory) this._directory).getInteger(Mp4VideoDirectory.TAG_COLOR_TABLE);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case -1:
                Integer depth = ((Mp4VideoDirectory) this._directory).getInteger(Mp4VideoDirectory.TAG_DEPTH);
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
        Integer value = ((Mp4VideoDirectory) this._directory).getInteger(Mp4VideoDirectory.TAG_GRAPHICS_MODE);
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
