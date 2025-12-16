package com.drew.metadata.photoshop;

import com.drew.imaging.ImageProcessingException;
import com.drew.lang.ByteArrayReader;
import com.drew.lang.RandomAccessReader;
import com.drew.lang.SequentialByteArrayReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.exif.ExifTiffHandler;
import com.drew.metadata.icc.IccReader;
import com.drew.metadata.xmp.XmpReader;
import java.io.IOException;
import java.util.Set;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/photoshop/PhotoshopTiffHandler.class */
public class PhotoshopTiffHandler extends ExifTiffHandler {
    private static final int TAG_PAGE_MAKER_EXTENSION = 330;
    private static final int TAG_JPEG_TABLES = 437;
    private static final int TAG_XMP = 700;
    private static final int TAG_FILE_INFORMATION = 33723;
    private static final int TAG_PHOTOSHOP_IMAGE_RESOURCES = 34377;
    private static final int TAG_EXIF_IFD_POINTER = 34665;
    private static final int TAG_ICC_PROFILES = 34675;
    private static final int TAG_EXIF_GPS = 34853;
    private static final int TAG_T_IMAGE_SOURCE_DATA = 37724;
    private static final int TAG_T_ANNOTATIONS = 50255;

    public PhotoshopTiffHandler(Metadata metadata, Directory parentDirectory) {
        super(metadata, parentDirectory, 0);
    }

    @Override // com.drew.metadata.exif.ExifTiffHandler, com.drew.imaging.tiff.TiffHandler
    public boolean customProcessTag(int tagOffset, @NotNull Set<Integer> processedIfdOffsets, int tiffHeaderOffset, @NotNull RandomAccessReader reader, int tagId, int byteCount) throws ImageProcessingException, IOException {
        switch (tagId) {
            case 700:
                new XmpReader().extract(reader.getBytes(tagOffset, byteCount), this._metadata);
                break;
            case 34377:
                new PhotoshopReader().extract(new SequentialByteArrayReader(reader.getBytes(tagOffset, byteCount)), byteCount, this._metadata);
                break;
            case 34675:
                new IccReader().extract(new ByteArrayReader(reader.getBytes(tagOffset, byteCount)), this._metadata);
                break;
        }
        return true;
    }
}
