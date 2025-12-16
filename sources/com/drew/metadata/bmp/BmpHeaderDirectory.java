package com.drew.metadata.bmp;

import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.Directory;
import java.util.HashMap;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/bmp/BmpHeaderDirectory.class */
public class BmpHeaderDirectory extends Directory {
    public static final int TAG_BITMAP_TYPE = -2;
    public static final int TAG_HEADER_SIZE = -1;
    public static final int TAG_IMAGE_HEIGHT = 1;
    public static final int TAG_IMAGE_WIDTH = 2;
    public static final int TAG_COLOUR_PLANES = 3;
    public static final int TAG_BITS_PER_PIXEL = 4;
    public static final int TAG_COMPRESSION = 5;
    public static final int TAG_X_PIXELS_PER_METER = 6;
    public static final int TAG_Y_PIXELS_PER_METER = 7;
    public static final int TAG_PALETTE_COLOUR_COUNT = 8;
    public static final int TAG_IMPORTANT_COLOUR_COUNT = 9;
    public static final int TAG_RENDERING = 10;
    public static final int TAG_COLOR_ENCODING = 11;
    public static final int TAG_RED_MASK = 12;
    public static final int TAG_GREEN_MASK = 13;
    public static final int TAG_BLUE_MASK = 14;
    public static final int TAG_ALPHA_MASK = 15;
    public static final int TAG_COLOR_SPACE_TYPE = 16;
    public static final int TAG_GAMMA_RED = 17;
    public static final int TAG_GAMMA_GREEN = 18;
    public static final int TAG_GAMMA_BLUE = 19;
    public static final int TAG_INTENT = 20;
    public static final int TAG_LINKED_PROFILE = 21;

    @NotNull
    private static final HashMap<Integer, String> _tagNameMap = new HashMap<>();

    static {
        _tagNameMap.put(-2, "Bitmap type");
        _tagNameMap.put(-1, "Header Size");
        _tagNameMap.put(1, "Image Height");
        _tagNameMap.put(2, "Image Width");
        _tagNameMap.put(3, "Planes");
        _tagNameMap.put(4, "Bits Per Pixel");
        _tagNameMap.put(5, "Compression");
        _tagNameMap.put(6, "X Pixels per Meter");
        _tagNameMap.put(7, "Y Pixels per Meter");
        _tagNameMap.put(8, "Palette Colour Count");
        _tagNameMap.put(9, "Important Colour Count");
        _tagNameMap.put(10, "Rendering");
        _tagNameMap.put(11, "Color Encoding");
        _tagNameMap.put(12, "Red Mask");
        _tagNameMap.put(13, "Green Mask");
        _tagNameMap.put(14, "Blue Mask");
        _tagNameMap.put(15, "Alpha Mask");
        _tagNameMap.put(16, "Color Space Type");
        _tagNameMap.put(17, "Red Gamma Curve");
        _tagNameMap.put(18, "Green Gamma Curve");
        _tagNameMap.put(19, "Blue Gamma Curve");
        _tagNameMap.put(20, "Rendering Intent");
        _tagNameMap.put(21, "Linked Profile File Name");
    }

    public BmpHeaderDirectory() {
        setDescriptor(new BmpHeaderDescriptor(this));
    }

    @Nullable
    public BitmapType getBitmapType() {
        Integer value = getInteger(-2);
        if (value == null) {
            return null;
        }
        return BitmapType.typeOf(value.intValue());
    }

    @Nullable
    public Compression getCompression() {
        return Compression.typeOf(this);
    }

    @Nullable
    public RenderingHalftoningAlgorithm getRendering() {
        Integer value = getInteger(10);
        if (value == null) {
            return null;
        }
        return RenderingHalftoningAlgorithm.typeOf(value.intValue());
    }

    @Nullable
    public ColorEncoding getColorEncoding() {
        Integer value = getInteger(11);
        if (value == null) {
            return null;
        }
        return ColorEncoding.typeOf(value.intValue());
    }

    @Nullable
    public ColorSpaceType getColorSpaceType() {
        Long value = getLongObject(16);
        if (value == null) {
            return null;
        }
        return ColorSpaceType.typeOf(value.longValue());
    }

    @Nullable
    public RenderingIntent getRenderingIntent() {
        Integer value = getInteger(20);
        if (value == null) {
            return null;
        }
        return RenderingIntent.typeOf(value.intValue());
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    public String getName() {
        return "BMP Header";
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    protected HashMap<Integer, String> getTagNameMap() {
        return _tagNameMap;
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/bmp/BmpHeaderDirectory$BitmapType.class */
    public enum BitmapType {
        BITMAP(BmpReader.BITMAP),
        OS2_BITMAP_ARRAY(BmpReader.OS2_BITMAP_ARRAY),
        OS2_ICON(BmpReader.OS2_ICON),
        OS2_COLOR_ICON(BmpReader.OS2_COLOR_ICON),
        OS2_COLOR_POINTER(BmpReader.OS2_COLOR_POINTER),
        OS2_POINTER(BmpReader.OS2_POINTER);

        private final int value;

        BitmapType(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        @Nullable
        public static BitmapType typeOf(int value) {
            for (BitmapType bitmapType : values()) {
                if (bitmapType.value == value) {
                    return bitmapType;
                }
            }
            return null;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            switch (this) {
                case BITMAP:
                    return "Standard";
                case OS2_BITMAP_ARRAY:
                    return "Bitmap Array";
                case OS2_COLOR_ICON:
                    return "Color Icon";
                case OS2_COLOR_POINTER:
                    return "Color Pointer";
                case OS2_ICON:
                    return "Monochrome Icon";
                case OS2_POINTER:
                    return "Monochrome Pointer";
                default:
                    throw new IllegalStateException("Unimplemented bitmap type " + super.toString());
            }
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/bmp/BmpHeaderDirectory$Compression.class */
    public enum Compression {
        BI_RGB(0),
        BI_RLE8(1),
        BI_RLE4(2),
        BI_BITFIELDS(3),
        BI_HUFFMAN_1D(3),
        BI_JPEG(4),
        BI_RLE24(4),
        BI_PNG(5),
        BI_ALPHABITFIELDS(6),
        BI_CMYK(11),
        BI_CMYKRLE8(12),
        BI_CMYKRLE4(13);

        private final int value;

        Compression(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        @Nullable
        public static Compression typeOf(@NotNull BmpHeaderDirectory directory) {
            Integer headerSize;
            Integer value = directory.getInteger(5);
            if (value == null || (headerSize = directory.getInteger(-1)) == null) {
                return null;
            }
            return typeOf(value.intValue(), headerSize.intValue());
        }

        @Nullable
        public static Compression typeOf(int value, int headerSize) {
            switch (value) {
                case 0:
                    return BI_RGB;
                case 1:
                    return BI_RLE8;
                case 2:
                    return BI_RLE4;
                case 3:
                    return headerSize == 64 ? BI_HUFFMAN_1D : BI_BITFIELDS;
                case 4:
                    return headerSize == 64 ? BI_RLE24 : BI_JPEG;
                case 5:
                    return BI_PNG;
                case 6:
                    return BI_ALPHABITFIELDS;
                case 7:
                case 8:
                case 9:
                case 10:
                default:
                    return null;
                case 11:
                    return BI_CMYK;
                case 12:
                    return BI_CMYKRLE8;
                case 13:
                    return BI_CMYKRLE4;
            }
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            switch (this) {
                case BI_RGB:
                    return "None";
                case BI_RLE8:
                    return "RLE 8-bit/pixel";
                case BI_RLE4:
                    return "RLE 4-bit/pixel";
                case BI_BITFIELDS:
                    return "Bit Fields";
                case BI_HUFFMAN_1D:
                    return "Huffman 1D";
                case BI_JPEG:
                    return "JPEG";
                case BI_RLE24:
                    return "RLE 24-bit/pixel";
                case BI_PNG:
                    return "PNG";
                case BI_ALPHABITFIELDS:
                    return "RGBA Bit Fields";
                case BI_CMYK:
                    return "CMYK Uncompressed";
                case BI_CMYKRLE8:
                    return "CMYK RLE-8";
                case BI_CMYKRLE4:
                    return "CMYK RLE-4";
                default:
                    throw new IllegalStateException("Unimplemented compression type " + super.toString());
            }
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/bmp/BmpHeaderDirectory$RenderingHalftoningAlgorithm.class */
    public enum RenderingHalftoningAlgorithm {
        NONE(0),
        ERROR_DIFFUSION(1),
        PANDA(2),
        SUPER_CIRCLE(3);

        private final int value;

        RenderingHalftoningAlgorithm(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        @Nullable
        public static RenderingHalftoningAlgorithm typeOf(int value) {
            for (RenderingHalftoningAlgorithm renderingHalftoningAlgorithm : values()) {
                if (renderingHalftoningAlgorithm.value == value) {
                    return renderingHalftoningAlgorithm;
                }
            }
            return null;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            switch (this) {
                case NONE:
                    return "No Halftoning Algorithm";
                case ERROR_DIFFUSION:
                    return "Error Diffusion Halftoning";
                case PANDA:
                    return "Processing Algorithm for Noncoded Document Acquisition";
                case SUPER_CIRCLE:
                    return "Super-circle Halftoning";
                default:
                    throw new IllegalStateException("Unimplemented rendering halftoning algorithm type " + super.toString());
            }
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/bmp/BmpHeaderDirectory$ColorEncoding.class */
    public enum ColorEncoding {
        RGB(0);

        private final int value;

        ColorEncoding(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        @Nullable
        public static ColorEncoding typeOf(int value) {
            if (value == 0) {
                return RGB;
            }
            return null;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/bmp/BmpHeaderDirectory$ColorSpaceType.class */
    public enum ColorSpaceType {
        LCS_CALIBRATED_RGB(0),
        LCS_sRGB(1934772034),
        LCS_WINDOWS_COLOR_SPACE(1466527264),
        PROFILE_LINKED(1279872587),
        PROFILE_EMBEDDED(1296188740);

        private final long value;

        ColorSpaceType(long value) {
            this.value = value;
        }

        public long getValue() {
            return this.value;
        }

        @Nullable
        public static ColorSpaceType typeOf(long value) {
            for (ColorSpaceType colorSpaceType : values()) {
                if (colorSpaceType.value == value) {
                    return colorSpaceType;
                }
            }
            return null;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            switch (this) {
                case LCS_CALIBRATED_RGB:
                    return "Calibrated RGB";
                case LCS_sRGB:
                    return "sRGB Color Space";
                case LCS_WINDOWS_COLOR_SPACE:
                    return "System Default Color Space, sRGB";
                case PROFILE_LINKED:
                    return "Linked Profile";
                case PROFILE_EMBEDDED:
                    return "Embedded Profile";
                default:
                    throw new IllegalStateException("Unimplemented color space type " + super.toString());
            }
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/bmp/BmpHeaderDirectory$RenderingIntent.class */
    public enum RenderingIntent {
        LCS_GM_BUSINESS(1),
        LCS_GM_GRAPHICS(2),
        LCS_GM_IMAGES(4),
        LCS_GM_ABS_COLORIMETRIC(8);

        private final int value;

        RenderingIntent(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        @Nullable
        public static RenderingIntent typeOf(long value) {
            for (RenderingIntent renderingIntent : values()) {
                if (renderingIntent.value == value) {
                    return renderingIntent;
                }
            }
            return null;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            switch (this) {
                case LCS_GM_BUSINESS:
                    return "Graphic, Saturation";
                case LCS_GM_GRAPHICS:
                    return "Proof, Relative Colorimetric";
                case LCS_GM_IMAGES:
                    return "Picture, Perceptual";
                case LCS_GM_ABS_COLORIMETRIC:
                    return "Match, Absolute Colorimetric";
                default:
                    throw new IllegalStateException("Unimplemented rendering intent " + super.toString());
            }
        }
    }
}
