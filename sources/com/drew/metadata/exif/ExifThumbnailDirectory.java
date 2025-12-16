package com.drew.metadata.exif;

import com.drew.lang.annotations.NotNull;
import java.util.HashMap;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/exif/ExifThumbnailDirectory.class */
public class ExifThumbnailDirectory extends ExifDirectoryBase {
    public static final int TAG_THUMBNAIL_OFFSET = 513;
    public static final int TAG_THUMBNAIL_LENGTH = 514;

    @Deprecated
    public static final int TAG_THUMBNAIL_COMPRESSION = 259;

    @NotNull
    private static final HashMap<Integer, String> _tagNameMap = new HashMap<>();
    private final int _exifStartOffset;

    static {
        addExifTagNames(_tagNameMap);
        _tagNameMap.put(513, "Thumbnail Offset");
        _tagNameMap.put(514, "Thumbnail Length");
    }

    public ExifThumbnailDirectory(int exifStartOffset) {
        this._exifStartOffset = exifStartOffset;
        setDescriptor(new ExifThumbnailDescriptor(this));
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    public String getName() {
        return "Exif Thumbnail";
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    protected HashMap<Integer, String> getTagNameMap() {
        return _tagNameMap;
    }

    public int getExifStartOffset() {
        return this._exifStartOffset;
    }

    public Integer getAdjustedThumbnailOffset() {
        Integer offset = getInteger(513);
        if (offset == null) {
            return null;
        }
        return Integer.valueOf(offset.intValue() + this._exifStartOffset);
    }
}
