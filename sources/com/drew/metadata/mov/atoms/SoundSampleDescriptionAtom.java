package com.drew.metadata.mov.atoms;

import com.drew.lang.SequentialReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.mov.QuickTimeDictionary;
import com.drew.metadata.mov.media.QuickTimeSoundDirectory;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/SoundSampleDescriptionAtom.class */
public class SoundSampleDescriptionAtom extends SampleDescriptionAtom<SoundSampleDescription> {
    public SoundSampleDescriptionAtom(SequentialReader reader, Atom atom) throws IOException {
        super(reader, atom);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.drew.metadata.mov.atoms.SampleDescriptionAtom
    @NotNull
    public SoundSampleDescription getSampleDescription(SequentialReader reader) throws IOException {
        return new SoundSampleDescription(reader);
    }

    public void addMetadata(QuickTimeSoundDirectory directory) {
        if (this.sampleDescriptions.size() > 0) {
            SoundSampleDescription description = (SoundSampleDescription) this.sampleDescriptions.get(0);
            QuickTimeDictionary.setLookup(769, description.dataFormat, directory);
            directory.setInt(770, description.numberOfChannels);
            directory.setInt(771, description.sampleSize);
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/SoundSampleDescriptionAtom$SoundSampleDescription.class */
    static class SoundSampleDescription extends SampleDescription {
        int version;
        int revisionLevel;
        int vendor;
        int numberOfChannels;
        int sampleSize;
        int compressionID;
        int packetSize;
        long sampleRate;

        public SoundSampleDescription(SequentialReader reader) throws IOException {
            super(reader);
            this.version = reader.getUInt16();
            this.revisionLevel = reader.getUInt16();
            this.vendor = reader.getInt32();
            this.numberOfChannels = reader.getUInt16();
            this.sampleSize = reader.getUInt16();
            this.compressionID = reader.getUInt16();
            this.packetSize = reader.getUInt16();
            this.sampleRate = reader.getUInt32();
        }
    }
}
