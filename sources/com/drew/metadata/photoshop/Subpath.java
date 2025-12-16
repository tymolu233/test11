package com.drew.metadata.photoshop;

import java.util.ArrayList;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/photoshop/Subpath.class */
public class Subpath {
    private final ArrayList<Knot> _knots;
    private final String _type;

    public Subpath() {
        this("");
    }

    public Subpath(String type) {
        this._knots = new ArrayList<>();
        this._type = type;
    }

    public void add(Knot knot) {
        this._knots.add(knot);
    }

    public int size() {
        return this._knots.size();
    }

    public Iterable<Knot> getKnots() {
        return this._knots;
    }

    public String getType() {
        return this._type;
    }
}
