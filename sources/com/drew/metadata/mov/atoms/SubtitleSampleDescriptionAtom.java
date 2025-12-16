package com.drew.metadata.mov.atoms;

import com.drew.lang.SequentialReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.mov.media.QuickTimeSubtitleDirectory;
import java.io.IOException;
import org.apache.tomcat.jni.SSL;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/SubtitleSampleDescriptionAtom.class */
public class SubtitleSampleDescriptionAtom extends SampleDescriptionAtom<SubtitleSampleDescription> {
    public SubtitleSampleDescriptionAtom(SequentialReader reader, Atom atom) throws IOException {
        super(reader, atom);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.drew.metadata.mov.atoms.SampleDescriptionAtom
    @NotNull
    public SubtitleSampleDescription getSampleDescription(SequentialReader reader) throws IOException {
        return new SubtitleSampleDescription(reader);
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/SubtitleSampleDescriptionAtom$SubtitleSampleDescription.class */
    static class SubtitleSampleDescription extends SampleDescription {
        int displayFlags;
        long defaultTextBox;
        int fontIdentifier;
        int fontFace;
        int fontSize;
        int[] foregroundColor;

        public SubtitleSampleDescription(SequentialReader reader) throws IOException {
            super(reader);
            this.displayFlags = reader.getInt32();
            reader.skip(1L);
            reader.skip(1L);
            reader.skip(4L);
            this.defaultTextBox = reader.getInt64();
            reader.skip(4L);
            this.fontIdentifier = reader.getInt16();
            this.fontFace = reader.getInt8();
            this.fontSize = reader.getInt8();
            this.foregroundColor = new int[]{reader.getUInt16(), reader.getUInt16(), reader.getUInt16()};
        }
    }

    public void addMetadata(QuickTimeSubtitleDirectory directory) {
        if (this.sampleDescriptions.size() == 0) {
            return;
        }
        SubtitleSampleDescription description = (SubtitleSampleDescription) this.sampleDescriptions.get(0);
        directory.setBoolean(1, (description.displayFlags & 536870912) == 536870912);
        directory.setBoolean(2, (description.displayFlags & SSL.SSL_OP_NETSCAPE_DEMO_CIPHER_CHANGE_BUG) == 1073741824);
        directory.setBoolean(3, (description.displayFlags & (-1073741824)) == -1073741824);
        directory.setLong(4, description.defaultTextBox);
        directory.setInt(5, description.fontIdentifier);
        switch (description.fontFace) {
            case 1:
                directory.setString(6, "Bold");
                break;
            case 2:
                directory.setString(6, "Italic");
                break;
            case 4:
                directory.setString(6, "Underline");
                break;
        }
        directory.setInt(7, description.fontSize);
        directory.setIntArray(8, description.foregroundColor);
    }
}
