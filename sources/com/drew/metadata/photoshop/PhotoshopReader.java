package com.drew.metadata.photoshop;

import com.drew.imaging.ImageProcessingException;
import com.drew.imaging.jpeg.JpegSegmentMetadataReader;
import com.drew.imaging.jpeg.JpegSegmentType;
import com.drew.lang.ByteArrayReader;
import com.drew.lang.SequentialByteArrayReader;
import com.drew.lang.SequentialReader;
import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.exif.ExifReader;
import com.drew.metadata.icc.IccReader;
import com.drew.metadata.iptc.IptcReader;
import com.drew.metadata.xmp.XmpReader;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/photoshop/PhotoshopReader.class */
public class PhotoshopReader implements JpegSegmentMetadataReader {

    @NotNull
    private static final String JPEG_SEGMENT_PREAMBLE = "Photoshop 3.0";

    @Override // com.drew.imaging.jpeg.JpegSegmentMetadataReader
    @NotNull
    public Iterable<JpegSegmentType> getSegmentTypes() {
        return Collections.singletonList(JpegSegmentType.APPD);
    }

    @Override // com.drew.imaging.jpeg.JpegSegmentMetadataReader
    public void readJpegSegments(@NotNull Iterable<byte[]> segments, @NotNull Metadata metadata, @NotNull JpegSegmentType segmentType) throws ImageProcessingException {
        int preambleLength = JPEG_SEGMENT_PREAMBLE.length();
        for (byte[] segmentBytes : segments) {
            if (segmentBytes.length >= preambleLength + 1 && JPEG_SEGMENT_PREAMBLE.equals(new String(segmentBytes, 0, preambleLength))) {
                extract(new SequentialByteArrayReader(segmentBytes, preambleLength + 1), (segmentBytes.length - preambleLength) - 1, metadata);
            }
        }
    }

    public void extract(@NotNull SequentialReader reader, int length, @NotNull Metadata metadata) throws ImageProcessingException {
        extract(reader, length, metadata, null);
    }

    public void extract(@NotNull SequentialReader reader, int length, @NotNull Metadata metadata, @Nullable Directory parentDirectory) throws ImageProcessingException {
        PhotoshopDirectory directory = new PhotoshopDirectory();
        metadata.addDirectory(directory);
        if (parentDirectory != null) {
            directory.setParent(parentDirectory);
        }
        int pos = 0;
        int clippingPathCount = 0;
        while (pos < length) {
            try {
                String signature = reader.getString(4);
                int tagType = reader.getUInt16();
                int descriptionLength = reader.getUInt8();
                int pos2 = pos + 4 + 2 + 1;
                if (descriptionLength < 0 || descriptionLength + pos2 > length) {
                    throw new ImageProcessingException("Invalid string length");
                }
                StringBuilder description = new StringBuilder();
                int descriptionLength2 = descriptionLength + pos2;
                while (pos2 < descriptionLength2) {
                    description.append((char) reader.getUInt8());
                    pos2++;
                }
                if (pos2 % 2 != 0) {
                    reader.skip(1L);
                    pos2++;
                }
                int byteCount = reader.getInt32();
                byte[] tagBytes = reader.getBytes(byteCount);
                pos = pos2 + 4 + byteCount;
                if (pos % 2 != 0) {
                    reader.skip(1L);
                    pos++;
                }
                if (signature.equals("8BIM")) {
                    if (tagType == 1028) {
                        new IptcReader().extract(new SequentialByteArrayReader(tagBytes), metadata, tagBytes.length, directory);
                    } else if (tagType == 1039) {
                        new IccReader().extract(new ByteArrayReader(tagBytes), metadata, directory);
                    } else if (tagType == 1058 || tagType == 1059) {
                        new ExifReader().extract(new ByteArrayReader(tagBytes), metadata, 0, directory);
                    } else if (tagType == 1060) {
                        new XmpReader().extract(tagBytes, metadata, directory);
                    } else if (tagType >= 2000 && tagType <= 2998) {
                        clippingPathCount++;
                        byte[] tagBytes2 = Arrays.copyOf(tagBytes, tagBytes.length + description.length() + 1);
                        for (int i = (tagBytes2.length - description.length()) - 1; i < tagBytes2.length; i++) {
                            if (i % (((tagBytes2.length - description.length()) - 1) + description.length()) == 0) {
                                tagBytes2[i] = (byte) description.length();
                            } else {
                                tagBytes2[i] = (byte) description.charAt(i - ((tagBytes2.length - description.length()) - 1));
                            }
                        }
                        PhotoshopDirectory._tagNameMap.put(Integer.valueOf(1999 + clippingPathCount), "Path Info " + clippingPathCount);
                        directory.setByteArray(1999 + clippingPathCount, tagBytes2);
                    } else {
                        directory.setByteArray(tagType, tagBytes);
                    }
                    if (tagType >= 4000 && tagType <= 4999) {
                        PhotoshopDirectory._tagNameMap.put(Integer.valueOf(tagType), String.format("Plug-in %d Data", Integer.valueOf((tagType - 4000) + 1)));
                    }
                }
            } catch (Exception ex) {
                directory.addError(ex.getMessage());
                return;
            }
        }
    }
}
