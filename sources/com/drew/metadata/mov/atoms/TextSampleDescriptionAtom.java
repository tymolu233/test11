package com.drew.metadata.mov.atoms;

import com.drew.lang.SequentialReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.mov.media.QuickTimeTextDirectory;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDLayoutAttributeObject;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/TextSampleDescriptionAtom.class */
public class TextSampleDescriptionAtom extends SampleDescriptionAtom<TextSampleDescription> {
    public TextSampleDescriptionAtom(SequentialReader reader, Atom atom) throws IOException {
        super(reader, atom);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.drew.metadata.mov.atoms.SampleDescriptionAtom
    @NotNull
    public TextSampleDescription getSampleDescription(SequentialReader reader) throws IOException {
        return new TextSampleDescription(reader);
    }

    public void addMetadata(QuickTimeTextDirectory directory) {
        if (this.sampleDescriptions.size() == 0) {
            return;
        }
        TextSampleDescription description = (TextSampleDescription) this.sampleDescriptions.get(0);
        directory.setBoolean(1, (description.displayFlags & 2) == 2);
        directory.setBoolean(2, (description.displayFlags & 8) == 8);
        directory.setBoolean(3, (description.displayFlags & 32) == 32);
        directory.setBoolean(4, (description.displayFlags & 64) == 64);
        directory.setString(5, (description.displayFlags & 128) == 128 ? "Horizontal" : "Vertical");
        directory.setString(6, (description.displayFlags & 256) == 256 ? "Reverse" : PDLayoutAttributeObject.LINE_HEIGHT_NORMAL);
        directory.setBoolean(7, (description.displayFlags & 512) == 512);
        directory.setBoolean(8, (description.displayFlags & 4096) == 4096);
        directory.setBoolean(9, (description.displayFlags & 8192) == 8192);
        directory.setBoolean(10, (description.displayFlags & 16384) == 16384);
        switch (description.textJustification) {
            case -1:
                directory.setString(11, "Right");
                break;
            case 0:
                directory.setString(11, "Left");
                break;
            case 1:
                directory.setString(11, "Center");
                break;
        }
        directory.setIntArray(12, description.backgroundColor);
        directory.setLong(13, description.defaultTextBox);
        directory.setInt(14, description.fontNumber);
        switch (description.fontFace) {
            case 1:
                directory.setString(15, "Bold");
                break;
            case 2:
                directory.setString(15, "Italic");
                break;
            case 4:
                directory.setString(15, "Underline");
                break;
            case 8:
                directory.setString(15, "Outline");
                break;
            case 16:
                directory.setString(15, "Shadow");
                break;
            case 32:
                directory.setString(15, "Condense");
                break;
            case 64:
                directory.setString(15, "Extend");
                break;
        }
        directory.setIntArray(16, description.foregroundColor);
        directory.setString(17, description.textName);
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/TextSampleDescriptionAtom$TextSampleDescription.class */
    static class TextSampleDescription extends SampleDescription {
        int displayFlags;
        int textJustification;
        int[] backgroundColor;
        long defaultTextBox;
        int fontNumber;
        int fontFace;
        int[] foregroundColor;
        String textName;

        public TextSampleDescription(SequentialReader reader) throws IOException {
            super(reader);
            this.displayFlags = reader.getInt32();
            this.textJustification = reader.getInt32();
            this.backgroundColor = new int[]{reader.getUInt16(), reader.getUInt16(), reader.getUInt16()};
            this.defaultTextBox = reader.getInt64();
            reader.skip(8L);
            this.fontNumber = reader.getUInt16();
            this.fontFace = reader.getUInt16();
            reader.skip(1L);
            reader.skip(2L);
            this.foregroundColor = new int[]{reader.getUInt16(), reader.getUInt16(), reader.getUInt16()};
            this.textName = reader.getString(reader.getUInt8());
        }
    }
}
