package com.drew.metadata.exif.makernotes;

import com.drew.lang.ByteArrayReader;
import com.drew.lang.annotations.NotNull;
import java.io.IOException;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.HashMap;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/exif/makernotes/SonyTag9050bDirectory.class */
public class SonyTag9050bDirectory extends SonyEncodedDataDirectoryBase {
    public static final int TAG_SHUTTER = 38;
    public static final int TAG_FLASH_STATUS = 57;
    public static final int TAG_SHUTTER_COUNT = 58;
    public static final int TAG_SONY_EXPOSURE_TIME = 70;
    public static final int TAG_SONY_F_NUMBER = 72;
    public static final int TAG_RELEASE_MODE_2 = 109;
    public static final int TAG_INTERNAL_SERIAL_NUMBER = 136;
    public static final int TAG_LENS_MOUNT = 261;
    public static final int TAG_LENS_FORMAT = 262;
    public static final int TAG_LENS_TYPE_2 = 263;
    public static final int TAG_DISTORTION_CORR_PARAMS_PRESENT = 267;
    public static final int TAG_APS_C_SIZE_CAPTURE = 276;
    public static final int TAG_LENS_SPEC_FEATURES = 278;
    public static final int TAG_SHUTTER_COUNT_3 = 415;

    @NotNull
    private static final HashMap<Integer, String> _tagNameMap = new HashMap<>();

    static {
        _tagNameMap.put(38, "Shutter");
        _tagNameMap.put(57, "Flash Status");
        _tagNameMap.put(58, "Shutter Count");
        _tagNameMap.put(70, "Sony Exposure Time");
        _tagNameMap.put(72, "Sony F Number");
        _tagNameMap.put(109, "Release Mode 2");
        _tagNameMap.put(136, "Internal Serial Number");
        _tagNameMap.put(261, "Lens Mount");
        _tagNameMap.put(262, "Lens Format");
        _tagNameMap.put(263, "Lens Type 2");
        _tagNameMap.put(267, "Distortion Corr Params Present");
        _tagNameMap.put(276, "APS-C Size Capture");
        _tagNameMap.put(278, "Lens Spec Features");
        _tagNameMap.put(415, "Shutter Count 3");
    }

    public SonyTag9050bDirectory() {
        setDescriptor(new SonyTag9050bDescriptor(this));
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    public String getName() {
        return "Sony 9050B";
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    protected HashMap<Integer, String> getTagNameMap() {
        return _tagNameMap;
    }

    public static SonyTag9050bDirectory read(byte[] bytes) {
        SonyTag9050bDirectory dir = new SonyTag9050bDirectory();
        try {
            decipherInPlace(bytes);
            ByteArrayReader reader = new ByteArrayReader(bytes);
            reader.setMotorolaByteOrder(false);
            int shutter0 = reader.getUInt16(38);
            int shutter1 = reader.getUInt16(38 + 2);
            int shutter2 = reader.getUInt16(38 + 4);
            dir.setIntArray(38, new int[]{shutter0, shutter1, shutter2});
            int flashStatus = reader.getUInt8(57);
            dir.setInt(57, flashStatus);
            long shutterCount = reader.getUInt32(58);
            dir.setLong(58, shutterCount);
            int expTime = reader.getUInt16(70);
            float expTimeFlt = (float) Math.pow(2.0d, 16 - (expTime / 256));
            DecimalFormat format = new DecimalFormat("0.#############");
            format.setRoundingMode(RoundingMode.HALF_UP);
            dir.setFloat(70, expTimeFlt);
            int fNumber = reader.getUInt16(72);
            dir.setInt(72, fNumber);
            int serialNum0 = reader.getUInt8(136);
            int serialNum1 = reader.getUInt8(136 + 1);
            int serialNum2 = reader.getUInt8(136 + 2);
            int serialNum3 = reader.getUInt8(136 + 3);
            int serialNum4 = reader.getUInt8(136 + 4);
            int serialNum5 = reader.getUInt8(136 + 5);
            int[] serialNumber = {serialNum0, serialNum1, serialNum2, serialNum3, serialNum4, serialNum5};
            dir.setIntArray(136, serialNumber);
            int lensMount = reader.getUInt8(261);
            dir.setInt(261, lensMount);
            int lensFormat = reader.getUInt8(262);
            dir.setInt(262, lensFormat);
            int lensType2 = reader.getUInt16(263);
            dir.setInt(263, lensType2);
            int distortCorrParamsPresent = reader.getUInt8(267);
            dir.setInt(267, distortCorrParamsPresent);
            int apsCSizeCapture = reader.getUInt8(276);
            dir.setInt(276, apsCSizeCapture);
            byte[] lensSpecFeatures = reader.getBytes(278, 2);
            dir.setByteArray(276, lensSpecFeatures);
        } catch (IOException e) {
            dir.addError(e.getMessage());
        }
        return dir;
    }
}
