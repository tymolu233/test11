package org.apache.pdfbox.util;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/util/Vector.class */
public final class Vector {

    /* renamed from: x */
    private final float f465x;

    /* renamed from: y */
    private final float f466y;

    public Vector(float x, float y) {
        this.f465x = x;
        this.f466y = y;
    }

    public float getX() {
        return this.f465x;
    }

    public float getY() {
        return this.f466y;
    }

    public Vector scale(float sxy) {
        return new Vector(this.f465x * sxy, this.f466y * sxy);
    }

    public String toString() {
        return "(" + this.f465x + ", " + this.f466y + ")";
    }
}
