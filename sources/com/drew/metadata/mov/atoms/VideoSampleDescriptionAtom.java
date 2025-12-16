package com.drew.metadata.mov.atoms;

import com.drew.lang.SequentialReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.mov.QuickTimeDictionary;
import com.drew.metadata.mov.media.QuickTimeVideoDirectory;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/VideoSampleDescriptionAtom.class */
public class VideoSampleDescriptionAtom extends SampleDescriptionAtom<VideoSampleDescription> {
    public VideoSampleDescriptionAtom(SequentialReader reader, Atom atom) throws IOException {
        super(reader, atom);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.drew.metadata.mov.atoms.SampleDescriptionAtom
    @NotNull
    public VideoSampleDescription getSampleDescription(SequentialReader reader) throws IOException {
        return new VideoSampleDescription(reader);
    }

    public void addMetadata(QuickTimeVideoDirectory directory) {
        if (this.sampleDescriptions.size() == 0) {
            return;
        }
        VideoSampleDescription sampleDescription = (VideoSampleDescription) this.sampleDescriptions.get(0);
        QuickTimeDictionary.setLookup(1, sampleDescription.vendor, directory);
        QuickTimeDictionary.setLookup(10, sampleDescription.dataFormat, directory);
        directory.setLong(2, sampleDescription.temporalQuality);
        directory.setLong(3, sampleDescription.spatialQuality);
        directory.setInt(4, sampleDescription.width);
        directory.setInt(5, sampleDescription.height);
        String compressorName = sampleDescription.compressorName.trim();
        if (!compressorName.isEmpty()) {
            directory.setString(8, compressorName);
        }
        directory.setInt(9, sampleDescription.depth);
        directory.setInt(13, sampleDescription.colorTableID);
        double horizontalInteger = (sampleDescription.horizontalResolution & (-65536)) >> 16;
        double horizontalFraction = (sampleDescription.horizontalResolution & 65535) / Math.pow(2.0d, 4.0d);
        directory.setDouble(6, horizontalInteger + horizontalFraction);
        double verticalInteger = (sampleDescription.verticalResolution & (-65536)) >> 16;
        double verticalFraction = (sampleDescription.verticalResolution & 65535) / Math.pow(2.0d, 4.0d);
        directory.setDouble(7, verticalInteger + verticalFraction);
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/VideoSampleDescriptionAtom$VideoSampleDescription.class */
    static class VideoSampleDescription extends SampleDescription {
        int version;
        int revisionLevel;
        String vendor;
        long temporalQuality;
        long spatialQuality;
        int width;
        int height;
        long horizontalResolution;
        long verticalResolution;
        long dataSize;
        int frameCount;
        String compressorName;
        int depth;
        int colorTableID;

        public VideoSampleDescription(SequentialReader reader) throws IOException {
            super(reader);
            this.version = reader.getUInt16();
            this.revisionLevel = reader.getUInt16();
            this.vendor = reader.getString(4);
            this.temporalQuality = reader.getUInt32();
            this.spatialQuality = reader.getUInt32();
            this.width = reader.getUInt16();
            this.height = reader.getUInt16();
            this.horizontalResolution = reader.getUInt32();
            this.verticalResolution = reader.getUInt32();
            this.dataSize = reader.getUInt32();
            this.frameCount = reader.getUInt16();
            this.compressorName = reader.getString(32);
            this.depth = reader.getUInt16();
            this.colorTableID = reader.getInt16();
        }
    }
}
