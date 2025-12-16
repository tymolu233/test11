package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.PDResources;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/interactive/form/PDVariableText.class */
public abstract class PDVariableText extends PDTerminalField {
    public static final int QUADDING_LEFT = 0;
    public static final int QUADDING_CENTERED = 1;
    public static final int QUADDING_RIGHT = 2;

    PDVariableText(PDAcroForm acroForm) {
        super(acroForm);
    }

    PDVariableText(PDAcroForm acroForm, COSDictionary field, PDNonTerminalField parent) {
        super(acroForm, field, parent);
    }

    public String getDefaultAppearance() {
        COSBase base = getInheritableAttribute(COSName.f310DA);
        if (!(base instanceof COSString)) {
            return null;
        }
        COSString defaultAppearance = (COSString) base;
        return defaultAppearance.getString();
    }

    PDDefaultAppearanceString getDefaultAppearanceString() throws IOException {
        COSBase base = getInheritableAttribute(COSName.f310DA);
        COSString da = null;
        if (base instanceof COSString) {
            da = (COSString) base;
        }
        PDResources dr = getAcroForm().getDefaultResources();
        return new PDDefaultAppearanceString(da, dr);
    }

    public void setDefaultAppearance(String daValue) {
        getCOSObject().setString(COSName.f310DA, daValue);
    }

    public String getDefaultStyleString() {
        COSString defaultStyleString = (COSString) getCOSObject().getDictionaryObject(COSName.f316DS);
        return defaultStyleString.getString();
    }

    public void setDefaultStyleString(String defaultStyleString) {
        if (defaultStyleString != null) {
            getCOSObject().setItem(COSName.f316DS, (COSBase) new COSString(defaultStyleString));
        } else {
            getCOSObject().removeItem(COSName.f316DS);
        }
    }

    public int getQ() {
        int retval = 0;
        COSNumber number = (COSNumber) getInheritableAttribute(COSName.f357Q);
        if (number != null) {
            retval = number.intValue();
        }
        return retval;
    }

    public void setQ(int q) {
        getCOSObject().setInt(COSName.f357Q, q);
    }

    public String getRichTextValue() throws IOException {
        return getStringOrStream(getInheritableAttribute(COSName.f362RV));
    }

    public void setRichTextValue(String richTextValue) {
        if (richTextValue != null) {
            getCOSObject().setItem(COSName.f362RV, (COSBase) new COSString(richTextValue));
        } else {
            getCOSObject().removeItem(COSName.f362RV);
        }
    }

    protected final String getStringOrStream(COSBase base) {
        if (base == null) {
            return "";
        }
        if (base instanceof COSString) {
            return ((COSString) base).getString();
        }
        if (base instanceof COSStream) {
            return ((COSStream) base).toTextString();
        }
        return "";
    }
}
