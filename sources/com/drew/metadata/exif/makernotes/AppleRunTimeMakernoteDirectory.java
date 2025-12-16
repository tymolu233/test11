package com.drew.metadata.exif.makernotes;

import com.drew.lang.annotations.NotNull;
import com.drew.metadata.Directory;
import java.util.HashMap;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/exif/makernotes/AppleRunTimeMakernoteDirectory.class */
public class AppleRunTimeMakernoteDirectory extends Directory {

    @NotNull
    protected static final HashMap<Integer, String> _tagNameMap = new HashMap<>();
    public static final int CMTimeFlags = 1;
    public static final int CMTimeEpoch = 2;
    public static final int CMTimeScale = 3;
    public static final int CMTimeValue = 4;

    static {
        _tagNameMap.put(1, "Flags");
        _tagNameMap.put(2, "Epoch");
        _tagNameMap.put(3, "Scale");
        _tagNameMap.put(4, "Value");
    }

    public AppleRunTimeMakernoteDirectory() {
        super.setDescriptor(new AppleRunTimeMakernoteDescriptor(this));
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    public String getName() {
        return "Apple Run Time";
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    protected HashMap<Integer, String> getTagNameMap() {
        return _tagNameMap;
    }
}
