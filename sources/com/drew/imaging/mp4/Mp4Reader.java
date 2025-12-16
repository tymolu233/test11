package com.drew.imaging.mp4;

import com.drew.lang.StreamReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.mp4.Mp4Context;
import java.io.InputStream;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/imaging/mp4/Mp4Reader.class */
public class Mp4Reader {
    private Mp4Reader() {
    }

    public static void extract(@NotNull InputStream inputStream, @NotNull Mp4Handler<?> handler) {
        StreamReader reader = new StreamReader(inputStream);
        reader.setMotorolaByteOrder(true);
        Mp4Context context = new Mp4Context();
        processBoxes(reader, -1L, handler, context);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0011 A[Catch: IOException -> 0x00d1, TryCatch #0 {IOException -> 0x00d1, blocks: (B:4:0x0008, B:6:0x0011, B:12:0x0031, B:15:0x0040, B:18:0x0052, B:19:0x005b, B:21:0x0064, B:22:0x0082, B:24:0x008b, B:30:0x00b4, B:31:0x00c1), top: B:37:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void processBoxes(com.drew.lang.StreamReader r9, long r10, com.drew.imaging.mp4.Mp4Handler<?> r12, com.drew.metadata.mp4.Mp4Context r13) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.drew.imaging.mp4.Mp4Reader.processBoxes(com.drew.lang.StreamReader, long, com.drew.imaging.mp4.Mp4Handler, com.drew.metadata.mp4.Mp4Context):void");
    }
}
