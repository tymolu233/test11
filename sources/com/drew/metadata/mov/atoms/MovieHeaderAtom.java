package com.drew.metadata.mov.atoms;

import com.drew.lang.DateUtil;
import com.drew.lang.Rational;
import com.drew.lang.SequentialReader;
import com.drew.metadata.mov.QuickTimeDirectory;
import java.io.IOException;
import org.springframework.asm.Opcodes;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/MovieHeaderAtom.class */
public class MovieHeaderAtom extends FullAtom {
    private long creationTime;
    private long modificationTime;
    private long timescale;
    private long duration;
    private int preferredRate;
    private int preferredVolume;
    private int[] matrixStructure;
    private long previewTime;
    private long previewDuration;
    private long posterTime;
    private long selectionTime;
    private long selectionDuration;
    private long currentTime;
    private long nextTrackID;

    public MovieHeaderAtom(SequentialReader reader, Atom atom) throws IOException {
        super(reader, atom);
        this.creationTime = reader.getUInt32();
        this.modificationTime = reader.getUInt32();
        this.timescale = reader.getUInt32();
        this.duration = reader.getUInt32();
        this.preferredRate = reader.getInt32();
        this.preferredVolume = reader.getInt16();
        reader.skip(10L);
        this.matrixStructure = new int[]{reader.getInt32(), reader.getInt32(), reader.getInt32(), reader.getInt32(), reader.getInt32(), reader.getInt32(), reader.getInt32(), reader.getInt32(), reader.getInt32()};
        this.previewTime = reader.getUInt32();
        this.previewDuration = reader.getUInt32();
        this.posterTime = reader.getUInt32();
        this.selectionTime = reader.getUInt32();
        this.selectionDuration = reader.getUInt32();
        this.currentTime = reader.getUInt32();
        this.nextTrackID = reader.getUInt32();
    }

    public void addMetadata(QuickTimeDirectory directory) {
        directory.setDate(256, DateUtil.get1Jan1904EpochDate(this.creationTime));
        directory.setDate(257, DateUtil.get1Jan1904EpochDate(this.modificationTime));
        directory.setLong(259, this.duration);
        directory.setLong(258, this.timescale);
        directory.setRational(260, new Rational(this.duration, this.timescale));
        double preferredRateInteger = (this.preferredRate & Opcodes.V_PREVIEW) >> 16;
        double preferredRateFraction = (this.preferredRate & 65535) / 16.0d;
        directory.setDouble(261, preferredRateInteger + preferredRateFraction);
        double preferredVolumeInteger = (this.preferredVolume & 65280) >> 8;
        double preferredVolumeFraction = (this.preferredVolume & 255) / 8.0d;
        directory.setDouble(262, preferredVolumeInteger + preferredVolumeFraction);
        directory.setLong(263, this.previewTime);
        directory.setLong(264, this.previewDuration);
        directory.setLong(265, this.posterTime);
        directory.setLong(266, this.selectionTime);
        directory.setLong(267, this.selectionDuration);
        directory.setLong(268, this.currentTime);
        directory.setLong(269, this.nextTrackID);
    }
}
