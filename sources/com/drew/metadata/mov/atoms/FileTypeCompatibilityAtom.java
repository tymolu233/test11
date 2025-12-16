package com.drew.metadata.mov.atoms;

import com.drew.lang.SequentialReader;
import com.drew.metadata.mov.QuickTimeDirectory;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/FileTypeCompatibilityAtom.class */
public class FileTypeCompatibilityAtom extends Atom {
    String majorBrand;
    long minorVersion;
    ArrayList<String> compatibleBrands;

    public FileTypeCompatibilityAtom(SequentialReader reader, Atom atom) throws IOException {
        super(atom);
        this.majorBrand = reader.getString(4);
        this.minorVersion = reader.getUInt32();
        this.compatibleBrands = new ArrayList<>((int) ((this.size / 16) >> 2));
        for (int i = 16; i < this.size; i += 4) {
            this.compatibleBrands.add(reader.getString(4));
        }
    }

    public void addMetadata(QuickTimeDirectory directory) {
        directory.setString(4096, this.majorBrand);
        directory.setLong(4097, this.minorVersion);
        directory.setStringArray(4098, (String[]) this.compatibleBrands.toArray(new String[this.compatibleBrands.size()]));
    }
}
