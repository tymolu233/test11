package com.drew.metadata.photoshop;

import com.drew.lang.ByteArrayReader;
import com.drew.lang.Charsets;
import com.drew.lang.RandomAccessReader;
import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.TagDescriptor;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.fontbox.ttf.OpenTypeScript;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/photoshop/PhotoshopDescriptor.class */
public class PhotoshopDescriptor extends TagDescriptor<PhotoshopDirectory> {
    public PhotoshopDescriptor(@NotNull PhotoshopDirectory directory) {
        super(directory);
    }

    @Override // com.drew.metadata.TagDescriptor
    public String getDescription(int tagType) {
        switch (tagType) {
            case PhotoshopDirectory.TAG_XML /* 1002 */:
            case PhotoshopDirectory.TAG_URL /* 1035 */:
                return getSimpleString(tagType);
            case 1005:
                return getResolutionInfoDescription();
            case 1028:
                return getBinaryDataString(tagType);
            case 1030:
                return getJpegQualityString();
            case 1033:
            case PhotoshopDirectory.TAG_THUMBNAIL /* 1036 */:
                return getThumbnailDescription(tagType);
            case PhotoshopDirectory.TAG_COPYRIGHT /* 1034 */:
                return getBooleanString(tagType);
            case 1037:
            case PhotoshopDirectory.TAG_SEED_NUMBER /* 1044 */:
            case PhotoshopDirectory.TAG_GLOBAL_ALTITUDE /* 1049 */:
            case PhotoshopDirectory.TAG_URL_LIST /* 1054 */:
                return get32BitNumberString(tagType);
            case PhotoshopDirectory.TAG_SLICES /* 1050 */:
                return getSlicesDescription();
            case PhotoshopDirectory.TAG_VERSION /* 1057 */:
                return getVersionDescription();
            case PhotoshopDirectory.TAG_PRINT_SCALE /* 1062 */:
                return getPrintScaleDescription();
            case PhotoshopDirectory.TAG_PIXEL_ASPECT_RATIO /* 1064 */:
                return getPixelAspectRatioString();
            case PhotoshopDirectory.TAG_CLIPPING_PATH_NAME /* 2999 */:
                return getClippingPathNameString(tagType);
            default:
                if (tagType >= 2000 && tagType <= 2998) {
                    return getPathString(tagType);
                }
                return super.getDescription(tagType);
        }
    }

    @Nullable
    public String getJpegQualityString() {
        int i;
        String quality;
        String format;
        String str;
        try {
            byte[] b = ((PhotoshopDirectory) this._directory).getByteArray(1030);
            if (b == null) {
                return ((PhotoshopDirectory) this._directory).getString(1030);
            }
            RandomAccessReader reader = new ByteArrayReader(b);
            int q = reader.getUInt16(0);
            int f = reader.getUInt16(2);
            int s = reader.getUInt16(4);
            if (q <= 65535 && q >= 65533) {
                i = q - 65532;
            } else if (q <= 8) {
                i = q + 4;
            } else {
                i = q;
            }
            int q1 = i;
            switch (q) {
                case 0:
                case 65533:
                case 65534:
                case 65535:
                    quality = "Low";
                    break;
                case 1:
                case 2:
                case 3:
                    quality = "Medium";
                    break;
                case 4:
                case 5:
                    quality = "High";
                    break;
                case 6:
                case 7:
                case 8:
                    quality = "Maximum";
                    break;
                default:
                    quality = OpenTypeScript.UNKNOWN;
                    break;
            }
            switch (f) {
                case 0:
                    format = "Standard";
                    break;
                case 1:
                    format = "Optimised";
                    break;
                case 257:
                    format = "Progressive";
                    break;
                default:
                    format = String.format("Unknown 0x%04X", Integer.valueOf(f));
                    break;
            }
            if (s >= 1 && s <= 3) {
                str = String.format("%d", Integer.valueOf(s + 2));
            } else {
                str = String.format("Unknown 0x%04X", Integer.valueOf(s));
            }
            String scans = str;
            return String.format("%d (%s), %s format, %s scans", Integer.valueOf(q1), quality, format, scans);
        } catch (IOException e) {
            return null;
        }
    }

    @Nullable
    public String getPixelAspectRatioString() {
        try {
            byte[] bytes = ((PhotoshopDirectory) this._directory).getByteArray(PhotoshopDirectory.TAG_PIXEL_ASPECT_RATIO);
            if (bytes == null) {
                return null;
            }
            RandomAccessReader reader = new ByteArrayReader(bytes);
            double d = reader.getDouble64(4);
            return Double.toString(d);
        } catch (Exception e) {
            return null;
        }
    }

    @Nullable
    public String getPrintScaleDescription() {
        try {
            byte[] bytes = ((PhotoshopDirectory) this._directory).getByteArray(PhotoshopDirectory.TAG_PRINT_SCALE);
            if (bytes == null) {
                return null;
            }
            RandomAccessReader reader = new ByteArrayReader(bytes);
            int style = reader.getInt32(0);
            float locX = reader.getFloat32(2);
            float locY = reader.getFloat32(6);
            float scale = reader.getFloat32(10);
            switch (style) {
                case 0:
                    return "Centered, Scale " + scale;
                case 1:
                    return "Size to fit";
                case 2:
                    return String.format("User defined, X:%s Y:%s, Scale:%s", Float.valueOf(locX), Float.valueOf(locY), Float.valueOf(scale));
                default:
                    return String.format("Unknown %04X, X:%s Y:%s, Scale:%s", Integer.valueOf(style), Float.valueOf(locX), Float.valueOf(locY), Float.valueOf(scale));
            }
        } catch (Exception e) {
            return null;
        }
    }

    @Nullable
    public String getResolutionInfoDescription() {
        try {
            byte[] bytes = ((PhotoshopDirectory) this._directory).getByteArray(1005);
            if (bytes == null) {
                return null;
            }
            RandomAccessReader reader = new ByteArrayReader(bytes);
            float resX = reader.getS15Fixed16(0);
            float resY = reader.getS15Fixed16(8);
            DecimalFormat format = new DecimalFormat("0.##");
            return format.format(resX) + "x" + format.format(resY) + " DPI";
        } catch (Exception e) {
            return null;
        }
    }

    @Nullable
    public String getVersionDescription() {
        try {
            byte[] bytes = ((PhotoshopDirectory) this._directory).getByteArray(PhotoshopDirectory.TAG_VERSION);
            if (bytes == null) {
                return null;
            }
            RandomAccessReader reader = new ByteArrayReader(bytes);
            int ver = reader.getInt32(0);
            int readerLength = reader.getInt32(5);
            String readerStr = reader.getString(9, readerLength * 2, "UTF-16");
            int pos = 0 + 4 + 1 + 4 + (readerLength * 2);
            int writerLength = reader.getInt32(pos);
            int pos2 = pos + 4;
            String writerStr = reader.getString(pos2, writerLength * 2, "UTF-16");
            int fileVersion = reader.getInt32(pos2 + (writerLength * 2));
            return String.format("%d (%s, %s) %d", Integer.valueOf(ver), readerStr, writerStr, Integer.valueOf(fileVersion));
        } catch (IOException e) {
            return null;
        }
    }

    @Nullable
    public String getSlicesDescription() {
        try {
            byte[] bytes = ((PhotoshopDirectory) this._directory).getByteArray(PhotoshopDirectory.TAG_SLICES);
            if (bytes == null) {
                return null;
            }
            RandomAccessReader reader = new ByteArrayReader(bytes);
            int nameLength = reader.getInt32(20);
            String name = reader.getString(24, nameLength * 2, "UTF-16");
            int pos = 24 + (nameLength * 2);
            int sliceCount = reader.getInt32(pos);
            return String.format("%s (%d,%d,%d,%d) %d Slices", name, Integer.valueOf(reader.getInt32(4)), Integer.valueOf(reader.getInt32(8)), Integer.valueOf(reader.getInt32(12)), Integer.valueOf(reader.getInt32(16)), Integer.valueOf(sliceCount));
        } catch (IOException e) {
            return null;
        }
    }

    @Nullable
    public String getThumbnailDescription(int tagType) {
        try {
            byte[] v = ((PhotoshopDirectory) this._directory).getByteArray(tagType);
            if (v == null) {
                return null;
            }
            RandomAccessReader reader = new ByteArrayReader(v);
            int format = reader.getInt32(0);
            int width = reader.getInt32(4);
            int height = reader.getInt32(8);
            int totalSize = reader.getInt32(16);
            int compSize = reader.getInt32(20);
            int bpp = reader.getInt32(24);
            Object[] objArr = new Object[6];
            objArr[0] = format == 1 ? "JpegRGB" : "RawRGB";
            objArr[1] = Integer.valueOf(width);
            objArr[2] = Integer.valueOf(height);
            objArr[3] = Integer.valueOf(totalSize);
            objArr[4] = Integer.valueOf(bpp);
            objArr[5] = Integer.valueOf(compSize);
            return String.format("%s, %dx%d, Decomp %d bytes, %d bpp, %d bytes", objArr);
        } catch (IOException e) {
            return null;
        }
    }

    @Nullable
    private String getBooleanString(int tag) {
        byte[] bytes = ((PhotoshopDirectory) this._directory).getByteArray(tag);
        if (bytes == null || bytes.length == 0) {
            return null;
        }
        return bytes[0] == 0 ? "No" : "Yes";
    }

    @Nullable
    private String get32BitNumberString(int tag) {
        byte[] bytes = ((PhotoshopDirectory) this._directory).getByteArray(tag);
        if (bytes == null) {
            return null;
        }
        RandomAccessReader reader = new ByteArrayReader(bytes);
        try {
            return String.format("%d", Integer.valueOf(reader.getInt32(0)));
        } catch (IOException e) {
            return null;
        }
    }

    @Nullable
    private String getSimpleString(int tagType) {
        byte[] bytes = ((PhotoshopDirectory) this._directory).getByteArray(tagType);
        if (bytes == null) {
            return null;
        }
        return new String(bytes);
    }

    @Nullable
    private String getBinaryDataString(int tagType) {
        byte[] bytes = ((PhotoshopDirectory) this._directory).getByteArray(tagType);
        if (bytes == null) {
            return null;
        }
        return String.format("%d bytes binary data", Integer.valueOf(bytes.length));
    }

    @Nullable
    public String getClippingPathNameString(int tagType) {
        try {
            byte[] bytes = ((PhotoshopDirectory) this._directory).getByteArray(tagType);
            if (bytes == null) {
                return null;
            }
            RandomAccessReader reader = new ByteArrayReader(bytes);
            int length = reader.getByte(0);
            return new String(reader.getBytes(1, length), "UTF-8");
        } catch (Exception e) {
            return null;
        }
    }

    @Nullable
    public String getPathString(int tagType) {
        Knot knot;
        Knot knot2;
        try {
            byte[] bytes = ((PhotoshopDirectory) this._directory).getByteArray(tagType);
            if (bytes == null) {
                return null;
            }
            RandomAccessReader reader = new ByteArrayReader(bytes);
            int length = ((int) ((reader.getLength() - reader.getByte(((int) reader.getLength()) - 1)) - 1)) / 26;
            String fillRecord = null;
            Subpath cSubpath = new Subpath();
            Subpath oSubpath = new Subpath();
            ArrayList<Subpath> paths = new ArrayList<>();
            for (int i = 0; i < length; i++) {
                int recordSpacer = 26 * i;
                int selector = reader.getInt16(recordSpacer);
                switch (selector) {
                    case 0:
                        if (cSubpath.size() != 0) {
                            paths.add(cSubpath);
                        }
                        cSubpath = new Subpath("Closed Subpath");
                        break;
                    case 1:
                    case 2:
                        if (selector == 1) {
                            knot2 = new Knot("Linked");
                        } else {
                            knot2 = new Knot("Unlinked");
                        }
                        for (int j = 0; j < 6; j++) {
                            knot2.setPoint(j, reader.getInt8((j * 4) + 2 + recordSpacer) + (reader.getInt24(((j * 4) + 3) + recordSpacer) / Math.pow(2.0d, 24.0d)));
                        }
                        cSubpath.add(knot2);
                        break;
                    case 3:
                        if (oSubpath.size() != 0) {
                            paths.add(oSubpath);
                        }
                        oSubpath = new Subpath("Open Subpath");
                        break;
                    case 4:
                    case 5:
                        if (selector == 4) {
                            knot = new Knot("Linked");
                        } else {
                            knot = new Knot("Unlinked");
                        }
                        for (int j2 = 0; j2 < 6; j2++) {
                            knot.setPoint(j2, reader.getInt8((j2 * 4) + 2 + recordSpacer) + (reader.getInt24(((j2 * 4) + 3) + recordSpacer) / Math.pow(2.0d, 24.0d)));
                        }
                        oSubpath.add(knot);
                        break;
                    case 8:
                        if (reader.getInt16(2 + recordSpacer) == 1) {
                            fillRecord = "with all pixels";
                            break;
                        } else {
                            fillRecord = "without all pixels";
                            break;
                        }
                }
            }
            if (cSubpath.size() != 0) {
                paths.add(cSubpath);
            }
            if (oSubpath.size() != 0) {
                paths.add(oSubpath);
            }
            int nameLength = reader.getByte(((int) reader.getLength()) - 1);
            String name = reader.getString((((int) reader.getLength()) - nameLength) - 1, nameLength, Charsets.ASCII);
            StringBuilder str = new StringBuilder();
            str.append('\"').append(name).append('\"').append(" having ");
            if (fillRecord != null) {
                str.append("initial fill rule \"").append(fillRecord).append("\" and ");
            }
            str.append(paths.size()).append(paths.size() == 1 ? " subpath:" : " subpaths:");
            Iterator<Subpath> it = paths.iterator();
            while (it.hasNext()) {
                Subpath path = it.next();
                str.append("\n- ").append(path.getType()).append(" with ").append(paths.size()).append(paths.size() == 1 ? " knot:" : " knots:");
                for (Knot knot3 : path.getKnots()) {
                    str.append("\n  - ").append(knot3.getType());
                    str.append(" (").append(knot3.getPoint(0)).append(",").append(knot3.getPoint(1)).append(")");
                    str.append(" (").append(knot3.getPoint(2)).append(",").append(knot3.getPoint(3)).append(")");
                    str.append(" (").append(knot3.getPoint(4)).append(",").append(knot3.getPoint(5)).append(")");
                }
            }
            return str.toString();
        } catch (Exception e) {
            return null;
        }
    }
}
