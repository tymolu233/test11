package com.drew.metadata.heif.boxes;

import com.drew.lang.SequentialReader;
import com.drew.metadata.heif.HeifDirectory;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/boxes/FileTypeBox.class */
public class FileTypeBox extends Box {
    String majorBrand;
    long minorVersion;
    ArrayList<String> compatibleBrands;

    public FileTypeBox(SequentialReader reader, Box box) throws IOException {
        super(box);
        this.majorBrand = reader.getString(4);
        this.minorVersion = reader.getUInt32();
        this.compatibleBrands = new ArrayList<>();
        for (int i = 16; i < this.size; i += 4) {
            this.compatibleBrands.add(reader.getString(4));
        }
    }

    public void addMetadata(HeifDirectory directory) {
        directory.setString(1, this.majorBrand);
        directory.setLong(2, this.minorVersion);
        directory.setStringArray(3, (String[]) this.compatibleBrands.toArray(new String[this.compatibleBrands.size()]));
    }

    public ArrayList<String> getCompatibleBrands() {
        return this.compatibleBrands;
    }
}
