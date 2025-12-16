package com.drew.imaging.quicktime;

import com.drew.lang.StreamReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.mov.QuickTimeContext;
import java.io.InputStream;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/imaging/quicktime/QuickTimeReader.class */
public class QuickTimeReader {
    private QuickTimeReader() {
    }

    public static void extract(@NotNull InputStream inputStream, @NotNull QuickTimeHandler<?> handler) {
        StreamReader reader = new StreamReader(inputStream);
        reader.setMotorolaByteOrder(true);
        QuickTimeContext context = new QuickTimeContext();
        processAtoms(reader, -1L, handler, context);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0011 A[Catch: IOException -> 0x00c0, TryCatch #0 {IOException -> 0x00c0, blocks: (B:4:0x0008, B:6:0x0011, B:8:0x0027, B:9:0x0030, B:11:0x003c, B:12:0x0045, B:14:0x004e, B:15:0x006d, B:17:0x0076, B:18:0x008f, B:20:0x009b, B:21:0x00ab), top: B:29:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void processAtoms(com.drew.lang.StreamReader r7, long r8, com.drew.imaging.quicktime.QuickTimeHandler<?> r10, com.drew.metadata.mov.QuickTimeContext r11) {
        /*
        L0:
            r0 = r8
            r1 = -1
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L11
            r0 = r7
            long r0 = r0.getPosition()     // Catch: java.io.IOException -> Lc0
            r1 = r8
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto Lbd
        L11:
            com.drew.metadata.mov.atoms.Atom r0 = new com.drew.metadata.mov.atoms.Atom     // Catch: java.io.IOException -> Lc0
            r1 = r0
            r2 = r7
            r1.<init>(r2)     // Catch: java.io.IOException -> Lc0
            r12 = r0
            r0 = r12
            long r0 = r0.size     // Catch: java.io.IOException -> Lc0
            r1 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L30
            r0 = r10
            java.lang.String r1 = "Atom size too large."
            r0.addError(r1)     // Catch: java.io.IOException -> Lc0
            goto Lbd
        L30:
            r0 = r12
            long r0 = r0.size     // Catch: java.io.IOException -> Lc0
            r1 = 8
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L45
            r0 = r10
            java.lang.String r1 = "Atom size too small."
            r0.addError(r1)     // Catch: java.io.IOException -> Lc0
            goto Lbd
        L45:
            r0 = r10
            r1 = r12
            boolean r0 = r0.shouldAcceptContainer(r1)     // Catch: java.io.IOException -> Lc0
            if (r0 == 0) goto L6d
            r0 = r7
            r1 = r12
            long r1 = r1.size     // Catch: java.io.IOException -> Lc0
            r2 = r7
            long r2 = r2.getPosition()     // Catch: java.io.IOException -> Lc0
            long r1 = r1 + r2
            r2 = 8
            long r1 = r1 - r2
            r2 = r10
            r3 = r12
            r4 = r11
            com.drew.imaging.quicktime.QuickTimeHandler r2 = r2.processContainer(r3, r4)     // Catch: java.io.IOException -> Lc0
            r3 = r11
            processAtoms(r0, r1, r2, r3)     // Catch: java.io.IOException -> Lc0
            goto Lba
        L6d:
            r0 = r10
            r1 = r12
            boolean r0 = r0.shouldAcceptAtom(r1)     // Catch: java.io.IOException -> Lc0
            if (r0 == 0) goto L8f
            r0 = r10
            r1 = r12
            r2 = r7
            r3 = r12
            long r3 = r3.size     // Catch: java.io.IOException -> Lc0
            int r3 = (int) r3     // Catch: java.io.IOException -> Lc0
            r4 = 8
            int r3 = r3 - r4
            byte[] r2 = r2.getBytes(r3)     // Catch: java.io.IOException -> Lc0
            r3 = r11
            com.drew.imaging.quicktime.QuickTimeHandler r0 = r0.processAtom(r1, r2, r3)     // Catch: java.io.IOException -> Lc0
            r10 = r0
            goto Lba
        L8f:
            r0 = r12
            long r0 = r0.size     // Catch: java.io.IOException -> Lc0
            r1 = 8
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lab
            r0 = r7
            r1 = r12
            long r1 = r1.size     // Catch: java.io.IOException -> Lc0
            r2 = 8
            long r1 = r1 - r2
            r0.skip(r1)     // Catch: java.io.IOException -> Lc0
            goto Lba
        Lab:
            r0 = r12
            long r0 = r0.size     // Catch: java.io.IOException -> Lc0
            r1 = -1
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto Lba
            goto Lbd
        Lba:
            goto L0
        Lbd:
            goto Lcb
        Lc0:
            r12 = move-exception
            r0 = r10
            r1 = r12
            java.lang.String r1 = r1.getMessage()
            r0.addError(r1)
        Lcb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.drew.imaging.quicktime.QuickTimeReader.processAtoms(com.drew.lang.StreamReader, long, com.drew.imaging.quicktime.QuickTimeHandler, com.drew.metadata.mov.QuickTimeContext):void");
    }
}
