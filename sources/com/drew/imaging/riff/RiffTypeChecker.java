package com.drew.imaging.riff;

import com.drew.imaging.FileType;
import com.drew.imaging.TypeChecker;
import com.drew.metadata.avi.AviDirectory;
import com.drew.metadata.wav.WavDirectory;
import com.drew.metadata.webp.WebpDirectory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/imaging/riff/RiffTypeChecker.class */
public class RiffTypeChecker implements TypeChecker {
    @Override // com.drew.imaging.TypeChecker
    public int getByteCount() {
        return 12;
    }

    @Override // com.drew.imaging.TypeChecker
    public FileType checkType(byte[] bytes) {
        String firstFour = new String(bytes, 0, 4);
        if (!firstFour.equals("RIFF")) {
            return FileType.Unknown;
        }
        String fourCC = new String(bytes, 8, 4);
        if (fourCC.equals(WavDirectory.FORMAT)) {
            return FileType.Wav;
        }
        if (fourCC.equals(AviDirectory.FORMAT)) {
            return FileType.Avi;
        }
        if (fourCC.equals(WebpDirectory.FORMAT)) {
            return FileType.WebP;
        }
        return FileType.Riff;
    }
}
