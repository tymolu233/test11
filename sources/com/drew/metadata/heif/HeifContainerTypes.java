package com.drew.metadata.heif;

import java.util.ArrayList;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/HeifContainerTypes.class */
public class HeifContainerTypes {
    public static final String BOX_METADATA = "meta";
    public static final String BOX_IMAGE_PROPERTY = "iprp";
    public static final String BOX_ITEM_PROPERTY = "ipco";
    public static final String BOX_MEDIA_DATA = "mdat";
    private static final ArrayList<String> _containerList = new ArrayList<>();

    static {
        _containerList.add("meta");
        _containerList.add(BOX_IMAGE_PROPERTY);
        _containerList.add(BOX_ITEM_PROPERTY);
    }
}
