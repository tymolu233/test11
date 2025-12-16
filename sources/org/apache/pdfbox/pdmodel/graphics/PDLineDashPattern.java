package org.apache.pdfbox.pdmodel.graphics;

import java.util.Arrays;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/graphics/PDLineDashPattern.class */
public final class PDLineDashPattern implements COSObjectable {
    private final int phase;
    private final float[] array;

    public PDLineDashPattern() {
        this.array = new float[0];
        this.phase = 0;
    }

    public PDLineDashPattern(COSArray array, int phase) {
        this.array = array.toFloatArray();
        if (phase < 0) {
            float sum2 = 0.0f;
            for (float f : this.array) {
                sum2 += f;
            }
            float sum22 = sum2 * 2.0f;
            if (sum22 > 0.0f) {
                phase = (int) (phase + (((float) (-phase)) < sum22 ? sum22 : (Math.floor((-phase) / sum22) + 1.0d) * sum22));
            } else {
                phase = 0;
            }
        }
        this.phase = phase;
    }

    @Override // org.apache.pdfbox.pdmodel.common.COSObjectable
    public COSBase getCOSObject() {
        COSArray cos = new COSArray();
        COSArray patternArray = new COSArray();
        patternArray.setFloatArray(this.array);
        cos.add((COSBase) patternArray);
        cos.add(COSInteger.get(this.phase));
        return cos;
    }

    public int getPhase() {
        return this.phase;
    }

    public float[] getDashArray() {
        return (float[]) this.array.clone();
    }

    public String toString() {
        return "PDLineDashPattern{array=" + Arrays.toString(this.array) + ", phase=" + this.phase + "}";
    }
}
