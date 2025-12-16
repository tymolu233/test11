package com.drew.metadata.mp4.media;

import com.drew.imaging.ImageProcessingException;
import com.drew.imaging.mp4.Mp4Handler;
import com.drew.lang.ByteArrayReader;
import com.drew.lang.ByteTrie;
import com.drew.lang.SequentialByteArrayReader;
import com.drew.lang.SequentialReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.Metadata;
import com.drew.metadata.exif.ExifReader;
import com.drew.metadata.iptc.IptcReader;
import com.drew.metadata.mp4.Mp4BoxTypes;
import com.drew.metadata.mp4.Mp4Context;
import com.drew.metadata.photoshop.PhotoshopReader;
import com.drew.metadata.xmp.XmpReader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.UUID;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mp4/media/Mp4UuidBoxHandler.class */
public class Mp4UuidBoxHandler extends Mp4Handler<Mp4UuidBoxDirectory> {
    private static final ByteTrie<UuidType> _uuidLookup = new ByteTrie<>();

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mp4/media/Mp4UuidBoxHandler$UuidType.class */
    private enum UuidType {
        Unknown,
        Exif,
        PhotoshopImageResources,
        IptcIim,
        PiffTrackEncryptionBox,
        GeoJp2WorldFileBox,
        PiffSampleEncryptionBox,
        GeoJp2GeoTiffBox,
        Xmp,
        PiffProtectionSystemSpecificHeaderBox
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v11, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v13, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v15, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v17, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v3, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v5, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v7, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v9, types: [byte[], byte[][]] */
    static {
        _uuidLookup.setDefaultValue(UuidType.Unknown);
        _uuidLookup.addPath(UuidType.Exif, new byte[]{new byte[]{5, 55, -51, -85, -99, 12, 68, 49, -89, 42, -6, 86, 31, 42, 17, 62}});
        _uuidLookup.addPath(UuidType.PhotoshopImageResources, new byte[]{new byte[]{44, 76, 1, 0, -123, 4, 64, -71, -96, 62, 86, 33, 72, -42, -33, -21}});
        _uuidLookup.addPath(UuidType.IptcIim, new byte[]{new byte[]{51, -57, -92, -46, -72, 29, 71, 35, -96, -70, -15, -93, -32, -105, -83, 56}});
        _uuidLookup.addPath(UuidType.PiffTrackEncryptionBox, new byte[]{new byte[]{-119, 116, -37, -50, 123, -25, 76, 81, -124, -7, 113, 72, -7, -120, 37, 84}});
        _uuidLookup.addPath(UuidType.GeoJp2WorldFileBox, new byte[]{new byte[]{-106, -87, -15, -15, -36, -104, 64, 45, -89, -82, -42, -114, 52, 69, 24, 9}});
        _uuidLookup.addPath(UuidType.PiffSampleEncryptionBox, new byte[]{new byte[]{-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12}});
        _uuidLookup.addPath(UuidType.GeoJp2GeoTiffBox, new byte[]{new byte[]{-79, 75, -8, -67, 8, 61, 75, 67, -91, -82, -116, -41, -43, -90, -50, 3}});
        _uuidLookup.addPath(UuidType.Xmp, new byte[]{new byte[]{-66, 122, -49, -53, -105, -87, 66, -24, -100, 113, -103, -108, -111, -29, -81, -84}});
        _uuidLookup.addPath(UuidType.PiffProtectionSystemSpecificHeaderBox, new byte[]{new byte[]{-48, -118, 79, 24, 16, -13, 74, -126, -74, -56, 50, -40, -85, -95, -125, -45}});
    }

    public Mp4UuidBoxHandler(Metadata metadata) {
        super(metadata);
    }

    @Override // com.drew.imaging.mp4.Mp4Handler
    @NotNull
    public Mp4UuidBoxDirectory getDirectory() {
        return new Mp4UuidBoxDirectory();
    }

    @Override // com.drew.imaging.mp4.Mp4Handler
    protected boolean shouldAcceptBox(@NotNull String type) {
        return type.equals(Mp4BoxTypes.BOX_USER_DEFINED);
    }

    @Override // com.drew.imaging.mp4.Mp4Handler
    protected boolean shouldAcceptContainer(@NotNull String type) {
        return false;
    }

    @Override // com.drew.imaging.mp4.Mp4Handler
    public Mp4Handler<?> processBox(@NotNull String type, byte[] payload, long boxSize, Mp4Context context) throws ImageProcessingException, IOException {
        if (payload != null && payload.length >= 16) {
            UuidType uuidType = _uuidLookup.find(payload);
            if (uuidType == null) {
                return this;
            }
            switch (uuidType) {
                case Exif:
                    new ExifReader().extract(new ByteArrayReader(payload, 16), this.metadata, 0, this.directory);
                    break;
                case IptcIim:
                    new IptcReader().extract(new SequentialByteArrayReader(payload, 16), this.metadata, payload.length - 16, this.directory);
                    break;
                case PhotoshopImageResources:
                    new PhotoshopReader().extract(new SequentialByteArrayReader(payload, 16), payload.length - 16, this.metadata, this.directory);
                    break;
                case Xmp:
                    new XmpReader().extract(payload, 16, payload.length - 16, this.metadata, this.directory);
                    break;
                default:
                    SequentialReader reader = new SequentialByteArrayReader(payload);
                    String usertype = getUuid(reader.getBytes(16));
                    byte[] userData = reader.getBytes(reader.available());
                    ((Mp4UuidBoxDirectory) this.directory).setString(Mp4UuidBoxDirectory.TAG_UUID.intValue(), usertype);
                    ((Mp4UuidBoxDirectory) this.directory).setByteArray(Mp4UuidBoxDirectory.TAG_USER_DATA.intValue(), userData);
                    break;
            }
        }
        return this;
    }

    private static String getUuid(byte[] bytes) {
        ByteBuffer bb = ByteBuffer.wrap(bytes);
        UUID uuid = new UUID(bb.getLong(), bb.getLong());
        return uuid.toString();
    }
}
