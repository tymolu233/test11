package com.drew.metadata.heif;

import com.drew.lang.annotations.NotNull;
import com.drew.metadata.Directory;
import java.util.HashMap;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/HeifDirectory.class */
public class HeifDirectory extends Directory {
    public static final int TAG_MAJOR_BRAND = 1;
    public static final int TAG_MINOR_VERSION = 2;
    public static final int TAG_COMPATIBLE_BRANDS = 3;
    public static final int TAG_IMAGE_WIDTH = 4;
    public static final int TAG_IMAGE_HEIGHT = 5;
    public static final int TAG_IMAGE_ROTATION = 6;
    public static final int TAG_BITS_PER_CHANNEL = 7;

    @NotNull
    private static final HashMap<Integer, String> _tagNameMap = new HashMap<>();

    static {
        _tagNameMap.put(1, "Major Brand");
        _tagNameMap.put(2, "Minor Version");
        _tagNameMap.put(3, "Compatible Brands");
        _tagNameMap.put(4, "Width");
        _tagNameMap.put(5, "Height");
        _tagNameMap.put(6, "Rotation");
        _tagNameMap.put(7, "Bits Per Channel");
    }

    public HeifDirectory() {
        setDescriptor(new HeifDescriptor(this));
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    public String getName() {
        return "HEIF";
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    protected HashMap<Integer, String> getTagNameMap() {
        return _tagNameMap;
    }
}
