package com.drew.metadata.mov.atoms;

import com.drew.lang.SequentialReader;
import com.drew.metadata.mov.QuickTimeDirectory;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/TrackHeaderAtom.class */
public class TrackHeaderAtom extends FullAtom {
    int[] matrix;
    long width;
    long height;

    public TrackHeaderAtom(SequentialReader reader, Atom atom) throws IOException {
        super(reader, atom);
        this.matrix = new int[9];
        if (this.version == 1) {
            reader.skip(48L);
        } else {
            reader.skip(36L);
        }
        for (int i = 0; i < 9; i++) {
            this.matrix[i] = reader.getInt32();
        }
        this.width = reader.getInt32();
        this.height = reader.getInt32();
    }

    public void addMetadata(QuickTimeDirectory directory) {
        if (this.width != 0 && this.height != 0 && directory.getDoubleObject(512) == null) {
            double x = this.matrix[1] + this.matrix[4];
            double y = this.matrix[0] + this.matrix[3];
            double theta = Math.atan2(y, x);
            double degree = Math.toDegrees(theta) - 45.0d;
            directory.setDouble(270, degree);
        }
    }
}
