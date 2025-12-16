package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/interactive/annotation/PDAppearanceDictionary.class */
public class PDAppearanceDictionary implements COSObjectable {
    private final COSDictionary dictionary;

    public PDAppearanceDictionary() {
        this.dictionary = new COSDictionary();
        this.dictionary.setItem(COSName.f346N, (COSBase) new COSDictionary());
    }

    public PDAppearanceDictionary(COSDictionary dictionary) {
        this.dictionary = dictionary;
    }

    @Override // org.apache.pdfbox.pdmodel.common.COSObjectable
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }

    public PDAppearanceEntry getNormalAppearance() {
        COSBase entry = this.dictionary.getDictionaryObject(COSName.f346N);
        if (entry instanceof COSDictionary) {
            return new PDAppearanceEntry(entry);
        }
        return null;
    }

    public void setNormalAppearance(PDAppearanceEntry entry) {
        this.dictionary.setItem(COSName.f346N, entry);
    }

    public void setNormalAppearance(PDAppearanceStream ap) {
        this.dictionary.setItem(COSName.f346N, ap);
    }

    public PDAppearanceEntry getRolloverAppearance() {
        COSBase entry = this.dictionary.getDictionaryObject(COSName.f358R);
        if (entry instanceof COSDictionary) {
            return new PDAppearanceEntry(entry);
        }
        return getNormalAppearance();
    }

    public void setRolloverAppearance(PDAppearanceEntry entry) {
        this.dictionary.setItem(COSName.f358R, entry);
    }

    public void setRolloverAppearance(PDAppearanceStream ap) {
        this.dictionary.setItem(COSName.f358R, ap);
    }

    public PDAppearanceEntry getDownAppearance() {
        COSBase entry = this.dictionary.getDictionaryObject(COSName.f309D);
        if (entry instanceof COSDictionary) {
            return new PDAppearanceEntry(entry);
        }
        return getNormalAppearance();
    }

    public void setDownAppearance(PDAppearanceEntry entry) {
        this.dictionary.setItem(COSName.f309D, entry);
    }

    public void setDownAppearance(PDAppearanceStream ap) {
        this.dictionary.setItem(COSName.f309D, ap);
    }
}
