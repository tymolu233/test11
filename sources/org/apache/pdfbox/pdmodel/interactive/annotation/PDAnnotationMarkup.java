package org.apache.pdfbox.pdmodel.interactive.annotation;

import java.io.IOException;
import java.util.Calendar;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.StandardStructureTypes;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDCaretAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDFileAttachmentAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDFreeTextAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDInkAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDPolygonAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDPolylineAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDSoundAppearanceHandler;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/interactive/annotation/PDAnnotationMarkup.class */
public class PDAnnotationMarkup extends PDAnnotation {
    private PDAppearanceHandler customAppearanceHandler;
    public static final String SUB_TYPE_FREETEXT = "FreeText";
    public static final String SUB_TYPE_POLYGON = "Polygon";
    public static final String SUB_TYPE_POLYLINE = "PolyLine";
    public static final String SUB_TYPE_CARET = "Caret";
    public static final String SUB_TYPE_INK = "Ink";
    public static final String SUB_TYPE_SOUND = "Sound";
    public static final String IT_FREE_TEXT = "FreeText";
    public static final String IT_FREE_TEXT_CALLOUT = "FreeTextCallout";
    public static final String IT_FREE_TEXT_TYPE_WRITER = "FreeTextTypeWriter";
    public static final String RT_REPLY = "R";
    public static final String RT_GROUP = "Group";

    public PDAnnotationMarkup() {
    }

    public PDAnnotationMarkup(COSDictionary dict) {
        super(dict);
    }

    public String getTitlePopup() {
        return getCOSObject().getString(COSName.f372T);
    }

    public void setTitlePopup(String t) {
        getCOSObject().setString(COSName.f372T, t);
    }

    public PDAnnotationPopup getPopup() {
        COSDictionary popup = (COSDictionary) getCOSObject().getDictionaryObject(PDAnnotationPopup.SUB_TYPE);
        if (popup != null) {
            return new PDAnnotationPopup(popup);
        }
        return null;
    }

    public void setPopup(PDAnnotationPopup popup) {
        getCOSObject().setItem(PDAnnotationPopup.SUB_TYPE, popup);
    }

    public float getConstantOpacity() {
        return getCOSObject().getFloat(COSName.f301CA, 1.0f);
    }

    public void setConstantOpacity(float ca) {
        getCOSObject().setFloat(COSName.f301CA, ca);
    }

    public String getRichContents() {
        COSBase base = getCOSObject().getDictionaryObject(COSName.f359RC);
        if (base instanceof COSString) {
            return ((COSString) base).getString();
        }
        if (base instanceof COSStream) {
            return ((COSStream) base).toTextString();
        }
        return null;
    }

    public void setRichContents(String rc) {
        getCOSObject().setItem(COSName.f359RC, (COSBase) new COSString(rc));
    }

    public Calendar getCreationDate() throws IOException {
        return getCOSObject().getDate(COSName.CREATION_DATE);
    }

    public void setCreationDate(Calendar creationDate) {
        getCOSObject().setDate(COSName.CREATION_DATE, creationDate);
    }

    public PDAnnotation getInReplyTo() throws IOException {
        COSBase base = getCOSObject().getDictionaryObject("IRT");
        if (base instanceof COSDictionary) {
            return PDAnnotation.createAnnotation(base);
        }
        return null;
    }

    public void setInReplyTo(PDAnnotation irt) {
        getCOSObject().setItem("IRT", irt);
    }

    public String getSubject() {
        return getCOSObject().getString(COSName.SUBJ);
    }

    public void setSubject(String subj) {
        getCOSObject().setString(COSName.SUBJ, subj);
    }

    public String getReplyType() {
        return getCOSObject().getNameAsString(StandardStructureTypes.f443RT, "R");
    }

    public void setReplyType(String rt) {
        getCOSObject().setName(StandardStructureTypes.f443RT, rt);
    }

    public String getIntent() {
        return getCOSObject().getNameAsString(COSName.f333IT);
    }

    public void setIntent(String it) {
        getCOSObject().setName(COSName.f333IT, it);
    }

    public PDExternalDataDictionary getExternalData() {
        COSBase exData = getCOSObject().getDictionaryObject("ExData");
        if (exData instanceof COSDictionary) {
            return new PDExternalDataDictionary((COSDictionary) exData);
        }
        return null;
    }

    public void setExternalData(PDExternalDataDictionary externalData) {
        getCOSObject().setItem("ExData", externalData);
    }

    public void setBorderStyle(PDBorderStyleDictionary bs) {
        getCOSObject().setItem(COSName.f297BS, bs);
    }

    public PDBorderStyleDictionary getBorderStyle() {
        COSBase bs = getCOSObject().getDictionaryObject(COSName.f297BS);
        if (bs instanceof COSDictionary) {
            return new PDBorderStyleDictionary((COSDictionary) bs);
        }
        return null;
    }

    public final void setLineEndingStyle(String style) {
        getCOSObject().setName(COSName.f339LE, style);
    }

    public String getLineEndingStyle() {
        return getCOSObject().getNameAsString(COSName.f339LE, "None");
    }

    public void setInteriorColor(PDColor ic) {
        getCOSObject().setItem(COSName.f329IC, (COSBase) ic.toCOSArray());
    }

    public PDColor getInteriorColor() {
        return getColor(COSName.f329IC);
    }

    public void setBorderEffect(PDBorderEffectDictionary be) {
        getCOSObject().setItem(COSName.f294BE, be);
    }

    public PDBorderEffectDictionary getBorderEffect() {
        COSDictionary be = (COSDictionary) getCOSObject().getDictionaryObject(COSName.f294BE);
        if (be != null) {
            return new PDBorderEffectDictionary(be);
        }
        return null;
    }

    public void setInkList(float[][] inkList) {
        if (inkList == null) {
            getCOSObject().removeItem(COSName.INKLIST);
            return;
        }
        COSArray array = new COSArray();
        for (float[] path : inkList) {
            COSArray innerArray = new COSArray();
            innerArray.setFloatArray(path);
            array.add((COSBase) innerArray);
        }
        getCOSObject().setItem(COSName.INKLIST, (COSBase) array);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [float[], float[][]] */
    public float[][] getInkList() {
        COSBase base = getCOSObject().getDictionaryObject(COSName.INKLIST);
        if (base instanceof COSArray) {
            COSArray array = (COSArray) base;
            ?? r0 = new float[array.size()];
            for (int i = 0; i < array.size(); i++) {
                COSBase base2 = array.getObject(i);
                if (base2 instanceof COSArray) {
                    r0[i] = ((COSArray) base2).toFloatArray();
                } else {
                    r0[i] = new float[0];
                }
            }
            return r0;
        }
        return new float[0][0];
    }

    public String getDefaultAppearance() {
        return getCOSObject().getString(COSName.f310DA);
    }

    public void setDefaultAppearance(String daValue) {
        getCOSObject().setString(COSName.f310DA, daValue);
    }

    public String getDefaultStyleString() {
        return getCOSObject().getString(COSName.f316DS);
    }

    public void setDefaultStyleString(String defaultStyleString) {
        getCOSObject().setString(COSName.f316DS, defaultStyleString);
    }

    public int getQ() {
        return getCOSObject().getInt(COSName.f357Q, 0);
    }

    public void setQ(int q) {
        getCOSObject().setInt(COSName.f357Q, q);
    }

    public void setRectDifference(PDRectangle rd) {
        getCOSObject().setItem(COSName.f360RD, rd);
    }

    public PDRectangle getRectDifference() {
        COSBase base = getCOSObject().getDictionaryObject(COSName.f360RD);
        if (base instanceof COSArray) {
            return new PDRectangle((COSArray) base);
        }
        return null;
    }

    public void setRectDifferences(float difference) {
        setRectDifferences(difference, difference, difference, difference);
    }

    public void setRectDifferences(float differenceLeft, float differenceTop, float differenceRight, float differenceBottom) {
        COSArray margins = new COSArray();
        margins.add((COSBase) new COSFloat(differenceLeft));
        margins.add((COSBase) new COSFloat(differenceTop));
        margins.add((COSBase) new COSFloat(differenceRight));
        margins.add((COSBase) new COSFloat(differenceBottom));
        getCOSObject().setItem(COSName.f360RD, (COSBase) margins);
    }

    public float[] getRectDifferences() {
        COSBase margin = getCOSObject().getItem(COSName.f360RD);
        if (margin instanceof COSArray) {
            return ((COSArray) margin).toFloatArray();
        }
        return new float[0];
    }

    public final void setCallout(float[] callout) {
        COSArray newCallout = new COSArray();
        newCallout.setFloatArray(callout);
        getCOSObject().setItem(COSName.f305CL, (COSBase) newCallout);
    }

    public float[] getCallout() {
        COSBase base = getCOSObject().getDictionaryObject(COSName.f305CL);
        if (base instanceof COSArray) {
            return ((COSArray) base).toFloatArray();
        }
        return null;
    }

    public void setStartPointEndingStyle(String style) {
        String actualStyle = style == null ? "None" : style;
        COSBase base = getCOSObject().getDictionaryObject(COSName.f339LE);
        if (!(base instanceof COSArray) || ((COSArray) base).size() == 0) {
            COSArray array = new COSArray();
            array.add((COSBase) COSName.getPDFName(actualStyle));
            array.add((COSBase) COSName.getPDFName("None"));
            getCOSObject().setItem(COSName.f339LE, (COSBase) array);
            return;
        }
        ((COSArray) base).setName(0, actualStyle);
    }

    public String getStartPointEndingStyle() {
        COSBase base = getCOSObject().getDictionaryObject(COSName.f339LE);
        if ((base instanceof COSArray) && ((COSArray) base).size() >= 2) {
            return ((COSArray) base).getName(0, "None");
        }
        return "None";
    }

    public void setEndPointEndingStyle(String style) {
        String actualStyle = style == null ? "None" : style;
        COSBase base = getCOSObject().getDictionaryObject(COSName.f339LE);
        if (!(base instanceof COSArray) || ((COSArray) base).size() < 2) {
            COSArray array = new COSArray();
            array.add((COSBase) COSName.getPDFName("None"));
            array.add((COSBase) COSName.getPDFName(actualStyle));
            getCOSObject().setItem(COSName.f339LE, (COSBase) array);
            return;
        }
        ((COSArray) base).setName(1, actualStyle);
    }

    public String getEndPointEndingStyle() {
        COSBase base = getCOSObject().getDictionaryObject(COSName.f339LE);
        if ((base instanceof COSArray) && ((COSArray) base).size() >= 2) {
            return ((COSArray) base).getName(1, "None");
        }
        return "None";
    }

    public float[] getVertices() {
        COSBase base = getCOSObject().getDictionaryObject(COSName.VERTICES);
        if (base instanceof COSArray) {
            return ((COSArray) base).toFloatArray();
        }
        return null;
    }

    public void setVertices(float[] points) {
        COSArray ar = new COSArray();
        ar.setFloatArray(points);
        getCOSObject().setItem(COSName.VERTICES, (COSBase) ar);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [float[], float[][]] */
    public float[][] getPath() {
        COSBase base = getCOSObject().getDictionaryObject(COSName.PATH);
        if (base instanceof COSArray) {
            COSArray array = (COSArray) base;
            ?? r0 = new float[array.size()];
            for (int i = 0; i < array.size(); i++) {
                COSBase base2 = array.getObject(i);
                if (base2 instanceof COSArray) {
                    r0[i] = ((COSArray) base2).toFloatArray();
                } else {
                    r0[i] = new float[0];
                }
            }
            return r0;
        }
        return (float[][]) null;
    }

    public void setCustomAppearanceHandler(PDAppearanceHandler appearanceHandler) {
        this.customAppearanceHandler = appearanceHandler;
    }

    @Override // org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation
    public void constructAppearances() {
        constructAppearances(null);
    }

    @Override // org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation
    public void constructAppearances(PDDocument document) {
        if (this.customAppearanceHandler == null) {
            PDAppearanceHandler appearanceHandler = null;
            if ("Caret".equals(getSubtype())) {
                appearanceHandler = new PDCaretAppearanceHandler(this, document);
            } else if ("FreeText".equals(getSubtype())) {
                appearanceHandler = new PDFreeTextAppearanceHandler(this, document);
            } else if ("Ink".equals(getSubtype())) {
                appearanceHandler = new PDInkAppearanceHandler(this, document);
            } else if ("Polygon".equals(getSubtype())) {
                appearanceHandler = new PDPolygonAppearanceHandler(this, document);
            } else if (SUB_TYPE_POLYLINE.equals(getSubtype())) {
                appearanceHandler = new PDPolylineAppearanceHandler(this, document);
            } else if ("Sound".equals(getSubtype())) {
                appearanceHandler = new PDSoundAppearanceHandler(this, document);
            } else if ("FileAttachment".equals(getSubtype())) {
                appearanceHandler = new PDFileAttachmentAppearanceHandler(this, document);
            }
            if (appearanceHandler != null) {
                appearanceHandler.generateAppearanceStreams();
                return;
            }
            return;
        }
        this.customAppearanceHandler.generateAppearanceStreams();
    }
}
