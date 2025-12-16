package com.drew.metadata.mov.atoms;

import com.drew.lang.SequentialReader;
import com.drew.metadata.mov.QuickTimeContext;
import com.drew.metadata.mov.media.QuickTimeVideoDirectory;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/TimeToSampleAtom.class */
public class TimeToSampleAtom extends FullAtom {
    private final ArrayList<Entry> entries;

    public TimeToSampleAtom(SequentialReader reader, Atom atom) throws IOException {
        super(reader, atom);
        long numberOfEntries = reader.getUInt32();
        if (numberOfEntries < 2147483647L) {
            this.entries = new ArrayList<>((int) numberOfEntries);
            for (int i = 0; i < numberOfEntries; i++) {
                this.entries.add(new Entry(reader));
            }
            return;
        }
        this.entries = new ArrayList<>();
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/TimeToSampleAtom$Entry.class */
    static class Entry {
        long sampleCount;
        long sampleDuration;

        public Entry(SequentialReader reader) throws IOException {
            this.sampleCount = reader.getUInt32();
            this.sampleDuration = reader.getUInt32();
        }
    }

    public void addMetadata(QuickTimeVideoDirectory directory, QuickTimeContext context) {
        if (context.timeScale != null && this.entries.size() > 0) {
            float frameRate = context.timeScale.longValue() / this.entries.get(0).sampleDuration;
            directory.setFloat(14, frameRate);
        }
    }
}
