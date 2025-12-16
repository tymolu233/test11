package com.drew.metadata.photoshop;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/photoshop/Knot.class */
public class Knot {
    private final double[] _points = new double[6];
    private final String _type;

    public Knot(String type) {
        this._type = type;
    }

    public void setPoint(int index, double point) {
        this._points[index] = point;
    }

    public double getPoint(int index) {
        return this._points[index];
    }

    public String getType() {
        return this._type;
    }
}
