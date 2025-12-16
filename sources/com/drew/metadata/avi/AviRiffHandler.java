package com.drew.metadata.avi;

import com.drew.imaging.riff.RiffHandler;
import com.drew.lang.ByteArrayReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.Metadata;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/avi/AviRiffHandler.class */
public class AviRiffHandler implements RiffHandler {

    @NotNull
    private final AviDirectory _directory = new AviDirectory();

    public AviRiffHandler(@NotNull Metadata metadata) {
        metadata.addDirectory(this._directory);
    }

    @Override // com.drew.imaging.riff.RiffHandler
    public boolean shouldAcceptRiffIdentifier(@NotNull String identifier) {
        return identifier.equals(AviDirectory.FORMAT);
    }

    @Override // com.drew.imaging.riff.RiffHandler
    public boolean shouldAcceptChunk(@NotNull String fourCC) {
        return fourCC.equals(AviDirectory.CHUNK_STREAM_HEADER) || fourCC.equals(AviDirectory.CHUNK_MAIN_HEADER) || fourCC.equals(AviDirectory.CHUNK_DATETIME_ORIGINAL);
    }

    @Override // com.drew.imaging.riff.RiffHandler
    public boolean shouldAcceptList(@NotNull String fourCC) {
        return fourCC.equals(AviDirectory.LIST_HEADER) || fourCC.equals(AviDirectory.LIST_STREAM_HEADER) || fourCC.equals(AviDirectory.FORMAT);
    }

    @Override // com.drew.imaging.riff.RiffHandler
    public void processChunk(@NotNull String fourCC, @NotNull byte[] payload) {
        try {
            if (fourCC.equals(AviDirectory.CHUNK_STREAM_HEADER)) {
                ByteArrayReader reader = new ByteArrayReader(payload);
                reader.setMotorolaByteOrder(false);
                String fccType = new String(reader.getBytes(0, 4));
                String fccHandler = new String(reader.getBytes(4, 4));
                float dwScale = reader.getFloat32(20);
                float dwRate = reader.getFloat32(24);
                int dwLength = reader.getInt32(32);
                if (fccType.equals("vids")) {
                    if (!this._directory.containsTag(1)) {
                        this._directory.setDouble(1, dwRate / dwScale);
                        double duration = dwLength / (dwRate / dwScale);
                        int hours = ((int) duration) / ((int) Math.pow(60.0d, 2.0d));
                        int minutes = (((int) duration) / ((int) Math.pow(60.0d, 1.0d))) - (hours * 60);
                        int seconds = (int) Math.round((duration / Math.pow(60.0d, 0.0d)) - (minutes * 60));
                        String time = String.format("%1$02d:%2$02d:%3$02d", Integer.valueOf(hours), Integer.valueOf(minutes), Integer.valueOf(seconds));
                        this._directory.setString(3, time);
                        this._directory.setString(4, fccHandler);
                    }
                } else if (fccType.equals("auds") && !this._directory.containsTag(2)) {
                    this._directory.setDouble(2, dwRate / dwScale);
                }
            } else if (fourCC.equals(AviDirectory.CHUNK_MAIN_HEADER)) {
                ByteArrayReader reader2 = new ByteArrayReader(payload);
                reader2.setMotorolaByteOrder(false);
                int dwStreams = reader2.getInt32(24);
                int dwWidth = reader2.getInt32(32);
                int dwHeight = reader2.getInt32(36);
                this._directory.setInt(6, dwWidth);
                this._directory.setInt(7, dwHeight);
                this._directory.setInt(8, dwStreams);
            } else if (fourCC.equals(AviDirectory.CHUNK_DATETIME_ORIGINAL)) {
                String str = new ByteArrayReader(payload).getString(0, payload.length, "ASCII");
                if (str.length() == 26 && str.endsWith(String.valueOf(new char[]{'\n', 0}))) {
                    str = str.substring(0, 24);
                }
                this._directory.setString(AviDirectory.TAG_DATETIME_ORIGINAL, str);
            }
        } catch (IOException ex) {
            this._directory.addError(ex.getMessage());
        }
    }

    @Override // com.drew.imaging.riff.RiffHandler
    public void addError(@NotNull String message) {
        this._directory.addError(message);
    }
}
