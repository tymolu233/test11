package org.apache.pdfbox.pdmodel.interactive.pagenavigation;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDDictionaryWrapper;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/interactive/pagenavigation/PDTransition.class */
public final class PDTransition extends PDDictionaryWrapper {
    public PDTransition() {
        this(PDTransitionStyle.R);
    }

    public PDTransition(PDTransitionStyle style) {
        getCOSObject().setName(COSName.TYPE, COSName.TRANS.getName());
        getCOSObject().setName(COSName.f363S, style.name());
    }

    public PDTransition(COSDictionary dictionary) {
        super(dictionary);
    }

    public String getStyle() {
        return getCOSObject().getNameAsString(COSName.f363S, PDTransitionStyle.R.name());
    }

    public String getDimension() {
        return getCOSObject().getNameAsString(COSName.f313DM, PDTransitionDimension.H.name());
    }

    public void setDimension(PDTransitionDimension dimension) {
        getCOSObject().setName(COSName.f313DM, dimension.name());
    }

    public String getMotion() {
        return getCOSObject().getNameAsString(COSName.f343M, PDTransitionMotion.I.name());
    }

    public void setMotion(PDTransitionMotion motion) {
        getCOSObject().setName(COSName.f343M, motion.name());
    }

    public COSBase getDirection() {
        COSBase item = getCOSObject().getItem(COSName.f311DI);
        if (item == null) {
            return COSInteger.ZERO;
        }
        return item;
    }

    public void setDirection(PDTransitionDirection direction) {
        getCOSObject().setItem(COSName.f311DI, direction.getCOSBase());
    }

    public float getDuration() {
        return getCOSObject().getFloat(COSName.f309D, 1.0f);
    }

    public void setDuration(float duration) {
        getCOSObject().setItem(COSName.f309D, (COSBase) new COSFloat(duration));
    }

    public float getFlyScale() {
        return getCOSObject().getFloat(COSName.f367SS, 1.0f);
    }

    public void setFlyScale(float scale) {
        getCOSObject().setItem(COSName.f367SS, (COSBase) new COSFloat(scale));
    }

    public boolean isFlyAreaOpaque() {
        return getCOSObject().getBoolean(COSName.f292B, false);
    }

    public void setFlyAreaOpaque(boolean opaque) {
        getCOSObject().setItem(COSName.f292B, (COSBase) COSBoolean.getBoolean(opaque));
    }
}
