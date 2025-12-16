package org.apache.pdfbox.pdmodel.documentinterchange.prepress;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.graphics.PDLineDashPattern;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/documentinterchange/prepress/PDBoxStyle.class */
public class PDBoxStyle implements COSObjectable {
    public static final String GUIDELINE_STYLE_SOLID = "S";
    public static final String GUIDELINE_STYLE_DASHED = "D";
    private final COSDictionary dictionary;

    public PDBoxStyle() {
        this.dictionary = new COSDictionary();
    }

    public PDBoxStyle(COSDictionary dic) {
        this.dictionary = dic;
    }

    @Override // org.apache.pdfbox.pdmodel.common.COSObjectable
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }

    public PDColor getGuidelineColor() {
        COSArray colorValues = (COSArray) this.dictionary.getDictionaryObject(COSName.f298C);
        if (colorValues == null) {
            colorValues = new COSArray();
            colorValues.add((COSBase) COSInteger.ZERO);
            colorValues.add((COSBase) COSInteger.ZERO);
            colorValues.add((COSBase) COSInteger.ZERO);
            this.dictionary.setItem(COSName.f298C, (COSBase) colorValues);
        }
        return new PDColor(colorValues.toFloatArray(), PDDeviceRGB.INSTANCE);
    }

    public void setGuideLineColor(PDColor color) {
        COSArray values = null;
        if (color != null) {
            values = color.toCOSArray();
        }
        this.dictionary.setItem(COSName.f298C, (COSBase) values);
    }

    public float getGuidelineWidth() {
        return this.dictionary.getFloat(COSName.f385W, 1.0f);
    }

    public void setGuidelineWidth(float width) {
        this.dictionary.setFloat(COSName.f385W, width);
    }

    public String getGuidelineStyle() {
        return this.dictionary.getNameAsString(COSName.f363S, "S");
    }

    public void setGuidelineStyle(String style) {
        this.dictionary.setName(COSName.f363S, style);
    }

    public PDLineDashPattern getLineDashPattern() {
        COSArray d = (COSArray) this.dictionary.getDictionaryObject(COSName.f309D);
        if (d == null) {
            d = new COSArray();
            d.add((COSBase) COSInteger.THREE);
            this.dictionary.setItem(COSName.f309D, (COSBase) d);
        }
        COSArray lineArray = new COSArray();
        lineArray.add((COSBase) d);
        PDLineDashPattern pattern = new PDLineDashPattern(lineArray, 0);
        return pattern;
    }

    public void setLineDashPattern(COSArray dashArray) {
        COSArray array = null;
        if (dashArray != null) {
            array = dashArray;
        }
        this.dictionary.setItem(COSName.f309D, (COSBase) array);
    }
}
