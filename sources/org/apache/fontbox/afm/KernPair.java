package org.apache.fontbox.afm;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/fontbox-2.0.30.jar:org/apache/fontbox/afm/KernPair.class */
public class KernPair {
    private String firstKernCharacter;
    private String secondKernCharacter;

    /* renamed from: x */
    private float f265x;

    /* renamed from: y */
    private float f266y;

    public String getFirstKernCharacter() {
        return this.firstKernCharacter;
    }

    public void setFirstKernCharacter(String firstKernCharacterValue) {
        this.firstKernCharacter = firstKernCharacterValue;
    }

    public String getSecondKernCharacter() {
        return this.secondKernCharacter;
    }

    public void setSecondKernCharacter(String secondKernCharacterValue) {
        this.secondKernCharacter = secondKernCharacterValue;
    }

    public float getX() {
        return this.f265x;
    }

    public void setX(float xValue) {
        this.f265x = xValue;
    }

    public float getY() {
        return this.f266y;
    }

    public void setY(float yValue) {
        this.f266y = yValue;
    }
}
