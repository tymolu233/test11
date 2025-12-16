package com.drew.imaging;

import com.drew.imaging.mp3.MpegAudioTypeChecker;
import com.drew.imaging.quicktime.QuickTimeTypeChecker;
import com.drew.imaging.riff.RiffTypeChecker;
import com.drew.lang.ByteTrie;
import com.drew.lang.annotations.NotNull;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/imaging/FileTypeDetector.class */
public class FileTypeDetector {
    private static final ByteTrie<FileType> _root;
    private static final TypeChecker[] _fixedCheckers;
    private static final int _bytesNeeded;
    static final /* synthetic */ boolean $assertionsDisabled;

    /* JADX WARN: Type inference failed for: r2v10, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v12, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v14, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v16, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v18, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v20, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v22, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v24, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v26, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v28, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v30, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v32, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v34, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v36, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v38, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v4, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v40, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v42, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v44, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v46, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v48, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v50, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v52, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v54, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v56, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v58, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v6, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v60, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v62, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v64, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v66, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v68, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v70, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v72, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v74, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v76, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v78, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v8, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v80, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v82, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v84, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v86, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v88, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v90, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v92, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v94, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r2v96, types: [byte[], byte[][]] */
    static {
        $assertionsDisabled = !FileTypeDetector.class.desiredAssertionStatus();
        _fixedCheckers = new TypeChecker[]{new QuickTimeTypeChecker(), new RiffTypeChecker(), new MpegAudioTypeChecker()};
        _root = new ByteTrie<>();
        _root.setDefaultValue(FileType.Unknown);
        _root.addPath(FileType.Jpeg, new byte[]{new byte[]{-1, -40}});
        _root.addPath(FileType.Tiff, new byte[]{"II".getBytes(), new byte[]{42, 0}});
        _root.addPath(FileType.Tiff, new byte[]{"MM".getBytes(), new byte[]{0, 42}});
        _root.addPath(FileType.Psd, new byte[]{"8BPS".getBytes()});
        _root.addPath(FileType.Png, new byte[]{new byte[]{-119, 80, 78, 71, 13, 10, 26, 10, 0, 0, 0, 13, 73, 72, 68, 82}});
        _root.addPath(FileType.Bmp, new byte[]{"BM".getBytes()});
        _root.addPath(FileType.Bmp, new byte[]{"BA".getBytes()});
        _root.addPath(FileType.Bmp, new byte[]{"CI".getBytes()});
        _root.addPath(FileType.Bmp, new byte[]{"CP".getBytes()});
        _root.addPath(FileType.Bmp, new byte[]{"IC".getBytes()});
        _root.addPath(FileType.Bmp, new byte[]{"PT".getBytes()});
        _root.addPath(FileType.Gif, new byte[]{"GIF87a".getBytes()});
        _root.addPath(FileType.Gif, new byte[]{"GIF89a".getBytes()});
        _root.addPath(FileType.Ico, new byte[]{new byte[]{0, 0, 1, 0}});
        _root.addPath(FileType.Pcx, new byte[]{new byte[]{10, 0, 1}});
        _root.addPath(FileType.Pcx, new byte[]{new byte[]{10, 2, 1}});
        _root.addPath(FileType.Pcx, new byte[]{new byte[]{10, 3, 1}});
        _root.addPath(FileType.Pcx, new byte[]{new byte[]{10, 5, 1}});
        _root.addPath(FileType.Arw, new byte[]{"II".getBytes(), new byte[]{42, 0, 8, 0}});
        _root.addPath(FileType.Crw, new byte[]{"II".getBytes(), new byte[]{26, 0, 0, 0}, "HEAPCCDR".getBytes()});
        _root.addPath(FileType.Cr2, new byte[]{"II".getBytes(), new byte[]{42, 0, 16, 0, 0, 0, 67, 82}});
        _root.addPath(FileType.Orf, new byte[]{"IIRO".getBytes(), new byte[]{8, 0}});
        _root.addPath(FileType.Orf, new byte[]{"MMOR".getBytes(), new byte[]{0, 0}});
        _root.addPath(FileType.Orf, new byte[]{"IIRS".getBytes(), new byte[]{8, 0}});
        _root.addPath(FileType.Raf, new byte[]{"FUJIFILMCCD-RAW".getBytes()});
        _root.addPath(FileType.Rw2, new byte[]{"II".getBytes(), new byte[]{85, 0}});
        _root.addPath(FileType.Eps, new byte[]{"%!PS".getBytes()});
        _root.addPath(FileType.Eps, new byte[]{new byte[]{-59, -48, -45, -58}});
        _root.addPath(FileType.Aac, new byte[]{new byte[]{-1, -15}});
        _root.addPath(FileType.Aac, new byte[]{new byte[]{-1, -7}});
        _root.addPath(FileType.Asf, new byte[]{new byte[]{48, 38, -78, 117, -114, 102, -49, 17, -90, -39, 0, -86, 0, 98, -50, 108}});
        _root.addPath(FileType.Cfbf, new byte[]{new byte[]{-48, -49, 17, -32, -95, -79, 26, -31, 0}});
        _root.addPath(FileType.Flv, new byte[]{new byte[]{70, 76, 86}});
        _root.addPath(FileType.Indd, new byte[]{new byte[]{6, 6, -19, -11, -40, 29, 70, -27, -67, 49, -17, -25, -2, 116, -73, 29}});
        _root.addPath(FileType.Mxf, new byte[]{new byte[]{6, 14, 43, 52, 2, 5, 1, 1, 13, 1, 2, 1, 1, 2}});
        _root.addPath(FileType.Qxp, new byte[]{new byte[]{0, 0, 73, 73, 88, 80, 82, 51}});
        _root.addPath(FileType.Qxp, new byte[]{new byte[]{0, 0, 77, 77, 88, 80, 82, 51}});
        _root.addPath(FileType.Ram, new byte[]{new byte[]{114, 116, 115, 112, 58, 47, 47}});
        _root.addPath(FileType.Rtf, new byte[]{new byte[]{123, 92, 114, 116, 102, 49}});
        _root.addPath(FileType.Sit, new byte[]{new byte[]{83, 73, 84, 33, 0}});
        _root.addPath(FileType.Sit, new byte[]{new byte[]{83, 116, 117, 102, 102, 73, 116, 32, 40, 99, 41, 49, 57, 57, 55, 45}});
        _root.addPath(FileType.Sitx, new byte[]{new byte[]{83, 116, 117, 102, 102, 73, 116, 33}});
        _root.addPath(FileType.Swf, new byte[]{"CWS".getBytes()});
        _root.addPath(FileType.Swf, new byte[]{"FWS".getBytes()});
        _root.addPath(FileType.Swf, new byte[]{"ZWS".getBytes()});
        _root.addPath(FileType.Vob, new byte[]{new byte[]{0, 0, 1, -70}});
        _root.addPath(FileType.Zip, new byte[]{"PK".getBytes()});
        int bytesNeeded = _root.getMaxDepth();
        for (TypeChecker fixedChecker : _fixedCheckers) {
            if (fixedChecker.getByteCount() > bytesNeeded) {
                bytesNeeded = fixedChecker.getByteCount();
            }
        }
        _bytesNeeded = bytesNeeded;
    }

    private FileTypeDetector() throws Exception {
        throw new Exception("Not intended for instantiation");
    }

    @NotNull
    public static FileType detectFileType(@NotNull InputStream inputStream) throws IOException {
        int bytesRead;
        if (!inputStream.markSupported()) {
            throw new IOException("Stream must support mark/reset");
        }
        inputStream.mark(_bytesNeeded);
        byte[] bytes = new byte[_bytesNeeded];
        int offset = 0;
        int count = _bytesNeeded;
        while (count != 0 && (bytesRead = inputStream.read(bytes, offset, count)) != -1) {
            count -= bytesRead;
            offset += bytesRead;
        }
        inputStream.reset();
        FileType fileType = _root.find(bytes, 0, offset);
        if (!$assertionsDisabled && fileType == null) {
            throw new AssertionError();
        }
        if (fileType == FileType.Unknown) {
            for (TypeChecker checker : _fixedCheckers) {
                fileType = checker.checkType(bytes);
                if (fileType != FileType.Unknown) {
                    return fileType;
                }
            }
        }
        return fileType;
    }
}
