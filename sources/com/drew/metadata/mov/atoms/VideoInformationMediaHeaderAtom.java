package com.drew.metadata.mov.atoms;

import com.drew.lang.SequentialReader;
import com.drew.metadata.mov.media.QuickTimeVideoDirectory;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/VideoInformationMediaHeaderAtom.class */
public class VideoInformationMediaHeaderAtom extends FullAtom {
    int graphicsMode;
    int[] opcolor;

    public VideoInformationMediaHeaderAtom(SequentialReader reader, Atom atom) throws IOException {
        super(reader, atom);
        this.graphicsMode = reader.getUInt16();
        this.opcolor = new int[]{reader.getUInt16(), reader.getUInt16(), reader.getUInt16()};
    }

    public void addMetadata(QuickTimeVideoDirectory directory) {
        directory.setIntArray(12, this.opcolor);
        directory.setInt(11, this.graphicsMode);
    }
}
