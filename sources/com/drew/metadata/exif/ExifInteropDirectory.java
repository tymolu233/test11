package com.drew.metadata.exif;

import com.drew.lang.annotations.NotNull;
import java.util.HashMap;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/exif/ExifInteropDirectory.class */
public class ExifInteropDirectory extends ExifDirectoryBase {

    @NotNull
    private static final HashMap<Integer, String> _tagNameMap = new HashMap<>();

    static {
        addExifTagNames(_tagNameMap);
    }

    public ExifInteropDirectory() {
        setDescriptor(new ExifInteropDescriptor(this));
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    public String getName() {
        return "Interoperability";
    }

    @Override // com.drew.metadata.Directory
    @NotNull
    protected HashMap<Integer, String> getTagNameMap() {
        return _tagNameMap;
    }
}
