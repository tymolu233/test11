package com.drew.metadata.heif.boxes;

import com.drew.lang.SequentialReader;
import java.io.IOException;
import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/boxes/ItemLocationBox.class */
public class ItemLocationBox extends FullBox {
    int indexSize;
    int offsetSize;
    int lengthSize;
    int baseOffsetSize;
    long itemCount;
    long itemID;
    int constructionMethod;
    int dataReferenceIndex;
    long baseOffset;
    int extentCount;
    SortedSet<Extent> extents;

    public ItemLocationBox(SequentialReader reader, Box box) throws IOException {
        super(reader, box);
        this.extents = new TreeSet(new Comparator<Extent>() { // from class: com.drew.metadata.heif.boxes.ItemLocationBox.1
            @Override // java.util.Comparator
            public int compare(Extent left, Extent right) {
                if (left.offset < right.offset) {
                    return -1;
                }
                return left.offset == right.offset ? 0 : 1;
            }
        });
        int holder = reader.getUInt8();
        this.offsetSize = (holder & 240) >> 4;
        this.lengthSize = holder & 15;
        int holder2 = reader.getUInt8();
        this.baseOffsetSize = (holder2 & 240) >> 4;
        if (this.version == 1 || this.version == 2) {
            this.indexSize = holder2 & 15;
        }
        if (this.version < 2) {
            this.itemCount = reader.getUInt16();
        } else if (this.version == 2) {
            this.itemCount = reader.getUInt32();
        }
        for (int i = 0; i < this.itemCount; i++) {
            if (this.version < 2) {
                this.itemID = reader.getUInt16();
            } else if (this.version == 2) {
                this.itemID = reader.getUInt32();
            }
            if (this.version == 1 || this.version == 2) {
                this.constructionMethod = reader.getUInt16() & 15;
            }
            this.dataReferenceIndex = reader.getUInt16();
            if (this.baseOffsetSize == 4) {
                this.baseOffset = reader.getInt32();
            } else if (this.baseOffsetSize == 8) {
                this.baseOffset = reader.getInt64();
            } else {
                this.baseOffset = 0L;
            }
            this.extentCount = reader.getUInt16();
            Long extentIndex = null;
            for (int j = 0; j < this.extentCount; j++) {
                if (this.version == 1 || (this.version == 2 && this.indexSize > 0)) {
                    extentIndex = getIntFromUnknownByte(this.indexSize, reader);
                }
                long extentOffset = getIntFromUnknownByte(this.offsetSize, reader).longValue();
                long extentLength = getIntFromUnknownByte(this.lengthSize, reader).longValue();
                this.extents.add(new Extent(this.itemID, extentIndex, extentOffset + this.baseOffset, extentLength));
            }
        }
    }

    public Long getIntFromUnknownByte(int variable, SequentialReader reader) throws IOException {
        switch (variable) {
            case 1:
                return Long.valueOf(reader.getUInt8());
            case 2:
                return Long.valueOf(reader.getUInt16());
            case 3:
            case 5:
            case 6:
            case 7:
            default:
                return null;
            case 4:
                return Long.valueOf(reader.getUInt32());
            case 8:
                return Long.valueOf(reader.getInt64());
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/boxes/ItemLocationBox$Extent.class */
    public static class Extent {
        long itemId;
        Long index;
        long offset;
        long length;

        public Extent(long itemId, Long index, long offset, long length) {
            this.itemId = itemId;
            this.index = index;
            this.offset = offset;
            this.length = length;
        }

        public long getOffset() {
            return this.offset;
        }

        public long getLength() {
            return this.length;
        }

        public long getItemId() {
            return this.itemId;
        }
    }

    public SortedSet<Extent> getExtents() {
        return this.extents;
    }
}
