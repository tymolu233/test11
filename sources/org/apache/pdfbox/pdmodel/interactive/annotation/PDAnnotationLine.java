package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDLineAppearanceHandler;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/interactive/annotation/PDAnnotationLine.class */
public class PDAnnotationLine extends PDAnnotationMarkup {
    private PDAppearanceHandler customAppearanceHandler;
    public static final String IT_LINE_ARROW = "LineArrow";
    public static final String IT_LINE_DIMENSION = "LineDimension";
    public static final String LE_SQUARE = "Square";
    public static final String LE_CIRCLE = "Circle";
    public static final String LE_DIAMOND = "Diamond";
    public static final String LE_OPEN_ARROW = "OpenArrow";
    public static final String LE_CLOSED_ARROW = "ClosedArrow";
    public static final String LE_NONE = "None";
    public static final String LE_BUTT = "Butt";
    public static final String LE_R_OPEN_ARROW = "ROpenArrow";
    public static final String LE_R_CLOSED_ARROW = "RClosedArrow";
    public static final String LE_SLASH = "Slash";
    public static final String SUB_TYPE = "Line";

    public PDAnnotationLine() {
        getCOSObject().setName(COSName.SUBTYPE, "Line");
        setLine(new float[]{0.0f, 0.0f, 0.0f, 0.0f});
    }

    public PDAnnotationLine(COSDictionary field) {
        super(field);
    }

    public void setLine(float[] l) {
        COSArray newL = new COSArray();
        newL.setFloatArray(l);
        getCOSObject().setItem(COSName.f337L, (COSBase) newL);
    }

    public float[] getLine() {
        COSArray l = (COSArray) getCOSObject().getDictionaryObject(COSName.f337L);
        return l.toFloatArray();
    }

    @Override // org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup
    public void setStartPointEndingStyle(String style) {
        if (style == null) {
            style = "None";
        }
        COSBase base = getCOSObject().getDictionaryObject(COSName.f339LE);
        if (!(base instanceof COSArray) || ((COSArray) base).size() == 0) {
            COSArray array = new COSArray();
            array.add((COSBase) COSName.getPDFName(style));
            array.add((COSBase) COSName.getPDFName("None"));
            getCOSObject().setItem(COSName.f339LE, (COSBase) array);
            return;
        }
        ((COSArray) base).setName(0, style);
    }

    @Override // org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup
    public String getStartPointEndingStyle() {
        COSBase base = getCOSObject().getDictionaryObject(COSName.f339LE);
        if ((base instanceof COSArray) && ((COSArray) base).size() >= 2) {
            return ((COSArray) base).getName(0);
        }
        return "None";
    }

    @Override // org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup
    public void setEndPointEndingStyle(String style) {
        if (style == null) {
            style = "None";
        }
        COSBase base = getCOSObject().getDictionaryObject(COSName.f339LE);
        if (!(base instanceof COSArray) || ((COSArray) base).size() < 2) {
            COSArray array = new COSArray();
            array.add((COSBase) COSName.getPDFName("None"));
            array.add((COSBase) COSName.getPDFName(style));
            getCOSObject().setItem(COSName.f339LE, (COSBase) array);
            return;
        }
        ((COSArray) base).setName(1, style);
    }

    @Override // org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup
    public String getEndPointEndingStyle() {
        COSBase base = getCOSObject().getDictionaryObject(COSName.f339LE);
        if ((base instanceof COSArray) && ((COSArray) base).size() >= 2) {
            return ((COSArray) base).getName(1);
        }
        return "None";
    }

    @Override // org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup
    public void setInteriorColor(PDColor ic) {
        getCOSObject().setItem(COSName.f329IC, (COSBase) ic.toCOSArray());
    }

    @Override // org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup
    public PDColor getInteriorColor() {
        return getColor(COSName.f329IC);
    }

    public void setCaption(boolean cap) {
        getCOSObject().setBoolean(COSName.CAP, cap);
    }

    public boolean getCaption() {
        return getCOSObject().getBoolean(COSName.CAP, false);
    }

    @Override // org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup
    public void setBorderStyle(PDBorderStyleDictionary bs) {
        getCOSObject().setItem(COSName.f297BS, bs);
    }

    @Override // org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup
    public PDBorderStyleDictionary getBorderStyle() {
        COSBase bs = getCOSObject().getDictionaryObject(COSName.f297BS);
        if (bs instanceof COSDictionary) {
            return new PDBorderStyleDictionary((COSDictionary) bs);
        }
        return null;
    }

    public float getLeaderLineLength() {
        return getCOSObject().getFloat(COSName.f341LL, 0.0f);
    }

    public void setLeaderLineLength(float leaderLineLength) {
        getCOSObject().setFloat(COSName.f341LL, leaderLineLength);
    }

    public float getLeaderLineExtensionLength() {
        return getCOSObject().getFloat(COSName.LLE, 0.0f);
    }

    public void setLeaderLineExtensionLength(float leaderLineExtensionLength) {
        getCOSObject().setFloat(COSName.LLE, leaderLineExtensionLength);
    }

    public float getLeaderLineOffsetLength() {
        return getCOSObject().getFloat(COSName.LLO, 0.0f);
    }

    public void setLeaderLineOffsetLength(float leaderLineOffsetLength) {
        getCOSObject().setFloat(COSName.LLO, leaderLineOffsetLength);
    }

    public String getCaptionPositioning() {
        return getCOSObject().getNameAsString(COSName.f307CP);
    }

    public void setCaptionPositioning(String captionPositioning) {
        getCOSObject().setName(COSName.f307CP, captionPositioning);
    }

    public void setCaptionHorizontalOffset(float offset) {
        COSArray array = (COSArray) getCOSObject().getDictionaryObject(COSName.f306CO);
        if (array == null) {
            COSArray array2 = new COSArray();
            array2.setFloatArray(new float[]{offset, 0.0f});
            getCOSObject().setItem(COSName.f306CO, (COSBase) array2);
            return;
        }
        array.set(0, (COSBase) new COSFloat(offset));
    }

    public float getCaptionHorizontalOffset() {
        float retval = 0.0f;
        COSArray array = (COSArray) getCOSObject().getDictionaryObject(COSName.f306CO);
        if (array != null) {
            retval = array.toFloatArray()[0];
        }
        return retval;
    }

    public void setCaptionVerticalOffset(float offset) {
        COSArray array = (COSArray) getCOSObject().getDictionaryObject(COSName.f306CO);
        if (array == null) {
            COSArray array2 = new COSArray();
            array2.setFloatArray(new float[]{0.0f, offset});
            getCOSObject().setItem(COSName.f306CO, (COSBase) array2);
            return;
        }
        array.set(1, (COSBase) new COSFloat(offset));
    }

    public float getCaptionVerticalOffset() {
        float retval = 0.0f;
        COSArray array = (COSArray) getCOSObject().getDictionaryObject(COSName.f306CO);
        if (array != null) {
            retval = array.toFloatArray()[1];
        }
        return retval;
    }

    @Override // org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup
    public void setCustomAppearanceHandler(PDAppearanceHandler appearanceHandler) {
        this.customAppearanceHandler = appearanceHandler;
    }

    @Override // org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup, org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation
    public void constructAppearances() {
        constructAppearances(null);
    }

    @Override // org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup, org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation
    public void constructAppearances(PDDocument document) {
        if (this.customAppearanceHandler == null) {
            PDLineAppearanceHandler appearanceHandler = new PDLineAppearanceHandler(this, document);
            appearanceHandler.generateAppearanceStreams();
        } else {
            this.customAppearanceHandler.generateAppearanceStreams();
        }
    }
}
