package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.graphics.PDLineDashPattern;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/interactive/annotation/PDBorderStyleDictionary.class */
public class PDBorderStyleDictionary implements COSObjectable {
    public static final String STYLE_SOLID = "S";
    public static final String STYLE_DASHED = "D";
    public static final String STYLE_BEVELED = "B";
    public static final String STYLE_INSET = "I";
    public static final String STYLE_UNDERLINE = "U";
    private final COSDictionary dictionary;

    public PDBorderStyleDictionary() {
        this.dictionary = new COSDictionary();
    }

    public PDBorderStyleDictionary(COSDictionary dict) {
        this.dictionary = dict;
    }

    @Override // org.apache.pdfbox.pdmodel.common.COSObjectable
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }

    public void setWidth(float w) {
        if (w == ((int) w)) {
            getCOSObject().setInt(COSName.f385W, (int) w);
        } else {
            getCOSObject().setFloat(COSName.f385W, w);
        }
    }

    public float getWidth() {
        if (getCOSObject().getDictionaryObject(COSName.f385W) instanceof COSName) {
            return 0.0f;
        }
        return getCOSObject().getFloat(COSName.f385W, 1.0f);
    }

    public void setStyle(String s) {
        getCOSObject().setName(COSName.f363S, s);
    }

    public String getStyle() {
        return getCOSObject().getNameAsString(COSName.f363S, "S");
    }

    public void setDashStyle(COSArray dashArray) {
        getCOSObject().setItem(COSName.f309D, (COSBase) dashArray);
    }

    public PDLineDashPattern getDashStyle() {
        COSArray d = (COSArray) getCOSObject().getDictionaryObject(COSName.f309D);
        if (d == null) {
            d = new COSArray();
            d.add((COSBase) COSInteger.THREE);
            getCOSObject().setItem(COSName.f309D, (COSBase) d);
        }
        return new PDLineDashPattern(d, 0);
    }
}
