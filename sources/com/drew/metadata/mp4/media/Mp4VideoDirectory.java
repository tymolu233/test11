package com.drew.metadata.mp4.media;

import com.drew.lang.annotations.NotNull;
import java.util.HashMap;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mp4/media/Mp4VideoDirectory.class */
public class Mp4VideoDirectory extends Mp4MediaDirectory {
    public static final int TAG_VENDOR = 201;
    public static final int TAG_TEMPORAL_QUALITY = 202;
    public static final int TAG_SPATIAL_QUALITY = 203;
    public static final int TAG_WIDTH = 204;
    public static final int TAG_HEIGHT = 205;
    public static final int TAG_HORIZONTAL_RESOLUTION = 206;
    public static final int TAG_VERTICAL_RESOLUTION = 207;
    public static final int TAG_COMPRESSOR_NAME = 208;
    public static final int TAG_DEPTH = 209;
    public static final int TAG_COMPRESSION_TYPE = 210;
    public static final int TAG_GRAPHICS_MODE = 211;
    public static final int TAG_OPCOLOR = 212;
    public static final int TAG_COLOR_TABLE = 213;
    public static final int TAG_FRAME_RATE = 214;

    @NotNull
    private static final HashMap<Integer, String> _tagNameMap = new HashMap<>();

    public Mp4VideoDirectory() {
        setDescriptor(new Mp4VideoDescriptor(this));
    }

    static {
        Mp4MediaDirectory.addMp4MediaTags(_tagNameMap);
        _tagNameMap.put(201, "Vendor");
        _tagNameMap.put(202, "Temporal Quality");
        _tagNameMap.put(203, "Spatial Quality");
        _tagNameMap.put(204, "Width");
        _tagNameMap.put(205, "Height");
        _tagNameMap.put(206, "Horizontal Resolution");
        _tagNameMap.put(207, "Vertical Resolution");
        _tagNameMap.put(208, "Compressor Name");
        _tagNameMap.put(Integer.valueOf(TAG_DEPTH), "Depth");
        _tagNameMap.put(Integer.valueOf(TAG_COMPRESSION_TYPE), "Compression Type");
        _tagNameMap.put(Integer.valueOf(TAG_GRAPHICS_MODE), "Graphics Mode");
        _tagNameMap.put(Integer.valueOf(TAG_OPCOLOR), "Opcolor");
        _tagNameMap.put(Integer.valueOf(TAG_COLOR_TABLE), "Color Table");
        _tagNameMap.put(Integer.valueOf(TAG_FRAME_RATE), "Frame Rate");
    }

    @Override // com.drew.metadata.mp4.Mp4Directory, com.drew.metadata.Directory
    @NotNull
    public String getName() {
        return "MP4 Video";
    }

    @Override // com.drew.metadata.mp4.Mp4Directory, com.drew.metadata.Directory
    @NotNull
    protected HashMap<Integer, String> getTagNameMap() {
        return _tagNameMap;
    }
}
