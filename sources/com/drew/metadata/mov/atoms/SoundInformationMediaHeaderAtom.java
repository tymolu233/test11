package com.drew.metadata.mov.atoms;

import com.drew.lang.SequentialReader;
import com.drew.metadata.mov.media.QuickTimeSoundDirectory;
import java.io.IOException;
import org.springframework.asm.Opcodes;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/SoundInformationMediaHeaderAtom.class */
public class SoundInformationMediaHeaderAtom extends FullAtom {
    int balance;

    public SoundInformationMediaHeaderAtom(SequentialReader reader, Atom atom) throws IOException {
        super(reader, atom);
        this.balance = reader.getInt16();
        reader.skip(2L);
    }

    public void addMetadata(QuickTimeSoundDirectory directory) {
        double integerPortion = this.balance & Opcodes.V_PREVIEW;
        double fractionPortion = (this.balance & 65535) / Math.pow(2.0d, 4.0d);
        directory.setDouble(773, integerPortion + fractionPortion);
    }
}
