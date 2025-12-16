package com.drew.metadata.heif;

import java.util.ArrayList;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/HeifBoxTypes.class */
public class HeifBoxTypes {
    public static final String BOX_FILE_TYPE = "ftyp";
    public static final String BOX_PRIMARY_ITEM = "pitm";
    public static final String BOX_ITEM_PROTECTION = "ipro";
    public static final String BOX_ITEM_INFO = "iinf";
    public static final String BOX_ITEM_LOCATION = "iloc";
    public static final String BOX_HANDLER = "hdlr";
    public static final String BOX_HVC1 = "hvc1";
    public static final String BOX_IMAGE_SPATIAL_EXTENTS = "ispe";
    public static final String BOX_AUXILIARY_TYPE_PROPERTY = "auxC";
    public static final String BOX_IMAGE_ROTATION = "irot";
    public static final String BOX_COLOUR_INFO = "colr";
    public static final String BOX_PIXEL_INFORMATION = "pixi";
    private static final ArrayList<String> _boxList = new ArrayList<>();

    static {
        _boxList.add("ftyp");
        _boxList.add(BOX_ITEM_PROTECTION);
        _boxList.add(BOX_PRIMARY_ITEM);
        _boxList.add(BOX_ITEM_INFO);
        _boxList.add(BOX_ITEM_LOCATION);
        _boxList.add("hdlr");
        _boxList.add(BOX_HVC1);
        _boxList.add(BOX_IMAGE_SPATIAL_EXTENTS);
        _boxList.add(BOX_AUXILIARY_TYPE_PROPERTY);
        _boxList.add(BOX_IMAGE_ROTATION);
        _boxList.add(BOX_COLOUR_INFO);
        _boxList.add(BOX_PIXEL_INFORMATION);
    }
}
