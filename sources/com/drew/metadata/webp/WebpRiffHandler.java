package com.drew.metadata.webp;

import com.drew.imaging.riff.RiffHandler;
import com.drew.lang.ByteArrayReader;
import com.drew.lang.RandomAccessReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.Metadata;
import com.drew.metadata.exif.ExifReader;
import com.drew.metadata.icc.IccReader;
import com.drew.metadata.xmp.XmpReader;
import java.io.IOException;
import org.springframework.asm.Opcodes;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/webp/WebpRiffHandler.class */
public class WebpRiffHandler implements RiffHandler {

    @NotNull
    private final Metadata _metadata;

    public WebpRiffHandler(@NotNull Metadata metadata) {
        this._metadata = metadata;
    }

    @Override // com.drew.imaging.riff.RiffHandler
    public boolean shouldAcceptRiffIdentifier(@NotNull String identifier) {
        return identifier.equals(WebpDirectory.FORMAT);
    }

    @Override // com.drew.imaging.riff.RiffHandler
    public boolean shouldAcceptChunk(@NotNull String fourCC) {
        return fourCC.equals(WebpDirectory.CHUNK_VP8X) || fourCC.equals(WebpDirectory.CHUNK_VP8L) || fourCC.equals(WebpDirectory.CHUNK_VP8) || fourCC.equals(WebpDirectory.CHUNK_EXIF) || fourCC.equals(WebpDirectory.CHUNK_ICCP) || fourCC.equals(WebpDirectory.CHUNK_XMP);
    }

    @Override // com.drew.imaging.riff.RiffHandler
    public boolean shouldAcceptList(@NotNull String fourCC) {
        return false;
    }

    @Override // com.drew.imaging.riff.RiffHandler
    public void processChunk(@NotNull String fourCC, @NotNull byte[] payload) {
        ByteArrayReader reader;
        WebpDirectory directory = new WebpDirectory();
        if (fourCC.equals(WebpDirectory.CHUNK_EXIF)) {
            if (ExifReader.startsWithJpegExifPreamble(payload)) {
                reader = new ByteArrayReader(payload, ExifReader.JPEG_SEGMENT_PREAMBLE.length());
            } else {
                reader = new ByteArrayReader(payload);
            }
            new ExifReader().extract(reader, this._metadata);
            return;
        }
        if (fourCC.equals(WebpDirectory.CHUNK_ICCP)) {
            new IccReader().extract(new ByteArrayReader(payload), this._metadata);
            return;
        }
        if (fourCC.equals(WebpDirectory.CHUNK_XMP)) {
            new XmpReader().extract(payload, this._metadata);
            return;
        }
        if (fourCC.equals(WebpDirectory.CHUNK_VP8X) && payload.length == 10) {
            RandomAccessReader reader2 = new ByteArrayReader(payload);
            reader2.setMotorolaByteOrder(false);
            try {
                boolean isAnimation = reader2.getBit(1);
                boolean hasAlpha = reader2.getBit(4);
                int widthMinusOne = reader2.getInt24(4);
                int heightMinusOne = reader2.getInt24(7);
                directory.setInt(2, widthMinusOne + 1);
                directory.setInt(1, heightMinusOne + 1);
                directory.setBoolean(3, hasAlpha);
                directory.setBoolean(4, isAnimation);
                this._metadata.addDirectory(directory);
                return;
            } catch (IOException e) {
                directory.addError(e.getMessage());
                return;
            }
        }
        if (fourCC.equals(WebpDirectory.CHUNK_VP8L) && payload.length > 4) {
            RandomAccessReader reader3 = new ByteArrayReader(payload);
            reader3.setMotorolaByteOrder(false);
            try {
                if (reader3.getInt8(0) != 47) {
                    return;
                }
                int b1 = reader3.getUInt8(1);
                int b2 = reader3.getUInt8(2);
                int b3 = reader3.getUInt8(3);
                int b4 = reader3.getUInt8(4);
                int widthMinusOne2 = ((b2 & 63) << 8) | b1;
                int heightMinusOne2 = ((b4 & 15) << 10) | (b3 << 2) | ((b2 & Opcodes.CHECKCAST) >> 6);
                directory.setInt(2, widthMinusOne2 + 1);
                directory.setInt(1, heightMinusOne2 + 1);
                this._metadata.addDirectory(directory);
                return;
            } catch (IOException e2) {
                directory.addError(e2.getMessage());
                return;
            }
        }
        if (fourCC.equals(WebpDirectory.CHUNK_VP8) && payload.length > 9) {
            RandomAccessReader reader4 = new ByteArrayReader(payload);
            reader4.setMotorolaByteOrder(false);
            try {
                if (reader4.getUInt8(3) != 157 || reader4.getUInt8(4) != 1 || reader4.getUInt8(5) != 42) {
                    return;
                }
                int width = reader4.getUInt16(6);
                int height = reader4.getUInt16(8);
                directory.setInt(2, width);
                directory.setInt(1, height);
                this._metadata.addDirectory(directory);
            } catch (IOException ex) {
                directory.addError(ex.getMessage());
            }
        }
    }

    @Override // com.drew.imaging.riff.RiffHandler
    public void addError(@NotNull String message) {
        WebpDirectory directory = new WebpDirectory();
        directory.addError(message);
        this._metadata.addDirectory(directory);
    }
}
