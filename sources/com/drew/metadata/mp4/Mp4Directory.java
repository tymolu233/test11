package com.drew.metadata.mp4;

import com.drew.lang.annotations.NotNull;
import com.drew.metadata.Directory;
import java.util.HashMap;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mp4/Mp4Directory.class */
public class Mp4Directory extends Directory {
    public static final int TAG_CREATION_TIME = 256;
    public static final int TAG_MODIFICATION_TIME = 257;
    public static final int TAG_TIME_SCALE = 258;
    public static final int TAG_DURATION = 259;
    public static final int TAG_DURATION_SECONDS = 260;
    public static final int TAG_PREFERRED_RATE = 261;
    public static final int TAG_PREFERRED_VOLUME = 262;
    public static final int TAG_PREVIEW_TIME = 264;
    public static final int TAG_PREVIEW_DURATION = 265;
    public static final int TAG_POSTER_TIME = 266;
    public static final int TAG_SELECTION_TIME = 267;
    public static final int TAG_SELECTION_DURATION = 268;
    public static final int TAG_CURRENT_TIME = 269;
    public static final int TAG_NEXT_TRACK_ID = 270;
    public static final int TAG_TRANSFORMATION_MATRIX = 271;
    public static final int TAG_ROTATION = 512;
    public static final int TAG_LATITUDE = 8193;
    public static final int TAG_LONGITUDE = 8194;
    public static final int TAG_MEDIA_TIME_SCALE = 774;
    public static final int TAG_MAJOR_BRAND = 1;
    public static final int TAG_MINOR_VERSION = 2;
    public static final int TAG_COMPATIBLE_BRANDS = 3;

    @NotNull
    private static final HashMap<Integer, String> _tagNameMap = new HashMap<>();

    static {
        _tagNameMap.put(1, "Major Brand");
        _tagNameMap.put(2, "Minor Version");
        _tagNameMap.put(3, "Compatible Brands");
        _tagNameMap.put(256, "Creation Time");
        _tagNameMap.put(257, "Modification Time");
        _tagNameMap.put(258, "Media Time Scale");
        _tagNameMap.put(259, "Duration");
        _tagNameMap.put(260, "Duration in Seconds");
        _tagNameMap.put(261, "Preferred Rate");
        _tagNameMap.put(262, "Preferred Volume");
        _tagNameMap.put(264, "Preview Time");
        _tagNameMap.put(265, "Preview Duration");
        _tagNameMap.put(266, "Poster Time");
        _tagNameMap.put(267, "Selection Time");
        _tagNameMap.put(268, "Selection Duration");
        _tagNameMap.put(269, "Current Time");
        _tagNameMap.put(270, "Next Track ID");
        _tagNameMap.put(271, "Transformation Matrix");
        _tagNameMap.put(512, "Rotation");
        _tagNameMap.put(8193, "Latitude");
        _tagNameMap.put(8194, "Longitude");
        _tagNameMap.put(774, "Media Time Scale");
    }

    public Mp4Directory() {
        setDescriptor(new Mp4Descriptor(this));
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    public String getName() {
        return "MP4";
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    protected HashMap<Integer, String> getTagNameMap() {
        return _tagNameMap;
    }
}
