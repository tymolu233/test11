package com.drew.metadata.exif.makernotes;

import com.drew.lang.annotations.NotNull;
import com.drew.metadata.Directory;
import java.util.HashMap;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/exif/makernotes/SamsungType2MakernoteDirectory.class */
public class SamsungType2MakernoteDirectory extends Directory {
    public static final int TagMakerNoteVersion = 1;
    public static final int TagDeviceType = 2;
    public static final int TagSamsungModelId = 3;
    public static final int TagOrientationInfo = 17;
    public static final int TagSmartAlbumColor = 32;
    public static final int TagPictureWizard = 33;
    public static final int TagLocalLocationName = 48;
    public static final int TagPreviewIfd = 53;
    public static final int TagRawDataByteOrder = 64;
    public static final int TagWhiteBalanceSetup = 65;
    public static final int TagCameraTemperature = 67;
    public static final int TagRawDataCFAPattern = 80;
    public static final int TagFaceDetect = 256;
    public static final int TagFaceRecognition = 288;
    public static final int TagFaceName = 291;
    public static final int TagFirmwareName = 40961;
    public static final int TagSerialNumber = 40962;
    public static final int TagLensType = 40963;
    public static final int TagLensFirmware = 40964;
    public static final int TagInternalLensSerialNumber = 40965;
    public static final int TagSensorAreas = 40976;
    public static final int TagColorSpace = 40977;
    public static final int TagSmartRange = 40978;
    public static final int TagExposureCompensation = 40979;
    public static final int TagISO = 40980;
    public static final int TagExposureTime = 40984;
    public static final int TagFNumber = 40985;
    public static final int TagFocalLengthIn35mmFormat = 40986;
    public static final int TagEncryptionKey = 40992;

    @NotNull
    private static final HashMap<Integer, String> _tagNameMap = new HashMap<>();

    static {
        _tagNameMap.put(1, "Maker Note Version");
        _tagNameMap.put(2, "Device Type");
        _tagNameMap.put(3, "Model Id");
        _tagNameMap.put(17, "Orientation Info");
        _tagNameMap.put(32, "Smart Album Color");
        _tagNameMap.put(33, "Picture Wizard");
        _tagNameMap.put(48, "Local Location Name");
        _tagNameMap.put(53, "Preview IFD");
        _tagNameMap.put(64, "Raw Data Byte Order");
        _tagNameMap.put(65, "White Balance Setup");
        _tagNameMap.put(67, "Camera Temperature");
        _tagNameMap.put(80, "Raw Data CFA Pattern");
        _tagNameMap.put(256, "Face Detect");
        _tagNameMap.put(288, "Face Recognition");
        _tagNameMap.put(291, "Face Name");
        _tagNameMap.put(40961, "Firmware Name");
        _tagNameMap.put(40962, "Serial Number");
        _tagNameMap.put(40963, "Lens Type");
        _tagNameMap.put(40964, "Lens Firmware");
        _tagNameMap.put(40965, "Internal Lens Serial Number");
        _tagNameMap.put(Integer.valueOf(TagSensorAreas), "Sensor Areas");
        _tagNameMap.put(Integer.valueOf(TagColorSpace), "Color Space");
        _tagNameMap.put(Integer.valueOf(TagSmartRange), "Smart Range");
        _tagNameMap.put(Integer.valueOf(TagExposureCompensation), "Exposure Compensation");
        _tagNameMap.put(Integer.valueOf(TagISO), "ISO");
        _tagNameMap.put(Integer.valueOf(TagExposureTime), "Exposure Time");
        _tagNameMap.put(Integer.valueOf(TagFNumber), "F-Number");
        _tagNameMap.put(Integer.valueOf(TagFocalLengthIn35mmFormat), "Focal Length in 35mm Format");
        _tagNameMap.put(Integer.valueOf(TagEncryptionKey), "Encryption Key");
    }

    public SamsungType2MakernoteDirectory() {
        setDescriptor(new SamsungType2MakernoteDescriptor(this));
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    public String getName() {
        return "Samsung Makernote";
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    protected HashMap<Integer, String> getTagNameMap() {
        return _tagNameMap;
    }
}
