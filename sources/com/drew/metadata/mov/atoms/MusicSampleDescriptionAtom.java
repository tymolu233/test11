package com.drew.metadata.mov.atoms;

import com.drew.lang.SequentialReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.mov.media.QuickTimeMusicDirectory;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/MusicSampleDescriptionAtom.class */
public class MusicSampleDescriptionAtom extends SampleDescriptionAtom<MusicSampleDescription> {
    public MusicSampleDescriptionAtom(SequentialReader reader, Atom atom) throws IOException {
        super(reader, atom);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.drew.metadata.mov.atoms.SampleDescriptionAtom
    @NotNull
    public MusicSampleDescription getSampleDescription(SequentialReader reader) throws IOException {
        return new MusicSampleDescription(reader);
    }

    public void addMetadata(QuickTimeMusicDirectory directory) {
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/MusicSampleDescriptionAtom$MusicSampleDescription.class */
    static class MusicSampleDescription extends SampleDescription {
        long flags;

        public MusicSampleDescription(SequentialReader reader) throws IOException {
            super(reader);
            this.flags = reader.getUInt32();
        }
    }
}
