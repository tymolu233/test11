package com.drew.imaging.mp3;

import com.drew.imaging.FileType;
import com.drew.imaging.TypeChecker;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/imaging/mp3/MpegAudioTypeChecker.class */
public class MpegAudioTypeChecker implements TypeChecker {
    @Override // com.drew.imaging.TypeChecker
    public int getByteCount() {
        return 3;
    }

    @Override // com.drew.imaging.TypeChecker
    public FileType checkType(byte[] bytes) {
        if (bytes[0] != -1 || (bytes[1] & 224) != 224) {
            return FileType.Unknown;
        }
        int version = (bytes[1] >> 3) & 3;
        if (version == 1) {
            return FileType.Unknown;
        }
        int layerDescription = (bytes[1] >> 1) & 3;
        if (layerDescription == 0) {
            return FileType.Unknown;
        }
        int bitrateIndex = bytes[2] >> 4;
        if (bitrateIndex == 15) {
            return FileType.Unknown;
        }
        return FileType.Mp3;
    }
}
