package com.drew.metadata.bmp;

import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.TagDescriptor;
import com.drew.metadata.bmp.BmpHeaderDirectory;
import java.text.DecimalFormat;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/bmp/BmpHeaderDescriptor.class */
public class BmpHeaderDescriptor extends TagDescriptor<BmpHeaderDirectory> {
    public BmpHeaderDescriptor(@NotNull BmpHeaderDirectory directory) {
        super(directory);
    }

    @Override // com.drew.metadata.TagDescriptor
    public String getDescription(int tagType) {
        switch (tagType) {
            case -2:
                return getBitmapTypeDescription();
            case -1:
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 6:
            case 7:
            case 8:
            case 9:
            default:
                return super.getDescription(tagType);
            case 5:
                return getCompressionDescription();
            case 10:
                return getRenderingDescription();
            case 11:
                return getColorEncodingDescription();
            case 12:
            case 13:
            case 14:
            case 15:
                return formatHex(((BmpHeaderDirectory) this._directory).getLongObject(tagType), 8);
            case 16:
                return getColorSpaceTypeDescription();
            case 17:
            case 18:
            case 19:
                return formatFixed1616(((BmpHeaderDirectory) this._directory).getLongObject(tagType));
            case 20:
                return getRenderingIntentDescription();
        }
    }

    @Nullable
    public String getBitmapTypeDescription() {
        BmpHeaderDirectory.BitmapType bitmapType = ((BmpHeaderDirectory) this._directory).getBitmapType();
        if (bitmapType == null) {
            return null;
        }
        return bitmapType.toString();
    }

    @Nullable
    public String getCompressionDescription() {
        BmpHeaderDirectory.Compression compression = ((BmpHeaderDirectory) this._directory).getCompression();
        if (compression != null) {
            return compression.toString();
        }
        Integer value = ((BmpHeaderDirectory) this._directory).getInteger(5);
        if (value == null) {
            return null;
        }
        return "Illegal value 0x" + Integer.toHexString(value.intValue());
    }

    @Nullable
    public String getRenderingDescription() {
        BmpHeaderDirectory.RenderingHalftoningAlgorithm renderingHalftoningAlgorithm = ((BmpHeaderDirectory) this._directory).getRendering();
        if (renderingHalftoningAlgorithm == null) {
            return null;
        }
        return renderingHalftoningAlgorithm.toString();
    }

    @Nullable
    public String getColorEncodingDescription() {
        BmpHeaderDirectory.ColorEncoding colorEncoding = ((BmpHeaderDirectory) this._directory).getColorEncoding();
        if (colorEncoding == null) {
            return null;
        }
        return colorEncoding.toString();
    }

    @Nullable
    public String getColorSpaceTypeDescription() {
        BmpHeaderDirectory.ColorSpaceType colorSpaceType = ((BmpHeaderDirectory) this._directory).getColorSpaceType();
        if (colorSpaceType == null) {
            return null;
        }
        return colorSpaceType.toString();
    }

    @Nullable
    public String getRenderingIntentDescription() {
        BmpHeaderDirectory.RenderingIntent renderingIntent = ((BmpHeaderDirectory) this._directory).getRenderingIntent();
        if (renderingIntent == null) {
            return null;
        }
        return renderingIntent.toString();
    }

    @Nullable
    public static String formatHex(@Nullable Integer value, int digits) {
        if (value == null) {
            return null;
        }
        return formatHex(value.intValue() & 4294967295L, digits);
    }

    @NotNull
    public static String formatHex(int value, int digits) {
        return formatHex(value & 4294967295L, digits);
    }

    @Nullable
    public static String formatHex(@Nullable Long value, int digits) {
        if (value == null) {
            return null;
        }
        return formatHex(value.longValue(), digits);
    }

    @NotNull
    public static String formatHex(long value, int digits) {
        return String.format("0x%0" + digits + "X", Long.valueOf(value));
    }

    @Nullable
    public static String formatFixed1616(Integer value) {
        if (value == null) {
            return null;
        }
        return formatFixed1616(value.intValue() & 4294967295L);
    }

    @NotNull
    public static String formatFixed1616(int value) {
        return formatFixed1616(value & 4294967295L);
    }

    @Nullable
    public static String formatFixed1616(Long value) {
        if (value == null) {
            return null;
        }
        return formatFixed1616(value.longValue());
    }

    @NotNull
    public static String formatFixed1616(long value) {
        Double d = Double.valueOf(value / 65536.0d);
        DecimalFormat format = new DecimalFormat("0.###");
        return format.format(d);
    }
}
