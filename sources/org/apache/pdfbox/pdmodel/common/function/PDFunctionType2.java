package org.apache.pdfbox.pdmodel.common.function;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/common/function/PDFunctionType2.class */
public class PDFunctionType2 extends PDFunction {

    /* renamed from: c0 */
    private final COSArray f414c0;

    /* renamed from: c1 */
    private final COSArray f415c1;
    private final float exponent;

    public PDFunctionType2(COSBase function) {
        super(function);
        COSArray cosArray0 = getCOSObject().getCOSArray(COSName.f299C0);
        if (cosArray0 != null) {
            this.f414c0 = cosArray0;
        } else {
            this.f414c0 = new COSArray();
        }
        if (this.f414c0.size() == 0) {
            this.f414c0.add((COSBase) new COSFloat(0.0f));
        }
        COSArray cosArray1 = getCOSObject().getCOSArray(COSName.f300C1);
        if (cosArray1 != null) {
            this.f415c1 = cosArray1;
        } else {
            this.f415c1 = new COSArray();
        }
        if (this.f415c1.size() == 0) {
            this.f415c1.add((COSBase) new COSFloat(1.0f));
        }
        this.exponent = getCOSObject().getFloat(COSName.f346N);
    }

    @Override // org.apache.pdfbox.pdmodel.common.function.PDFunction
    public int getFunctionType() {
        return 2;
    }

    @Override // org.apache.pdfbox.pdmodel.common.function.PDFunction
    public float[] eval(float[] input) throws IOException {
        float xToN = (float) Math.pow(input[0], this.exponent);
        float[] result = new float[Math.min(this.f414c0.size(), this.f415c1.size())];
        for (int j = 0; j < result.length; j++) {
            float c0j = ((COSNumber) this.f414c0.get(j)).floatValue();
            float c1j = ((COSNumber) this.f415c1.get(j)).floatValue();
            result[j] = c0j + (xToN * (c1j - c0j));
        }
        return clipToRange(result);
    }

    public COSArray getC0() {
        return this.f414c0;
    }

    public COSArray getC1() {
        return this.f415c1;
    }

    public float getN() {
        return this.exponent;
    }

    @Override // org.apache.pdfbox.pdmodel.common.function.PDFunction
    public String toString() {
        return "FunctionType2{C0: " + getC0() + " C1: " + getC1() + " N: " + getN() + "}";
    }
}
