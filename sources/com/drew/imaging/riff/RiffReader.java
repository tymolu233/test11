package com.drew.imaging.riff;

import com.drew.lang.SequentialReader;
import com.drew.lang.annotations.NotNull;
import java.io.IOException;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/imaging/riff/RiffReader.class */
public class RiffReader {
    public void processRiff(@NotNull SequentialReader reader, @NotNull RiffHandler handler) throws RiffProcessingException, IOException {
        reader.setMotorolaByteOrder(false);
        String fileFourCC = reader.getString(4);
        if (!fileFourCC.equals("RIFF")) {
            throw new RiffProcessingException("Invalid RIFF header: " + fileFourCC);
        }
        int fileSize = reader.getInt32();
        String identifier = reader.getString(4);
        int sizeLeft = fileSize - 4;
        if (!handler.shouldAcceptRiffIdentifier(identifier)) {
            return;
        }
        processChunks(reader, sizeLeft, handler);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0023, code lost:
    
        r9.addError("Invalid chunk size: " + r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void processChunks(com.drew.lang.SequentialReader r7, int r8, com.drew.imaging.riff.RiffHandler r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.drew.imaging.riff.RiffReader.processChunks(com.drew.lang.SequentialReader, int, com.drew.imaging.riff.RiffHandler):void");
    }
}
