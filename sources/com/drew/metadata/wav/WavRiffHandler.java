package com.drew.metadata.wav;

import com.drew.imaging.riff.RiffHandler;
import com.drew.lang.ByteArrayReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.Metadata;
import com.drew.metadata.MetadataException;
import java.io.IOException;
import org.apache.fontbox.ttf.OpenTypeScript;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/wav/WavRiffHandler.class */
public class WavRiffHandler implements RiffHandler {

    @NotNull
    private String _currentList = "";

    @NotNull
    private final WavDirectory _directory = new WavDirectory();

    public WavRiffHandler(@NotNull Metadata metadata) {
        metadata.addDirectory(this._directory);
    }

    @Override // com.drew.imaging.riff.RiffHandler
    public boolean shouldAcceptRiffIdentifier(@NotNull String identifier) {
        return identifier.equals(WavDirectory.FORMAT);
    }

    @Override // com.drew.imaging.riff.RiffHandler
    public boolean shouldAcceptChunk(@NotNull String fourCC) {
        return fourCC.equals(WavDirectory.CHUNK_FORMAT) || (this._currentList.equals(WavDirectory.LIST_INFO) && WavDirectory._tagIntegerMap.containsKey(fourCC)) || fourCC.equals("data");
    }

    @Override // com.drew.imaging.riff.RiffHandler
    public boolean shouldAcceptList(@NotNull String fourCC) {
        if (fourCC.equals(WavDirectory.LIST_INFO)) {
            this._currentList = WavDirectory.LIST_INFO;
            return true;
        }
        this._currentList = "";
        return false;
    }

    @Override // com.drew.imaging.riff.RiffHandler
    public void processChunk(@NotNull String fourCC, @NotNull byte[] payload) {
        try {
            if (fourCC.equals(WavDirectory.CHUNK_FORMAT)) {
                ByteArrayReader reader = new ByteArrayReader(payload);
                reader.setMotorolaByteOrder(false);
                int wFormatTag = reader.getInt16(0);
                int wChannels = reader.getInt16(2);
                int dwSamplesPerSec = reader.getInt32(4);
                int dwAvgBytesPerSec = reader.getInt32(8);
                int wBlockAlign = reader.getInt16(12);
                switch (wFormatTag) {
                    case 1:
                        int wBitsPerSample = reader.getInt16(14);
                        this._directory.setInt(6, wBitsPerSample);
                        this._directory.setString(1, WavDirectory._audioEncodingMap.get(Integer.valueOf(wFormatTag)));
                        break;
                    default:
                        if (WavDirectory._audioEncodingMap.containsKey(Integer.valueOf(wFormatTag))) {
                            this._directory.setString(1, WavDirectory._audioEncodingMap.get(Integer.valueOf(wFormatTag)));
                            break;
                        } else {
                            this._directory.setString(1, OpenTypeScript.UNKNOWN);
                            break;
                        }
                }
                this._directory.setInt(2, wChannels);
                this._directory.setInt(3, dwSamplesPerSec);
                this._directory.setInt(4, dwAvgBytesPerSec);
                this._directory.setInt(5, wBlockAlign);
            } else if (fourCC.equals("data")) {
                try {
                    if (this._directory.containsTag(4)) {
                        double duration = payload.length / this._directory.getDouble(4);
                        Integer hours = Integer.valueOf(((int) duration) / ((int) Math.pow(60.0d, 2.0d)));
                        Integer minutes = Integer.valueOf((((int) duration) / ((int) Math.pow(60.0d, 1.0d))) - (hours.intValue() * 60));
                        Integer seconds = Integer.valueOf((int) Math.round((duration / Math.pow(60.0d, 0.0d)) - (minutes.intValue() * 60)));
                        String time = String.format("%1$02d:%2$02d:%3$02d", hours, minutes, seconds);
                        this._directory.setString(16, time);
                    }
                } catch (MetadataException e) {
                    this._directory.addError("Error calculating duration: bytes per second not found");
                }
            } else if (WavDirectory._tagIntegerMap.containsKey(fourCC)) {
                this._directory.setString(WavDirectory._tagIntegerMap.get(fourCC).intValue(), new String(payload).substring(0, payload.length - 1));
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
