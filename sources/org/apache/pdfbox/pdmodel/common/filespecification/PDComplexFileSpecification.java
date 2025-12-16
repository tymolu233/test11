package org.apache.pdfbox.pdmodel.common.filespecification;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/common/filespecification/PDComplexFileSpecification.class */
public class PDComplexFileSpecification extends PDFileSpecification {

    /* renamed from: fs */
    private final COSDictionary f412fs;
    private COSDictionary efDictionary;

    public PDComplexFileSpecification() {
        this.f412fs = new COSDictionary();
        this.f412fs.setItem(COSName.TYPE, (COSBase) COSName.FILESPEC);
    }

    public PDComplexFileSpecification(COSDictionary dict) {
        if (dict == null) {
            this.f412fs = new COSDictionary();
            this.f412fs.setItem(COSName.TYPE, (COSBase) COSName.FILESPEC);
        } else {
            this.f412fs = dict;
        }
    }

    @Override // org.apache.pdfbox.pdmodel.common.COSObjectable
    public COSDictionary getCOSObject() {
        return this.f412fs;
    }

    private COSDictionary getEFDictionary() {
        if (this.efDictionary == null && this.f412fs != null) {
            this.efDictionary = this.f412fs.getCOSDictionary(COSName.f320EF);
        }
        return this.efDictionary;
    }

    private COSBase getObjectFromEFDictionary(COSName key) {
        COSDictionary ef = getEFDictionary();
        if (ef != null) {
            return ef.getDictionaryObject(key);
        }
        return null;
    }

    public String getFilename() {
        String filename = getFileUnicode();
        if (filename == null) {
            filename = getFileDos();
        }
        if (filename == null) {
            filename = getFileMac();
        }
        if (filename == null) {
            filename = getFileUnix();
        }
        if (filename == null) {
            filename = getFile();
        }
        return filename;
    }

    public String getFileUnicode() {
        return this.f412fs.getString(COSName.f381UF);
    }

    public void setFileUnicode(String file) {
        this.f412fs.setString(COSName.f381UF, file);
    }

    @Override // org.apache.pdfbox.pdmodel.common.filespecification.PDFileSpecification
    public String getFile() {
        return this.f412fs.getString(COSName.f321F);
    }

    @Override // org.apache.pdfbox.pdmodel.common.filespecification.PDFileSpecification
    public void setFile(String file) {
        this.f412fs.setString(COSName.f321F, file);
    }

    public String getFileDos() {
        return this.f412fs.getString(COSName.DOS);
    }

    @Deprecated
    public void setFileDos(String file) {
        this.f412fs.setString(COSName.DOS, file);
    }

    public String getFileMac() {
        return this.f412fs.getString(COSName.MAC);
    }

    @Deprecated
    public void setFileMac(String file) {
        this.f412fs.setString(COSName.MAC, file);
    }

    public String getFileUnix() {
        return this.f412fs.getString(COSName.UNIX);
    }

    @Deprecated
    public void setFileUnix(String file) {
        this.f412fs.setString(COSName.UNIX, file);
    }

    public void setVolatile(boolean fileIsVolatile) {
        this.f412fs.setBoolean(COSName.f382V, fileIsVolatile);
    }

    public boolean isVolatile() {
        return this.f412fs.getBoolean(COSName.f382V, false);
    }

    public PDEmbeddedFile getEmbeddedFile() {
        COSBase base = getObjectFromEFDictionary(COSName.f321F);
        if (base instanceof COSStream) {
            return new PDEmbeddedFile((COSStream) base);
        }
        return null;
    }

    public void setEmbeddedFile(PDEmbeddedFile file) {
        COSDictionary ef = getEFDictionary();
        if (ef == null && file != null) {
            ef = new COSDictionary();
            this.f412fs.setItem(COSName.f320EF, (COSBase) ef);
        }
        if (ef != null) {
            ef.setItem(COSName.f321F, file);
        }
    }

    public PDEmbeddedFile getEmbeddedFileDos() {
        COSBase base = getObjectFromEFDictionary(COSName.DOS);
        if (base instanceof COSStream) {
            return new PDEmbeddedFile((COSStream) base);
        }
        return null;
    }

    @Deprecated
    public void setEmbeddedFileDos(PDEmbeddedFile file) {
        COSDictionary ef = getEFDictionary();
        if (ef == null && file != null) {
            ef = new COSDictionary();
            this.f412fs.setItem(COSName.f320EF, (COSBase) ef);
        }
        if (ef != null) {
            ef.setItem(COSName.DOS, file);
        }
    }

    public PDEmbeddedFile getEmbeddedFileMac() {
        COSBase base = getObjectFromEFDictionary(COSName.MAC);
        if (base instanceof COSStream) {
            return new PDEmbeddedFile((COSStream) base);
        }
        return null;
    }

    @Deprecated
    public void setEmbeddedFileMac(PDEmbeddedFile file) {
        COSDictionary ef = getEFDictionary();
        if (ef == null && file != null) {
            ef = new COSDictionary();
            this.f412fs.setItem(COSName.f320EF, (COSBase) ef);
        }
        if (ef != null) {
            ef.setItem(COSName.MAC, file);
        }
    }

    public PDEmbeddedFile getEmbeddedFileUnix() {
        COSBase base = getObjectFromEFDictionary(COSName.UNIX);
        if (base instanceof COSStream) {
            return new PDEmbeddedFile((COSStream) base);
        }
        return null;
    }

    @Deprecated
    public void setEmbeddedFileUnix(PDEmbeddedFile file) {
        COSDictionary ef = getEFDictionary();
        if (ef == null && file != null) {
            ef = new COSDictionary();
            this.f412fs.setItem(COSName.f320EF, (COSBase) ef);
        }
        if (ef != null) {
            ef.setItem(COSName.UNIX, file);
        }
    }

    public PDEmbeddedFile getEmbeddedFileUnicode() {
        COSBase base = getObjectFromEFDictionary(COSName.f381UF);
        if (base instanceof COSStream) {
            return new PDEmbeddedFile((COSStream) base);
        }
        return null;
    }

    public void setEmbeddedFileUnicode(PDEmbeddedFile file) {
        COSDictionary ef = getEFDictionary();
        if (ef == null && file != null) {
            ef = new COSDictionary();
            this.f412fs.setItem(COSName.f320EF, (COSBase) ef);
        }
        if (ef != null) {
            ef.setItem(COSName.f381UF, file);
        }
    }

    public void setFileDescription(String description) {
        this.f412fs.setString(COSName.DESC, description);
    }

    public String getFileDescription() {
        return this.f412fs.getString(COSName.DESC);
    }
}
