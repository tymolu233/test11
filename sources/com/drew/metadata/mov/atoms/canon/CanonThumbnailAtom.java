package com.drew.metadata.mov.atoms.canon;

import com.drew.imaging.jpeg.JpegProcessingException;
import com.drew.imaging.jpeg.JpegSegmentData;
import com.drew.imaging.jpeg.JpegSegmentMetadataReader;
import com.drew.imaging.jpeg.JpegSegmentReader;
import com.drew.imaging.jpeg.JpegSegmentType;
import com.drew.lang.SequentialReader;
import com.drew.lang.StreamReader;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.Tag;
import com.drew.metadata.exif.ExifIFD0Directory;
import com.drew.metadata.exif.ExifReader;
import com.drew.metadata.mov.QuickTimeDirectory;
import com.drew.metadata.mov.atoms.Atom;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mov/atoms/canon/CanonThumbnailAtom.class */
public class CanonThumbnailAtom extends Atom {

    @Nullable
    private String dateTime;

    public CanonThumbnailAtom(SequentialReader reader) throws IOException {
        super(reader);
        readCNDA(reader);
    }

    private void readCNDA(SequentialReader reader) throws IOException {
        if (!this.type.equals("CNDA") || this.size > 2147483647L || this.size <= 0) {
            return;
        }
        JpegSegmentMetadataReader exifReader = new ExifReader();
        InputStream exifStream = new ByteArrayInputStream(reader.getBytes((int) this.size));
        Set<JpegSegmentType> segmentTypes = new HashSet<>();
        for (JpegSegmentType type : exifReader.getSegmentTypes()) {
            segmentTypes.add(type);
        }
        try {
            JpegSegmentData segmentData = JpegSegmentReader.readSegments(new StreamReader(exifStream), segmentTypes);
            Metadata metadata = new Metadata();
            for (JpegSegmentType segmentType : exifReader.getSegmentTypes()) {
                exifReader.readJpegSegments(segmentData.getSegments(segmentType), metadata, segmentType);
            }
            Directory directory = metadata.getFirstDirectoryOfType(ExifIFD0Directory.class);
            if (directory != null) {
                for (Tag tag : directory.getTags()) {
                    if (tag.getTagType() == 306) {
                        this.dateTime = tag.getDescription();
                    }
                }
            }
        } catch (JpegProcessingException e) {
        }
    }

    public void addMetadata(QuickTimeDirectory directory) {
        if (this.dateTime != null) {
            directory.setString(8192, this.dateTime);
        }
    }
}
