package com.drew.metadata.mov.media;

import com.drew.metadata.mov.QuickTimeDirectory;
import java.util.HashMap;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/media/QuickTimeMediaDirectory.class */
public abstract class QuickTimeMediaDirectory extends QuickTimeDirectory {
    public static final int TAG_CREATION_TIME = 20481;
    public static final int TAG_MODIFICATION_TIME = 20482;
    public static final int TAG_DURATION = 20483;

    protected static void addQuickTimeMediaTags(HashMap<Integer, String> map) {
        map.put(Integer.valueOf(TAG_CREATION_TIME), "Creation Time");
        map.put(Integer.valueOf(TAG_MODIFICATION_TIME), "Modification Time");
        map.put(Integer.valueOf(TAG_DURATION), "Duration");
    }
}
