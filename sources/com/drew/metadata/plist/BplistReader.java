package com.drew.metadata.plist;

import com.drew.lang.SequentialByteArrayReader;
import com.drew.lang.annotations.Nullable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/plist/BplistReader.class */
public class BplistReader {
    private static final String PLIST_DTD = "<!DOCTYPE plist PUBLIC \"-//Apple Computer//DTD PLIST 1.0//EN\" \"http://www.apple.com/DTDs/PropertyList-1.0.dtd\">";
    private static final byte[] BPLIST_HEADER = {98, 112, 108, 105, 115, 116, 48, 48};

    public static boolean isValid(byte[] bplist) {
        if (bplist.length < BPLIST_HEADER.length) {
            return false;
        }
        boolean valid = true;
        int i = 0;
        while (true) {
            if (i >= BPLIST_HEADER.length) {
                break;
            }
            if (bplist[i] == BPLIST_HEADER[i]) {
                i++;
            } else {
                valid = false;
                break;
            }
        }
        return valid;
    }

    public static PropertyListResults parse(byte[] bplist) throws IOException {
        if (!isValid(bplist)) {
            throw new IllegalArgumentException("Input is not a bplist");
        }
        ArrayList<Object> objects = new ArrayList<>();
        Trailer trailer = readTrailer(bplist);
        SequentialByteArrayReader reader = new SequentialByteArrayReader(bplist, (int) (trailer.offsetTableOffset + trailer.topObject));
        int[] offsets = new int[(int) trailer.numObjects];
        long j = 0;
        while (true) {
            long i = j;
            if (i >= trailer.numObjects) {
                break;
            }
            if (trailer.offsetIntSize == 1) {
                offsets[(int) i] = reader.getByte();
            } else if (trailer.offsetIntSize == 2) {
                offsets[(int) i] = reader.getUInt16();
            }
            j = i + 1;
        }
        for (int i2 = 0; i2 < offsets.length; i2++) {
            SequentialByteArrayReader reader2 = new SequentialByteArrayReader(bplist, offsets[i2]);
            byte marker = reader2.getByte();
            int objectFormat = (marker >> 4) & 15;
            switch (objectFormat) {
                case 1:
                    handleInt(i2, marker, reader2, objects);
                    break;
                case 4:
                    handleData(i2, marker, reader2, objects);
                    break;
                case 5:
                    int charCount = marker & 15;
                    objects.add(i2, reader2.getString(charCount));
                    break;
                case 13:
                    handleDict(i2, marker, reader2, objects);
                    break;
                default:
                    throw new IOException("Un-handled objectFormat encountered");
            }
        }
        return new PropertyListResults(objects, trailer);
    }

    private static void handleInt(int objectIndex, byte marker, SequentialByteArrayReader reader, ArrayList<Object> objects) throws IOException {
        int objectSize = (int) Math.pow(2.0d, marker & 15);
        if (objectSize == 1) {
            objects.add(objectIndex, Byte.valueOf(reader.getByte()));
            return;
        }
        if (objectSize == 2) {
            objects.add(objectIndex, Integer.valueOf(reader.getUInt16()));
        } else if (objectSize == 4) {
            objects.add(objectIndex, Long.valueOf(reader.getUInt32()));
        } else if (objectSize == 8) {
            objects.add(objectIndex, Long.valueOf(reader.getInt64()));
        }
    }

    private static void handleDict(int objectIndex, byte marker, SequentialByteArrayReader reader, ArrayList<Object> objects) throws IOException {
        LinkedHashMap<Byte, Byte> map = new LinkedHashMap<>();
        int dictEntries = marker & 15;
        byte[] keyRefs = new byte[dictEntries];
        for (int j = 0; j < dictEntries; j++) {
            keyRefs[j] = reader.getByte();
        }
        for (int j2 = 0; j2 < dictEntries; j2++) {
            map.put(Byte.valueOf(keyRefs[j2]), Byte.valueOf(reader.getByte()));
        }
        objects.add(objectIndex, map);
    }

    private static void handleData(int objectIndex, byte marker, SequentialByteArrayReader reader, ArrayList<Object> objects) throws IOException {
        int byteCount = marker & 15;
        if (byteCount == 15) {
            byte sizeMarker = reader.getByte();
            if (((sizeMarker >> 4) & 15) != 1) {
                throw new IllegalArgumentException("Invalid size marker");
            }
            int objectSizeWidth = (int) Math.pow(2.0d, sizeMarker & 15);
            if (objectSizeWidth == 1) {
                byteCount = reader.getInt8();
            } else if (objectSizeWidth == 2) {
                byteCount = reader.getUInt16();
            }
        }
        objects.add(objectIndex, reader.getBytes(byteCount));
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/plist/BplistReader$PropertyListResults.class */
    public static class PropertyListResults {
        private final List<Object> objects;
        private final Trailer trailer;

        public PropertyListResults(List<Object> objects, Trailer trailer) {
            this.objects = objects;
            this.trailer = trailer;
        }

        public List<Object> getObjects() {
            return this.objects;
        }

        public Trailer getTrailer() {
            return this.trailer;
        }

        @Nullable
        public Set<Map.Entry<Byte, Byte>> getEntrySet() {
            Object topObject = getObjects().get((int) getTrailer().topObject);
            if (topObject instanceof Map) {
                Map<Byte, Byte> dict = (Map) topObject;
                return dict.entrySet();
            }
            return null;
        }

        public String toXML() {
            StringBuilder xml = new StringBuilder().append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>").append(BplistReader.PLIST_DTD).append("<plist version=\"1.0\">");
            Set<Map.Entry<Byte, Byte>> entrySet = getEntrySet();
            if (entrySet != null) {
                xml.append("<dict>");
                for (Map.Entry<Byte, Byte> entry : entrySet) {
                    xml.append("<key>").append((String) getObjects().get(entry.getKey().byteValue())).append("</key>");
                    xml.append("<integer>").append(getObjects().get(entry.getValue().byteValue()).toString()).append("</integer>");
                }
                xml.append("</dict>");
            }
            xml.append("</plist>");
            return xml.toString();
        }
    }

    private static Trailer readTrailer(byte[] bplist) throws IOException {
        SequentialByteArrayReader reader = new SequentialByteArrayReader(bplist, bplist.length - 32);
        reader.skip(5L);
        reader.skip(1L);
        Trailer trailer = new Trailer();
        trailer.offsetIntSize = reader.getByte();
        trailer.objectRefSize = reader.getByte();
        trailer.numObjects = reader.getInt64();
        trailer.topObject = reader.getInt64();
        trailer.offsetTableOffset = reader.getInt64();
        return trailer;
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/plist/BplistReader$Trailer.class */
    private static class Trailer {
        public static final int STRUCT_SIZE = 32;
        byte offsetIntSize;
        byte objectRefSize;
        long numObjects;
        long topObject;
        long offsetTableOffset;

        private Trailer() {
        }
    }
}
