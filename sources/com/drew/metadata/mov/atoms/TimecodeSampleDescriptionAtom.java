package com.drew.metadata.mov.atoms;

import com.drew.lang.SequentialReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.mov.media.QuickTimeTimecodeDirectory;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/TimecodeSampleDescriptionAtom.class */
public class TimecodeSampleDescriptionAtom extends SampleDescriptionAtom<TimecodeSampleDescription> {
    public TimecodeSampleDescriptionAtom(SequentialReader reader, Atom atom) throws IOException {
        super(reader, atom);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.drew.metadata.mov.atoms.SampleDescriptionAtom
    @NotNull
    public TimecodeSampleDescription getSampleDescription(SequentialReader reader) throws IOException {
        return new TimecodeSampleDescription(reader);
    }

    public void addMetadata(QuickTimeTimecodeDirectory directory) {
        if (this.sampleDescriptions.size() > 0) {
            TimecodeSampleDescription description = (TimecodeSampleDescription) this.sampleDescriptions.get(0);
            directory.setBoolean(1, (description.flags & 1) == 1);
            directory.setBoolean(2, (description.flags & 2) == 2);
            directory.setBoolean(3, (description.flags & 4) == 4);
            directory.setBoolean(4, (description.flags & 8) == 8);
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/TimecodeSampleDescriptionAtom$TimecodeSampleDescription.class */
    static class TimecodeSampleDescription extends SampleDescription {
        int flags;
        int timeScale;
        int frameDuration;
        int numberOfFrames;

        public TimecodeSampleDescription(SequentialReader reader) throws IOException {
            super(reader);
            reader.skip(4L);
            this.flags = reader.getInt32();
            this.timeScale = reader.getInt32();
            this.frameDuration = reader.getInt32();
            this.numberOfFrames = reader.getInt8();
            reader.skip(1L);
        }
    }
}
