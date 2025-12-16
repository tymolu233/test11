package com.drew.metadata.heif.boxes;

import com.drew.lang.SequentialReader;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/boxes/ItemProtectionBox.class */
public class ItemProtectionBox extends FullBox {
    int protectionCount;
    ArrayList<ProtectionSchemeInfoBox> protectionSchemes;

    public ItemProtectionBox(SequentialReader reader, Box box) throws IOException {
        super(reader, box);
        this.protectionCount = reader.getUInt16();
        this.protectionSchemes = new ArrayList<>(this.protectionCount);
        for (int i = 1; i <= this.protectionCount; i++) {
            this.protectionSchemes.add(new ProtectionSchemeInfoBox(reader, box));
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/boxes/ItemProtectionBox$ProtectionSchemeInfoBox.class */
    static class ProtectionSchemeInfoBox extends Box {
        public ProtectionSchemeInfoBox(SequentialReader reader, Box box) throws IOException {
            super(box);
        }

        /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/boxes/ItemProtectionBox$ProtectionSchemeInfoBox$OriginalFormatBox.class */
        class OriginalFormatBox extends Box {
            String dataFormat;

            public OriginalFormatBox(SequentialReader reader, Box box) throws IOException {
                super(reader);
                this.dataFormat = reader.getString(4);
            }
        }
    }
}
