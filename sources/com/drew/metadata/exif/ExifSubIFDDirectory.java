package com.drew.metadata.exif;

import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.Directory;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/exif/ExifSubIFDDirectory.class */
public class ExifSubIFDDirectory extends ExifDirectoryBase {
    public static final int TAG_INTEROP_OFFSET = 40965;

    @NotNull
    private static final HashMap<Integer, String> _tagNameMap = new HashMap<>();

    public ExifSubIFDDirectory() {
        setDescriptor(new ExifSubIFDDescriptor(this));
    }

    static {
        addExifTagNames(_tagNameMap);
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    public String getName() {
        return "Exif SubIFD";
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    protected HashMap<Integer, String> getTagNameMap() {
        return _tagNameMap;
    }

    @Nullable
    public Date getDateModified() {
        return getDateModified(null);
    }

    @Nullable
    public Date getDateModified(@Nullable TimeZone timeZone) {
        Directory parent = getParent();
        if (parent instanceof ExifIFD0Directory) {
            TimeZone timeZoneModified = getTimeZone(ExifDirectoryBase.TAG_TIME_ZONE);
            return parent.getDate(306, getString(ExifDirectoryBase.TAG_SUBSECOND_TIME), timeZoneModified != null ? timeZoneModified : timeZone);
        }
        return null;
    }

    @Nullable
    public Date getDateOriginal() {
        return getDateOriginal(null);
    }

    @Nullable
    public Date getDateOriginal(@Nullable TimeZone timeZone) {
        TimeZone timeZoneOriginal = getTimeZone(ExifDirectoryBase.TAG_TIME_ZONE_ORIGINAL);
        return getDate(ExifDirectoryBase.TAG_DATETIME_ORIGINAL, getString(ExifDirectoryBase.TAG_SUBSECOND_TIME_ORIGINAL), timeZoneOriginal != null ? timeZoneOriginal : timeZone);
    }

    @Nullable
    public Date getDateDigitized() {
        return getDateDigitized(null);
    }

    @Nullable
    public Date getDateDigitized(@Nullable TimeZone timeZone) {
        TimeZone timeZoneDigitized = getTimeZone(ExifDirectoryBase.TAG_TIME_ZONE_DIGITIZED);
        return getDate(ExifDirectoryBase.TAG_DATETIME_DIGITIZED, getString(ExifDirectoryBase.TAG_SUBSECOND_TIME_DIGITIZED), timeZoneDigitized != null ? timeZoneDigitized : timeZone);
    }

    @Nullable
    private TimeZone getTimeZone(int tagType) {
        String timeOffset = getString(tagType);
        if (timeOffset != null && timeOffset.matches("[\\+\\-]\\d\\d:\\d\\d")) {
            return TimeZone.getTimeZone("GMT" + timeOffset);
        }
        return null;
    }
}
