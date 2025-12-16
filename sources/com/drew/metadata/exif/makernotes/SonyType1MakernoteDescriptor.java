package com.drew.metadata.exif.makernotes;

import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.TagDescriptor;
import com.drew.metadata.avi.AviDirectory;
import com.drew.metadata.exif.ExifDirectoryBase;
import com.drew.metadata.iptc.IptcDirectory;
import com.drew.metadata.jpeg.JpegDirectory;
import com.drew.metadata.mp4.media.Mp4VideoDirectory;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDLayoutAttributeObject;
import org.springframework.asm.Opcodes;
import org.thymeleaf.standard.processor.StandardSwitchTagProcessor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/exif/makernotes/SonyType1MakernoteDescriptor.class */
public class SonyType1MakernoteDescriptor extends TagDescriptor<SonyType1MakernoteDirectory> {
    public SonyType1MakernoteDescriptor(@NotNull SonyType1MakernoteDirectory directory) {
        super(directory);
    }

    @Override // com.drew.metadata.TagDescriptor
    @Nullable
    public String getDescription(int tagType) {
        switch (tagType) {
            case 258:
                return getImageQualityDescription();
            case 260:
                return getFlashExposureCompensationDescription();
            case 261:
                return getTeleconverterDescription();
            case 277:
                return getWhiteBalanceDescription();
            case SonyType1MakernoteDirectory.TAG_HIGH_ISO_NOISE_REDUCTION /* 8201 */:
                return getHighIsoNoiseReductionDescription();
            case SonyType1MakernoteDirectory.TAG_PICTURE_EFFECT /* 8206 */:
                return getPictureEffectDescription();
            case SonyType1MakernoteDirectory.TAG_SOFT_SKIN_EFFECT /* 8207 */:
                return getSoftSkinEffectDescription();
            case 8209:
                return getVignettingCorrectionDescription();
            case 8210:
                return getLateralChromaticAberrationDescription();
            case SonyType1MakernoteDirectory.TAG_DISTORTION_CORRECTION /* 8211 */:
                return getDistortionCorrectionDescription();
            case SonyType1MakernoteDirectory.TAG_AUTO_PORTRAIT_FRAMED /* 8214 */:
                return getAutoPortraitFramedDescription();
            case SonyType1MakernoteDirectory.TAG_FOCUS_MODE /* 8219 */:
                return getFocusModeDescription();
            case SonyType1MakernoteDirectory.TAG_AF_POINT_SELECTED /* 8222 */:
                return getAFPointSelectedDescription();
            case SonyType1MakernoteDirectory.TAG_SONY_MODEL_ID /* 45057 */:
                return getSonyModelIdDescription();
            case SonyType1MakernoteDirectory.TAG_COLOR_TEMPERATURE /* 45089 */:
                return getColorTemperatureDescription();
            case SonyType1MakernoteDirectory.TAG_SCENE_MODE /* 45091 */:
                return getSceneModeDescription();
            case SonyType1MakernoteDirectory.TAG_ZONE_MATCHING /* 45092 */:
                return getZoneMatchingDescription();
            case SonyType1MakernoteDirectory.TAG_DYNAMIC_RANGE_OPTIMISER /* 45093 */:
                return getDynamicRangeOptimizerDescription();
            case SonyType1MakernoteDirectory.TAG_IMAGE_STABILISATION /* 45094 */:
                return getImageStabilizationDescription();
            case SonyType1MakernoteDirectory.TAG_COLOR_MODE /* 45097 */:
                return getColorModeDescription();
            case SonyType1MakernoteDirectory.TAG_MACRO /* 45120 */:
                return getMacroDescription();
            case SonyType1MakernoteDirectory.TAG_EXPOSURE_MODE /* 45121 */:
                return getExposureModeDescription();
            case SonyType1MakernoteDirectory.TAG_AF_MODE /* 45123 */:
                return getAFModeDescription();
            case SonyType1MakernoteDirectory.TAG_AF_ILLUMINATOR /* 45124 */:
                return getAFIlluminatorDescription();
            case SonyType1MakernoteDirectory.TAG_JPEG_QUALITY /* 45127 */:
                return getJpegQualityDescription();
            case SonyType1MakernoteDirectory.TAG_FLASH_LEVEL /* 45128 */:
                return getFlashLevelDescription();
            case SonyType1MakernoteDirectory.TAG_RELEASE_MODE /* 45129 */:
                return getReleaseModeDescription();
            case SonyType1MakernoteDirectory.TAG_SEQUENCE_NUMBER /* 45130 */:
                return getSequenceNumberDescription();
            case SonyType1MakernoteDirectory.TAG_ANTI_BLUR /* 45131 */:
                return getAntiBlurDescription();
            case SonyType1MakernoteDirectory.TAG_LONG_EXPOSURE_NOISE_REDUCTION_OR_FOCUS_MODE /* 45134 */:
                return getLongExposureNoiseReductionDescription();
            default:
                return super.getDescription(tagType);
        }
    }

    @Nullable
    public String getImageQualityDescription() {
        return getIndexedDescription(258, "RAW", "Super Fine", "Fine", "Standard", "Economy", "Extra Fine", "RAW + JPEG", "Compressed RAW", "Compressed RAW + JPEG");
    }

    @Nullable
    public String getFlashExposureCompensationDescription() {
        return getFormattedInt(260, "%d EV");
    }

    @Nullable
    public String getTeleconverterDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(261);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 0:
                return "None";
            case 72:
                return "Minolta/Sony AF 2x APO (D)";
            case 80:
                return "Minolta AF 2x APO II";
            case 96:
                return "Minolta AF 2x APO";
            case 136:
                return "Minolta/Sony AF 1.4x APO (D)";
            case 144:
                return "Minolta AF 1.4x APO II";
            case 160:
                return "Minolta AF 1.4x APO";
            default:
                return "Unknown (" + value + ")";
        }
    }

    @Nullable
    public String getWhiteBalanceDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(277);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 0:
                return "Auto";
            case 1:
                return "Color Temperature/Color Filter";
            case 16:
                return "Daylight";
            case 32:
                return "Cloudy";
            case 48:
                return "Shade";
            case 64:
                return "Tungsten";
            case 80:
                return "Flash";
            case 96:
                return "Fluorescent";
            case 112:
                return "Custom";
            default:
                return "Unknown (" + value + ")";
        }
    }

    @Nullable
    public String getColorTemperatureDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(SonyType1MakernoteDirectory.TAG_COLOR_TEMPERATURE);
        if (value == null) {
            return null;
        }
        if (value.intValue() == 0) {
            return "Auto";
        }
        int kelvin = ((value.intValue() & 16711680) >> 8) | ((value.intValue() & (-16777216)) >> 24);
        return String.format("%d K", Integer.valueOf(kelvin));
    }

    @Nullable
    public String getZoneMatchingDescription() {
        return getIndexedDescription(SonyType1MakernoteDirectory.TAG_ZONE_MATCHING, "ISO Setting Used", "High Key", "Low Key");
    }

    @Nullable
    public String getDynamicRangeOptimizerDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(SonyType1MakernoteDirectory.TAG_DYNAMIC_RANGE_OPTIMISER);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 0:
                return "Off";
            case 1:
                return "Standard";
            case 2:
                return "Advanced Auto";
            case 3:
                return "Auto";
            case 4:
            case 5:
            case 6:
            case 7:
            case 13:
            case 14:
            case 15:
            default:
                return String.format("Unknown (%d)", value);
            case 8:
                return "Advanced LV1";
            case 9:
                return "Advanced LV2";
            case 10:
                return "Advanced LV3";
            case 11:
                return "Advanced LV4";
            case 12:
                return "Advanced LV5";
            case 16:
                return "LV1";
            case 17:
                return "LV2";
            case 18:
                return "LV3";
            case 19:
                return "LV4";
            case 20:
                return "LV5";
        }
    }

    @Nullable
    public String getImageStabilizationDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(SonyType1MakernoteDirectory.TAG_IMAGE_STABILISATION);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 0:
                return "Off";
            case 1:
                return "On";
            default:
                return "N/A";
        }
    }

    @Nullable
    public String getColorModeDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(SonyType1MakernoteDirectory.TAG_COLOR_MODE);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 0:
                return "Standard";
            case 1:
                return "Vivid";
            case 2:
                return "Portrait";
            case 3:
                return "Landscape";
            case 4:
                return "Sunset";
            case 5:
                return "Night Portrait";
            case 6:
                return "Black & White";
            case 7:
                return "Adobe RGB";
            case 12:
            case 100:
                return "Neutral";
            case 13:
            case 101:
                return "Clear";
            case 14:
            case 102:
                return "Deep";
            case 15:
            case 103:
                return "Light";
            case 16:
                return "Autumn";
            case 17:
                return "Sepia";
            case 104:
                return "Night View";
            case 105:
                return "Autumn Leaves";
            default:
                return String.format("Unknown (%d)", value);
        }
    }

    @Nullable
    public String getMacroDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(SonyType1MakernoteDirectory.TAG_MACRO);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 0:
                return "Off";
            case 1:
                return "On";
            case 2:
                return "Magnifying Glass/Super Macro";
            case 65535:
                return "N/A";
            default:
                return String.format("Unknown (%d)", value);
        }
    }

    @Nullable
    public String getExposureModeDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(SonyType1MakernoteDirectory.TAG_EXPOSURE_MODE);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 0:
                return "Program";
            case 1:
                return "Portrait";
            case 2:
                return "Beach";
            case 3:
                return "Sports";
            case 4:
                return "Snow";
            case 5:
                return "Landscape";
            case 6:
                return "Auto";
            case 7:
                return "Aperture Priority";
            case 8:
                return "Shutter Priority";
            case 9:
                return "Night Scene / Twilight";
            case 10:
                return "Hi-Speed Shutter";
            case 11:
                return "Twilight Portrait";
            case 12:
                return "Soft Snap/Portrait";
            case 13:
                return "Fireworks";
            case 14:
                return "Smile Shutter";
            case 15:
                return "Manual";
            case 18:
                return "High Sensitivity";
            case 19:
                return "Macro";
            case 20:
                return "Advanced Sports Shooting";
            case 29:
                return "Underwater";
            case 33:
                return "Food";
            case 34:
                return "Panorama";
            case 35:
                return "Handheld Night Shot";
            case 36:
                return "Anti Motion Blur";
            case 37:
                return "Pet";
            case 38:
                return "Backlight Correction HDR";
            case 39:
                return "Superior Auto";
            case 40:
                return "Background Defocus";
            case 41:
                return "Soft Skin";
            case 42:
                return "3D Image";
            case 65535:
                return "N/A";
            default:
                return String.format("Unknown (%d)", value);
        }
    }

    @Nullable
    public String getJpegQualityDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(SonyType1MakernoteDirectory.TAG_JPEG_QUALITY);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 0:
                return PDLayoutAttributeObject.LINE_HEIGHT_NORMAL;
            case 1:
                return "Fine";
            case 2:
                return "Extra Fine";
            case 65535:
                return "N/A";
            default:
                return String.format("Unknown (%d)", value);
        }
    }

    @Nullable
    public String getAntiBlurDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(SonyType1MakernoteDirectory.TAG_ANTI_BLUR);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 0:
                return "Off";
            case 1:
                return "On (Continuous)";
            case 2:
                return "On (Shooting)";
            case 65535:
                return "N/A";
            default:
                return String.format("Unknown (%d)", value);
        }
    }

    @Nullable
    public String getLongExposureNoiseReductionDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(SonyType1MakernoteDirectory.TAG_LONG_EXPOSURE_NOISE_REDUCTION_OR_FOCUS_MODE);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 0:
                return "Off";
            case 1:
                return "On";
            case 65535:
                return "N/A";
            default:
                return String.format("Unknown (%d)", value);
        }
    }

    @Nullable
    public String getHighIsoNoiseReductionDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(SonyType1MakernoteDirectory.TAG_HIGH_ISO_NOISE_REDUCTION);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 0:
                return "Off";
            case 1:
                return "On";
            case 2:
                return PDLayoutAttributeObject.LINE_HEIGHT_NORMAL;
            case 3:
                return "High";
            case 256:
                return "Auto";
            case 65535:
                return "N/A";
            default:
                return String.format("Unknown (%d)", value);
        }
    }

    @Nullable
    public String getPictureEffectDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(SonyType1MakernoteDirectory.TAG_PICTURE_EFFECT);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 0:
                return "Off";
            case 1:
                return "Toy Camera";
            case 2:
                return "Pop Color";
            case 3:
                return "Posterization";
            case 4:
                return "Posterization B/W";
            case 5:
                return "Retro Photo";
            case 6:
                return "Soft High Key";
            case 7:
                return "Partial Color (red)";
            case 8:
                return "Partial Color (green)";
            case 9:
                return "Partial Color (blue)";
            case 10:
                return "Partial Color (yellow)";
            case 11:
            case 12:
            case 14:
            case 15:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 67:
            case 68:
            case 69:
            case 70:
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case PanasonicMakernoteDirectory.TAG_AF_POINT_POSITION /* 77 */:
            case 78:
            case Opcodes.IASTORE /* 79 */:
            case 81:
            case 82:
            case 83:
            case 84:
            case Opcodes.CASTORE /* 85 */:
            case 86:
            case Opcodes.POP /* 87 */:
            case 88:
            case 89:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case Opcodes.SWAP /* 95 */:
            case 96:
            case 99:
            case 100:
            case 101:
            case 102:
            case 103:
            case 104:
            case 105:
            case Opcodes.FMUL /* 106 */:
            case 107:
            case 108:
            case 109:
            case Opcodes.FDIV /* 110 */:
            case 111:
            default:
                return String.format("Unknown (%d)", value);
            case 13:
                return "High Contrast Monochrome";
            case 16:
                return "Toy Camera (normal)";
            case 17:
                return "Toy Camera (cool)";
            case 18:
                return "Toy Camera (warm)";
            case 19:
                return "Toy Camera (green)";
            case 20:
                return "Toy Camera (magenta)";
            case 32:
                return "Soft Focus (low)";
            case 33:
                return "Soft Focus";
            case 34:
                return "Soft Focus (high)";
            case 48:
                return "Miniature (auto)";
            case 49:
                return "Miniature (top)";
            case 50:
                return "Miniature (middle horizontal)";
            case 51:
                return "Miniature (bottom)";
            case 52:
                return "Miniature (left)";
            case 53:
                return "Miniature (middle vertical)";
            case 54:
                return "Miniature (right)";
            case 64:
                return "HDR Painting (low)";
            case 65:
                return "HDR Painting";
            case 66:
                return "HDR Painting (high)";
            case 80:
                return "Rich-tone Monochrome";
            case 97:
                return "Water Color";
            case 98:
                return "Water Color 2";
            case 112:
                return "Illustration (low)";
            case Opcodes.LREM /* 113 */:
                return "Illustration";
            case Opcodes.FREM /* 114 */:
                return "Illustration (high)";
        }
    }

    @Nullable
    public String getSoftSkinEffectDescription() {
        return getIndexedDescription(SonyType1MakernoteDirectory.TAG_SOFT_SKIN_EFFECT, "Off", "Low", "Mid", "High");
    }

    @Nullable
    public String getVignettingCorrectionDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(8209);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case -1:
                return "N/A";
            case 0:
                return "Off";
            case 1:
            default:
                return String.format("Unknown (%d)", value);
            case 2:
                return "Auto";
        }
    }

    @Nullable
    public String getLateralChromaticAberrationDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(8210);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case -1:
                return "N/A";
            case 0:
                return "Off";
            case 1:
            default:
                return String.format("Unknown (%d)", value);
            case 2:
                return "Auto";
        }
    }

    @Nullable
    public String getDistortionCorrectionDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(SonyType1MakernoteDirectory.TAG_DISTORTION_CORRECTION);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case -1:
                return "N/A";
            case 0:
                return "Off";
            case 1:
            default:
                return String.format("Unknown (%d)", value);
            case 2:
                return "Auto";
        }
    }

    @Nullable
    public String getAutoPortraitFramedDescription() {
        return getIndexedDescription(SonyType1MakernoteDirectory.TAG_AUTO_PORTRAIT_FRAMED, "No", "Yes");
    }

    @Nullable
    public String getFocusModeDescription() {
        return getIndexedDescription(SonyType1MakernoteDirectory.TAG_FOCUS_MODE, "Manual", null, "AF-A", "AF-C", "AF-S", null, "DMF", "AF-D");
    }

    @Nullable
    public String getAFPointSelectedDescription() {
        return getIndexedDescription(SonyType1MakernoteDirectory.TAG_AF_POINT_SELECTED, "Auto", "Center", "Top", "Upper-right", "Right", "Lower-right", "Bottom", "Lower-left", "Left", "Upper-left\t  \t", "Far Right", "Far Left", "Upper-middle", "Near Right", "Lower-middle", "Near Left", "Upper Far Right", "Lower Far Right", "Lower Far Left", "Upper Far Left");
    }

    @Nullable
    public String getSonyModelIdDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(SonyType1MakernoteDirectory.TAG_SONY_MODEL_ID);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 2:
                return "DSC-R1";
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
            case 69:
            case 70:
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case PanasonicMakernoteDirectory.TAG_AF_POINT_POSITION /* 77 */:
            case 78:
            case Opcodes.IASTORE /* 79 */:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case Opcodes.CASTORE /* 85 */:
            case 86:
            case Opcodes.POP /* 87 */:
            case 88:
            case 89:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case Opcodes.SWAP /* 95 */:
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
            case 102:
            case 103:
            case 104:
            case 105:
            case Opcodes.FMUL /* 106 */:
            case 107:
            case 108:
            case 109:
            case Opcodes.FDIV /* 110 */:
            case 111:
            case 112:
            case Opcodes.LREM /* 113 */:
            case Opcodes.FREM /* 114 */:
            case 115:
            case 116:
            case Opcodes.LNEG /* 117 */:
            case Opcodes.FNEG /* 118 */:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
            case 136:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 143:
            case 144:
            case 145:
            case 146:
            case 147:
            case 148:
            case 149:
            case 150:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
            case 160:
            case 161:
            case 162:
            case 163:
            case 164:
            case 165:
            case 166:
            case 167:
            case 168:
            case 169:
            case 170:
            case 171:
            case 172:
            case 173:
            case 174:
            case 175:
            case 176:
            case 177:
            case 178:
            case 179:
            case 180:
            case 181:
            case 182:
            case 183:
            case 184:
            case 185:
            case Opcodes.INVOKEDYNAMIC /* 186 */:
            case 187:
            case Opcodes.NEWARRAY /* 188 */:
            case 189:
            case Opcodes.ARRAYLENGTH /* 190 */:
            case Opcodes.ATHROW /* 191 */:
            case Opcodes.CHECKCAST /* 192 */:
            case Opcodes.INSTANCEOF /* 193 */:
            case Opcodes.MONITORENTER /* 194 */:
            case Opcodes.MONITOREXIT /* 195 */:
            case 196:
            case Opcodes.MULTIANEWARRAY /* 197 */:
            case Opcodes.IFNULL /* 198 */:
            case Opcodes.IFNONNULL /* 199 */:
            case 200:
            case 201:
            case 202:
            case 203:
            case 204:
            case 205:
            case 206:
            case 207:
            case 208:
            case Mp4VideoDirectory.TAG_DEPTH /* 209 */:
            case Mp4VideoDirectory.TAG_COMPRESSION_TYPE /* 210 */:
            case Mp4VideoDirectory.TAG_GRAPHICS_MODE /* 211 */:
            case Mp4VideoDirectory.TAG_OPCOLOR /* 212 */:
            case Mp4VideoDirectory.TAG_COLOR_TABLE /* 213 */:
            case Mp4VideoDirectory.TAG_FRAME_RATE /* 214 */:
            case 215:
            case 216:
            case 217:
            case 218:
            case 219:
            case 220:
            case 221:
            case 222:
            case 223:
            case CanonMakernoteDirectory.TAG_SENSOR_INFO_ARRAY /* 224 */:
            case 225:
            case 226:
            case 227:
            case 228:
            case 229:
            case 230:
            case 231:
            case 232:
            case 233:
            case 234:
            case 235:
            case 236:
            case 237:
            case 238:
            case 239:
            case 240:
            case 241:
            case 242:
            case 243:
            case 244:
            case 245:
            case 246:
            case 247:
            case 248:
            case 249:
            case StandardSwitchTagProcessor.PRECEDENCE /* 250 */:
            case 251:
            case 252:
            case 253:
            case ExifDirectoryBase.TAG_NEW_SUBFILE_TYPE /* 254 */:
            case 255:
            case 267:
            case 268:
            case 271:
            case 272:
            case 276:
            case 277:
            case 301:
            case 304:
            case 314:
            case ExifDirectoryBase.TAG_ARTIST /* 315 */:
            case 316:
            case AviDirectory.TAG_DATETIME_ORIGINAL /* 320 */:
            case 321:
            case ExifDirectoryBase.TAG_TILE_WIDTH /* 322 */:
            case ExifDirectoryBase.TAG_TILE_LENGTH /* 323 */:
            case ExifDirectoryBase.TAG_TILE_OFFSETS /* 324 */:
            case ExifDirectoryBase.TAG_TILE_BYTE_COUNTS /* 325 */:
            case IptcDirectory.TAG_DATE_SENT /* 326 */:
            case 327:
            case 328:
            case 329:
            case ExifDirectoryBase.TAG_SUB_IFD_OFFSET /* 330 */:
            case 331:
            case 332:
            case 333:
            case 334:
            case 335:
            case IptcDirectory.TAG_TIME_SENT /* 336 */:
            case 337:
            case ExifDirectoryBase.TAG_EXTRA_SAMPLES /* 338 */:
            case 343:
            case 345:
            case 348:
            case 349:
            case 351:
            case 352:
            case 359:
            case 361:
            case 368:
            case 370:
            case 373:
            case 377:
            case 382:
            default:
                return "Unknown (" + value + ")";
            case 256:
                return "DSLR-A100";
            case 257:
                return "DSLR-A900";
            case 258:
                return "DSLR-A700";
            case 259:
                return "DSLR-A200";
            case 260:
                return "DSLR-A350";
            case 261:
                return "DSLR-A300";
            case 262:
                return "DSLR-A900 (APS-C mode)";
            case 263:
                return "DSLR-A380/A390";
            case 264:
                return "DSLR-A330";
            case 265:
                return "DSLR-A230";
            case 266:
                return "DSLR-A290";
            case 269:
                return "DSLR-A850";
            case 270:
                return "DSLR-A850 (APS-C mode)";
            case 273:
                return "DSLR-A550";
            case 274:
                return "DSLR-A500";
            case 275:
                return "DSLR-A450";
            case 278:
                return "NEX-5";
            case 279:
                return "NEX-3";
            case 280:
                return "SLT-A33";
            case 281:
                return "SLT-A55V";
            case 282:
                return "DSLR-A560";
            case 283:
                return "DSLR-A580";
            case 284:
                return "NEX-C3";
            case 285:
                return "SLT-A35";
            case 286:
                return "SLT-A65V";
            case OlympusImageProcessingMakernoteDirectory.TagWbGLevel /* 287 */:
                return "SLT-A77V";
            case 288:
                return "NEX-5N";
            case 289:
                return "NEX-7";
            case OlympusRawInfoMakernoteDirectory.TagWbRbLevelsFineWeather /* 290 */:
                return "NEX-VG20E";
            case 291:
                return "SLT-A37";
            case OlympusRawInfoMakernoteDirectory.TagWbRbLevelsEveningSunlight /* 292 */:
                return "SLT-A57";
            case 293:
                return "NEX-F3";
            case 294:
                return "SLT-A99V";
            case 295:
                return "NEX-6";
            case 296:
                return "NEX-5R";
            case ExifDirectoryBase.TAG_PAGE_NUMBER /* 297 */:
                return "DSC-RX100";
            case 298:
                return "DSC-RX1";
            case 299:
                return "NEX - VG900";
            case 300:
                return "NEX - VG30E";
            case 302:
                return "ILCE - 3000 / ILCE - 3500";
            case 303:
                return "SLT - A58";
            case 305:
                return "NEX - 3N";
            case 306:
                return "ILCE-7";
            case 307:
                return "NEX-5T";
            case 308:
                return "DSC-RX100M2";
            case 309:
                return "DSC-RX10";
            case 310:
                return "DSC-RX1R";
            case 311:
                return "ILCE-7R";
            case 312:
                return "ILCE-6000";
            case 313:
                return "ILCE-5000";
            case ExifDirectoryBase.TAG_PREDICTOR /* 317 */:
                return "DSC-RX100M3";
            case ExifDirectoryBase.TAG_WHITE_POINT /* 318 */:
                return "ILCE-7S";
            case ExifDirectoryBase.TAG_PRIMARY_CHROMATICITIES /* 319 */:
                return "ILCA-77M2";
            case ExifDirectoryBase.TAG_SAMPLE_FORMAT /* 339 */:
                return "ILCE-5100";
            case 340:
                return "ILCE-7M2";
            case 341:
                return "DSC-RX100M4";
            case ExifDirectoryBase.TAG_TRANSFER_RANGE /* 342 */:
                return "DSC-RX10M2";
            case 344:
                return "DSC-RX1RM2";
            case IptcDirectory.TAG_CODED_CHARACTER_SET /* 346 */:
                return "ILCE-QX1";
            case ExifDirectoryBase.TAG_JPEG_TABLES /* 347 */:
                return "ILCE-7RM2";
            case 350:
                return "ILCE-7SM2";
            case 353:
                return "ILCA-68";
            case 354:
                return "ILCA-99M2";
            case 355:
                return "DSC-RX10M3";
            case IptcDirectory.TAG_UNIQUE_OBJECT_NAME /* 356 */:
                return "DSC-RX100M5";
            case 357:
                return "ILCE-6300";
            case 358:
                return "ILCE-9";
            case 360:
                return "ILCE-6500";
            case 362:
                return "ILCE-7RM3";
            case 363:
                return "ILCE-7M3";
            case 364:
                return "DSC-RX0";
            case 365:
                return "DSC-RX10M4";
            case 366:
                return "DSC-RX100M6";
            case 367:
                return "DSC-HX99";
            case 369:
                return "DSC-RX100M5A";
            case 371:
                return "ILCE-6400";
            case 372:
                return "DSC-RX0M2";
            case 374:
                return "DSC-RX100M7";
            case 375:
                return "ILCE-7RM4";
            case IptcDirectory.TAG_ARM_IDENTIFIER /* 376 */:
                return "ILCE-9M2";
            case IptcDirectory.TAG_ARM_VERSION /* 378 */:
                return "ILCE-6600";
            case 379:
                return "ILCE-6100";
            case 380:
                return "ZV-1";
            case 381:
                return "ILCE-7C";
            case 383:
                return "ILCE-7SM3";
        }
    }

    @Nullable
    public String getSceneModeDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(SonyType1MakernoteDirectory.TAG_SCENE_MODE);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 0:
                return "Standard";
            case 1:
                return "Portrait";
            case 2:
                return "Text";
            case 3:
                return "Night Scene";
            case 4:
                return "Sunset";
            case 5:
                return "Sports";
            case 6:
                return "Landscape";
            case 7:
                return "Night Portrait";
            case 8:
                return "Macro";
            case 9:
                return "Super Macro";
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            default:
                return "Unknown (" + value + ")";
            case 16:
                return "Auto";
            case 17:
                return "Night View/Portrait";
            case 18:
                return "Sweep Panorama";
            case 19:
                return "Handheld Night Shot";
            case 20:
                return "Anti Motion Blur";
            case 21:
                return "Cont. Priority AE";
            case 22:
                return "Auto+";
            case 23:
                return "3D Sweep Panorama";
            case 24:
                return "Superior Auto";
            case 25:
                return "High Sensitivity";
            case 26:
                return "Fireworks";
            case 27:
                return "Food";
            case 28:
                return "Pet";
        }
    }

    @Nullable
    public String getAFModeDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(SonyType1MakernoteDirectory.TAG_AF_MODE);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 0:
                return "Default";
            case 1:
                return "Multi";
            case 2:
                return "Center";
            case 3:
                return "Spot";
            case 4:
                return "Flexible Spot";
            case 6:
                return "Touch";
            case 14:
                return "Manual Focus";
            case 15:
                return "Face Detected";
            case 65535:
                return "n/a";
            default:
                return "Unknown (" + value + ")";
        }
    }

    @Nullable
    public String getAFIlluminatorDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(SonyType1MakernoteDirectory.TAG_AF_ILLUMINATOR);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 0:
                return "Off";
            case 1:
                return "Auto";
            case 65535:
                return "n/a";
            default:
                return "Unknown (" + value + ")";
        }
    }

    @Nullable
    public String getFlashLevelDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(SonyType1MakernoteDirectory.TAG_FLASH_LEVEL);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case -32768:
                return "Low";
            case JpegDirectory.TAG_COMPRESSION_TYPE /* -3 */:
                return "-3/3";
            case -2:
                return "-2/3";
            case -1:
                return "-1/3";
            case 0:
                return PDLayoutAttributeObject.LINE_HEIGHT_NORMAL;
            case 1:
                return "+1/3";
            case 2:
                return "+2/3";
            case 3:
                return "+3/3";
            case 128:
                return "n/a";
            case 32767:
                return "High";
            default:
                return "Unknown (" + value + ")";
        }
    }

    @Nullable
    public String getReleaseModeDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(SonyType1MakernoteDirectory.TAG_RELEASE_MODE);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 0:
                return PDLayoutAttributeObject.LINE_HEIGHT_NORMAL;
            case 2:
                return "Continuous";
            case 5:
                return "Exposure Bracketing";
            case 6:
                return "White Balance Bracketing";
            case 65535:
                return "n/a";
            default:
                return "Unknown (" + value + ")";
        }
    }

    @Nullable
    public String getSequenceNumberDescription() {
        Integer value = ((SonyType1MakernoteDirectory) this._directory).getInteger(SonyType1MakernoteDirectory.TAG_RELEASE_MODE);
        if (value == null) {
            return null;
        }
        switch (value.intValue()) {
            case 0:
                return "Single";
            case 65535:
                return "n/a";
            default:
                return value.toString();
        }
    }
}
