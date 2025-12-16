package org.apache.pdfbox.pdmodel.interactive.action;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.filespecification.PDFileSpecification;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/interactive/action/PDActionThread.class */
public class PDActionThread extends PDAction {
    public static final String SUB_TYPE = "Thread";

    public PDActionThread() {
        setSubType(SUB_TYPE);
    }

    public PDActionThread(COSDictionary a) {
        super(a);
    }

    public COSBase getD() {
        return this.action.getDictionaryObject(COSName.f309D);
    }

    public void setD(COSBase d) {
        this.action.setItem(COSName.f309D, d);
    }

    public PDFileSpecification getFile() throws IOException {
        return PDFileSpecification.createFS(this.action.getDictionaryObject(COSName.f321F));
    }

    public void setFile(PDFileSpecification fs) {
        this.action.setItem(COSName.f321F, fs);
    }

    public COSBase getB() {
        return this.action.getDictionaryObject(COSName.f292B);
    }

    public void setB(COSBase b) {
        this.action.setItem(COSName.f292B, b);
    }
}
