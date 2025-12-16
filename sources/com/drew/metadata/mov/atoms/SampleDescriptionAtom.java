package com.drew.metadata.mov.atoms;

import com.drew.lang.SequentialReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.mov.atoms.SampleDescription;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/SampleDescriptionAtom.class */
public abstract class SampleDescriptionAtom<T extends SampleDescription> extends FullAtom {
    protected long numberOfEntries;
    protected ArrayList<T> sampleDescriptions;

    @NotNull
    abstract T getSampleDescription(SequentialReader sequentialReader) throws IOException;

    public SampleDescriptionAtom(SequentialReader sequentialReader, Atom atom) throws IOException {
        super(sequentialReader, atom);
        this.numberOfEntries = sequentialReader.getUInt32();
        if (this.numberOfEntries <= 2147483647L) {
            this.sampleDescriptions = new ArrayList<>((int) this.numberOfEntries);
            long j = 0;
            while (true) {
                long j2 = j;
                if (j2 < this.numberOfEntries) {
                    this.sampleDescriptions.add(getSampleDescription(sequentialReader));
                    j = j2 + 1;
                } else {
                    return;
                }
            }
        } else {
            this.numberOfEntries = 0L;
            this.sampleDescriptions = new ArrayList<>();
        }
    }
}
