package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/interactive/action/PDActionHide.class */
public class PDActionHide extends PDAction {
    public static final String SUB_TYPE = "Hide";

    public PDActionHide() {
        setSubType(SUB_TYPE);
    }

    public PDActionHide(COSDictionary a) {
        super(a);
    }

    public COSBase getT() {
        return this.action.getDictionaryObject(COSName.f372T);
    }

    public void setT(COSBase t) {
        this.action.setItem(COSName.f372T, t);
    }

    public boolean getH() {
        return this.action.getBoolean(COSName.f327H, true);
    }

    public void setH(boolean h) {
        this.action.setItem(COSName.f327H, (COSBase) COSBoolean.getBoolean(h));
    }
}
