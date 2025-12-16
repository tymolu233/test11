package com.drew.metadata.heif.boxes;

import com.drew.lang.Charsets;
import com.drew.lang.SequentialByteArrayReader;
import com.drew.lang.SequentialReader;
import com.drew.metadata.heif.HeifDirectory;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/boxes/ItemInfoBox.class */
public class ItemInfoBox extends FullBox {
    long entryCount;
    Map<Long, ItemInfoEntry> entries;

    public ItemInfoBox(SequentialReader reader, Box box) throws IOException {
        super(reader, box);
        if (this.version == 0) {
            this.entryCount = reader.getUInt16();
        } else {
            this.entryCount = reader.getUInt32();
        }
        this.entries = new HashMap();
        for (int i = 1; i <= this.entryCount; i++) {
            Box entryBox = new Box(reader);
            SequentialByteArrayReader byteReader = new SequentialByteArrayReader(reader.getBytes(((int) entryBox.size) - 8));
            ItemInfoEntry itemInfoEntry = new ItemInfoEntry(byteReader, entryBox);
            this.entries.put(Long.valueOf(itemInfoEntry.itemID), itemInfoEntry);
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/boxes/ItemInfoBox$ItemInfoEntry.class */
    public static class ItemInfoEntry extends FullBox {
        long itemID;
        long itemProtectionIndex;
        String itemName;
        String contentType;
        String contentEncoding;
        String extensionType;
        String itemType;
        String itemUriType;

        public ItemInfoEntry(SequentialReader reader, Box box) throws IOException {
            super(reader, box);
            if (this.version == 0 || this.version == 1) {
                this.itemID = reader.getUInt16();
                this.itemProtectionIndex = reader.getUInt16();
                this.itemName = reader.getNullTerminatedString((int) ((box.size - reader.getPosition()) - 8), Charsets.UTF_8);
                this.contentType = reader.getNullTerminatedString((int) ((box.size - reader.getPosition()) - 8), Charsets.UTF_8);
                if ((box.size - reader.getPosition()) - 8 > 0) {
                    this.extensionType = reader.getNullTerminatedString((int) ((box.size - reader.getPosition()) - 8), Charsets.UTF_8);
                }
            }
            if (this.version == 1 && box.size - 28 >= 4) {
                this.contentEncoding = reader.getString(4);
            }
            if (this.version >= 2) {
                if (this.version == 2) {
                    this.itemID = reader.getUInt16();
                } else if (this.version == 3) {
                    this.itemID = reader.getUInt32();
                }
                this.itemProtectionIndex = reader.getUInt16();
                this.itemType = reader.getString(4);
                this.itemName = reader.getNullTerminatedString((int) ((box.size - reader.getPosition()) - 8), Charsets.UTF_8);
                if (this.itemType.equals("mime")) {
                    this.contentType = reader.getNullTerminatedString((int) ((box.size - reader.getPosition()) - 8), Charsets.UTF_8);
                    if ((box.size - reader.getPosition()) - 8 > 0) {
                        this.contentEncoding = reader.getNullTerminatedString((int) ((box.size - reader.getPosition()) - 8), Charsets.UTF_8);
                        return;
                    }
                    return;
                }
                if (this.itemType.equals("uri ")) {
                    this.itemUriType = reader.getString((int) ((box.size - reader.getPosition()) - 8));
                }
            }
        }

        public String getItemType() {
            return this.itemType;
        }
    }

    public void addMetadata(HeifDirectory directory) {
    }

    public ItemInfoEntry getEntry(long id) {
        return this.entries.get(Long.valueOf(id));
    }
}
