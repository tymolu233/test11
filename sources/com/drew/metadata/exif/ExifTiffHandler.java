package com.drew.metadata.exif;

import com.drew.imaging.ImageProcessingException;
import com.drew.imaging.jpeg.JpegMetadataReader;
import com.drew.imaging.jpeg.JpegProcessingException;
import com.drew.imaging.tiff.TiffProcessingException;
import com.drew.imaging.tiff.TiffReader;
import com.drew.lang.BufferBoundsException;
import com.drew.lang.ByteArrayReader;
import com.drew.lang.Charsets;
import com.drew.lang.RandomAccessReader;
import com.drew.lang.SequentialByteArrayReader;
import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.StringValue;
import com.drew.metadata.apple.AppleRunTimeReader;
import com.drew.metadata.exif.makernotes.AppleMakernoteDirectory;
import com.drew.metadata.exif.makernotes.CanonMakernoteDirectory;
import com.drew.metadata.exif.makernotes.CasioType1MakernoteDirectory;
import com.drew.metadata.exif.makernotes.CasioType2MakernoteDirectory;
import com.drew.metadata.exif.makernotes.FujifilmMakernoteDirectory;
import com.drew.metadata.exif.makernotes.KodakMakernoteDirectory;
import com.drew.metadata.exif.makernotes.KyoceraMakernoteDirectory;
import com.drew.metadata.exif.makernotes.LeicaMakernoteDirectory;
import com.drew.metadata.exif.makernotes.LeicaType5MakernoteDirectory;
import com.drew.metadata.exif.makernotes.NikonPictureControl1Directory;
import com.drew.metadata.exif.makernotes.NikonPictureControl2Directory;
import com.drew.metadata.exif.makernotes.NikonType1MakernoteDirectory;
import com.drew.metadata.exif.makernotes.NikonType2MakernoteDirectory;
import com.drew.metadata.exif.makernotes.OlympusCameraSettingsMakernoteDirectory;
import com.drew.metadata.exif.makernotes.OlympusEquipmentMakernoteDirectory;
import com.drew.metadata.exif.makernotes.OlympusFocusInfoMakernoteDirectory;
import com.drew.metadata.exif.makernotes.OlympusImageProcessingMakernoteDirectory;
import com.drew.metadata.exif.makernotes.OlympusMakernoteDirectory;
import com.drew.metadata.exif.makernotes.OlympusRawDevelopment2MakernoteDirectory;
import com.drew.metadata.exif.makernotes.OlympusRawDevelopmentMakernoteDirectory;
import com.drew.metadata.exif.makernotes.OlympusRawInfoMakernoteDirectory;
import com.drew.metadata.exif.makernotes.PanasonicMakernoteDirectory;
import com.drew.metadata.exif.makernotes.PentaxMakernoteDirectory;
import com.drew.metadata.exif.makernotes.ReconyxHyperFire2MakernoteDirectory;
import com.drew.metadata.exif.makernotes.ReconyxHyperFireMakernoteDirectory;
import com.drew.metadata.exif.makernotes.ReconyxUltraFireMakernoteDirectory;
import com.drew.metadata.exif.makernotes.RicohMakernoteDirectory;
import com.drew.metadata.exif.makernotes.SamsungType2MakernoteDirectory;
import com.drew.metadata.exif.makernotes.SanyoMakernoteDirectory;
import com.drew.metadata.exif.makernotes.SigmaMakernoteDirectory;
import com.drew.metadata.exif.makernotes.SonyTag9050bDirectory;
import com.drew.metadata.exif.makernotes.SonyType1MakernoteDirectory;
import com.drew.metadata.exif.makernotes.SonyType6MakernoteDirectory;
import com.drew.metadata.icc.IccReader;
import com.drew.metadata.iptc.IptcReader;
import com.drew.metadata.photoshop.PhotoshopReader;
import com.drew.metadata.tiff.DirectoryTiffHandler;
import com.drew.metadata.xmp.XmpReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Set;
import org.springframework.asm.Opcodes;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/exif/ExifTiffHandler.class */
public class ExifTiffHandler extends DirectoryTiffHandler {
    private final int _exifStartOffset;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !ExifTiffHandler.class.desiredAssertionStatus();
    }

    public ExifTiffHandler(@NotNull Metadata metadata, @Nullable Directory parentDirectory, int exifStartOffset) {
        super(metadata, parentDirectory);
        this._exifStartOffset = exifStartOffset;
    }

    @Override // com.drew.imaging.tiff.TiffHandler
    public void setTiffMarker(int marker) throws TiffProcessingException {
        switch (marker) {
            case 42:
            case 20306:
            case 21330:
                pushDirectory(ExifIFD0Directory.class);
                return;
            case Opcodes.CASTORE /* 85 */:
                pushDirectory(PanasonicRawIFD0Directory.class);
                return;
            default:
                throw new TiffProcessingException(String.format("Unexpected TIFF marker: 0x%X", Integer.valueOf(marker)));
        }
    }

    @Override // com.drew.imaging.tiff.TiffHandler
    public boolean tryEnterSubIfd(int tagId) {
        if (tagId == 330) {
            pushDirectory(ExifSubIFDDirectory.class);
            return true;
        }
        if ((this._currentDirectory instanceof ExifIFD0Directory) || (this._currentDirectory instanceof PanasonicRawIFD0Directory)) {
            if (tagId == 34665) {
                pushDirectory(ExifSubIFDDirectory.class);
                return true;
            }
            if (tagId == 34853) {
                pushDirectory(GpsDirectory.class);
                return true;
            }
            return false;
        }
        if (this._currentDirectory instanceof ExifSubIFDDirectory) {
            if (tagId == 40965) {
                pushDirectory(ExifInteropDirectory.class);
                return true;
            }
            return false;
        }
        if (this._currentDirectory instanceof OlympusMakernoteDirectory) {
            switch (tagId) {
                case 8208:
                    pushDirectory(OlympusEquipmentMakernoteDirectory.class);
                    break;
                case 8224:
                    pushDirectory(OlympusCameraSettingsMakernoteDirectory.class);
                    break;
                case OlympusMakernoteDirectory.TAG_RAW_DEVELOPMENT /* 8240 */:
                    pushDirectory(OlympusRawDevelopmentMakernoteDirectory.class);
                    break;
                case OlympusMakernoteDirectory.TAG_RAW_DEVELOPMENT_2 /* 8241 */:
                    pushDirectory(OlympusRawDevelopment2MakernoteDirectory.class);
                    break;
                case OlympusMakernoteDirectory.TAG_IMAGE_PROCESSING /* 8256 */:
                    pushDirectory(OlympusImageProcessingMakernoteDirectory.class);
                    break;
                case OlympusMakernoteDirectory.TAG_FOCUS_INFO /* 8272 */:
                    pushDirectory(OlympusFocusInfoMakernoteDirectory.class);
                    break;
                case 12288:
                    pushDirectory(OlympusRawInfoMakernoteDirectory.class);
                    break;
                case 16384:
                    pushDirectory(OlympusMakernoteDirectory.class);
                    break;
            }
            return true;
        }
        return false;
    }

    @Override // com.drew.imaging.tiff.TiffHandler
    public boolean hasFollowerIfd() {
        if ((this._currentDirectory instanceof ExifIFD0Directory) || (this._currentDirectory instanceof ExifImageDirectory)) {
            if (this._currentDirectory.containsTag(ExifDirectoryBase.TAG_PAGE_NUMBER)) {
                pushDirectory(ExifImageDirectory.class);
                return true;
            }
            pushDirectory(new ExifThumbnailDirectory(this._exifStartOffset));
            return true;
        }
        if (this._currentDirectory instanceof ExifThumbnailDirectory) {
            return true;
        }
        return false;
    }

    @Override // com.drew.imaging.tiff.TiffHandler
    @Nullable
    public Long tryCustomProcessFormat(int tagId, int formatCode, long componentCount) {
        if (formatCode == 13) {
            return Long.valueOf(componentCount * 4);
        }
        if (formatCode == 0) {
            return 0L;
        }
        return null;
    }

    @Override // com.drew.imaging.tiff.TiffHandler
    public boolean customProcessTag(int tagOffset, @NotNull Set<Integer> processedIfdOffsets, int tiffHeaderOffset, @NotNull RandomAccessReader reader, int tagId, int byteCount) throws ImageProcessingException, IOException, NumberFormatException {
        if (!$assertionsDisabled && this._currentDirectory == null) {
            throw new AssertionError();
        }
        if (tagId == 0) {
            if (this._currentDirectory.containsTag(tagId)) {
                return false;
            }
            if (byteCount == 0) {
                return true;
            }
        }
        if (tagId == 37500 && (this._currentDirectory instanceof ExifSubIFDDirectory)) {
            return processMakernote(tagOffset, processedIfdOffsets, tiffHeaderOffset, reader);
        }
        if (tagId == 33723 && (this._currentDirectory instanceof ExifIFD0Directory)) {
            if (reader.getInt8(tagOffset) == 28) {
                byte[] iptcBytes = reader.getBytes(tagOffset, byteCount);
                new IptcReader().extract(new SequentialByteArrayReader(iptcBytes), this._metadata, iptcBytes.length, this._currentDirectory);
                return true;
            }
            return false;
        }
        if (tagId == 34675) {
            byte[] iccBytes = reader.getBytes(tagOffset, byteCount);
            new IccReader().extract(new ByteArrayReader(iccBytes), this._metadata, this._currentDirectory);
            return true;
        }
        if (tagId == 34377 && (this._currentDirectory instanceof ExifIFD0Directory)) {
            byte[] photoshopBytes = reader.getBytes(tagOffset, byteCount);
            new PhotoshopReader().extract(new SequentialByteArrayReader(photoshopBytes), byteCount, this._metadata, this._currentDirectory);
            return true;
        }
        if (tagId == 700 && ((this._currentDirectory instanceof ExifIFD0Directory) || (this._currentDirectory instanceof ExifSubIFDDirectory))) {
            new XmpReader().extract(reader.getNullTerminatedBytes(tagOffset, byteCount), this._metadata, this._currentDirectory);
            return true;
        }
        if (tagId == 3 && (this._currentDirectory instanceof AppleMakernoteDirectory)) {
            byte[] bytes = reader.getBytes(tagOffset, byteCount);
            new AppleRunTimeReader().extract(bytes, this._metadata, this._currentDirectory);
            return true;
        }
        if (handlePrintIM(this._currentDirectory, tagId)) {
            PrintIMDirectory printIMDirectory = new PrintIMDirectory();
            printIMDirectory.setParent(this._currentDirectory);
            this._metadata.addDirectory(printIMDirectory);
            processPrintIM(printIMDirectory, tagOffset, reader, byteCount);
            return true;
        }
        if (this._currentDirectory instanceof OlympusMakernoteDirectory) {
            switch (tagId) {
                case 8208:
                    pushDirectory(OlympusEquipmentMakernoteDirectory.class);
                    TiffReader.processIfd(this, reader, processedIfdOffsets, tagOffset, tiffHeaderOffset);
                    return true;
                case 8224:
                    pushDirectory(OlympusCameraSettingsMakernoteDirectory.class);
                    TiffReader.processIfd(this, reader, processedIfdOffsets, tagOffset, tiffHeaderOffset);
                    return true;
                case OlympusMakernoteDirectory.TAG_RAW_DEVELOPMENT /* 8240 */:
                    pushDirectory(OlympusRawDevelopmentMakernoteDirectory.class);
                    TiffReader.processIfd(this, reader, processedIfdOffsets, tagOffset, tiffHeaderOffset);
                    return true;
                case OlympusMakernoteDirectory.TAG_RAW_DEVELOPMENT_2 /* 8241 */:
                    pushDirectory(OlympusRawDevelopment2MakernoteDirectory.class);
                    TiffReader.processIfd(this, reader, processedIfdOffsets, tagOffset, tiffHeaderOffset);
                    return true;
                case OlympusMakernoteDirectory.TAG_IMAGE_PROCESSING /* 8256 */:
                    pushDirectory(OlympusImageProcessingMakernoteDirectory.class);
                    TiffReader.processIfd(this, reader, processedIfdOffsets, tagOffset, tiffHeaderOffset);
                    return true;
                case OlympusMakernoteDirectory.TAG_FOCUS_INFO /* 8272 */:
                    pushDirectory(OlympusFocusInfoMakernoteDirectory.class);
                    TiffReader.processIfd(this, reader, processedIfdOffsets, tagOffset, tiffHeaderOffset);
                    return true;
                case 12288:
                    pushDirectory(OlympusRawInfoMakernoteDirectory.class);
                    TiffReader.processIfd(this, reader, processedIfdOffsets, tagOffset, tiffHeaderOffset);
                    return true;
                case 16384:
                    pushDirectory(OlympusMakernoteDirectory.class);
                    TiffReader.processIfd(this, reader, processedIfdOffsets, tagOffset, tiffHeaderOffset);
                    return true;
            }
        }
        if (this._currentDirectory instanceof PanasonicRawIFD0Directory) {
            switch (tagId) {
                case 19:
                    PanasonicRawWbInfoDirectory dirWbInfo = new PanasonicRawWbInfoDirectory();
                    dirWbInfo.setParent(this._currentDirectory);
                    this._metadata.addDirectory(dirWbInfo);
                    processBinary(dirWbInfo, tagOffset, reader, byteCount, false, 2);
                    return true;
                case 39:
                    PanasonicRawWbInfo2Directory dirWbInfo2 = new PanasonicRawWbInfo2Directory();
                    dirWbInfo2.setParent(this._currentDirectory);
                    this._metadata.addDirectory(dirWbInfo2);
                    processBinary(dirWbInfo2, tagOffset, reader, byteCount, false, 3);
                    return true;
                case 281:
                    PanasonicRawDistortionDirectory dirDistort = new PanasonicRawDistortionDirectory();
                    dirDistort.setParent(this._currentDirectory);
                    this._metadata.addDirectory(dirDistort);
                    processBinary(dirDistort, tagOffset, reader, byteCount, true, 1);
                    return true;
            }
        }
        if (tagId == 46 && (this._currentDirectory instanceof PanasonicRawIFD0Directory)) {
            byte[] jpegrawbytes = reader.getBytes(tagOffset, byteCount);
            ByteArrayInputStream jpegmem = new ByteArrayInputStream(jpegrawbytes);
            try {
                Metadata jpegDirectory = JpegMetadataReader.readMetadata(jpegmem);
                for (Directory directory : jpegDirectory.getDirectories()) {
                    directory.setParent(this._currentDirectory);
                    this._metadata.addDirectory(directory);
                }
                return true;
            } catch (JpegProcessingException e) {
                this._currentDirectory.addError("Error processing JpgFromRaw: " + e.getMessage());
            } catch (IOException e2) {
                this._currentDirectory.addError("Error reading JpgFromRaw: " + e2.getMessage());
            }
        }
        if ((this._currentDirectory instanceof SonyType1MakernoteDirectory) && tagId == 36944) {
            byte[] bytes2 = reader.getBytes(tagOffset, byteCount);
            SonyTag9050bDirectory directory2 = SonyTag9050bDirectory.read(bytes2);
            directory2.setParent(this._currentDirectory);
            this._metadata.addDirectory(directory2);
            return true;
        }
        if (this._currentDirectory instanceof NikonType2MakernoteDirectory) {
            if (tagId == 35 || tagId == 189) {
                if (byteCount == 58) {
                    byte[] bytes3 = reader.getBytes(tagOffset, byteCount);
                    NikonPictureControl1Directory directory3 = NikonPictureControl1Directory.read(bytes3);
                    directory3.setParent(this._currentDirectory);
                    this._metadata.addDirectory(directory3);
                    return true;
                }
                if (byteCount == 68) {
                    byte[] bytes4 = reader.getBytes(tagOffset, byteCount);
                    NikonPictureControl2Directory directory4 = NikonPictureControl2Directory.read(bytes4);
                    directory4.setParent(this._currentDirectory);
                    this._metadata.addDirectory(directory4);
                    return true;
                }
                if (byteCount == 74) {
                }
                return false;
            }
            return false;
        }
        return false;
    }

    private static void processBinary(@NotNull Directory directory, int tagValueOffset, @NotNull RandomAccessReader reader, int byteCount, Boolean isSigned, int arrayLength) throws IOException {
        int i = 0;
        while (i < byteCount) {
            if (directory.hasTagName(i)) {
                if (i < byteCount - 1 && directory.hasTagName(i + 1)) {
                    if (isSigned.booleanValue()) {
                        directory.setObject(i, Short.valueOf(reader.getInt16(tagValueOffset + (i * 2))));
                    } else {
                        directory.setObject(i, Integer.valueOf(reader.getUInt16(tagValueOffset + (i * 2))));
                    }
                } else {
                    if (isSigned.booleanValue()) {
                        short[] val = new short[arrayLength];
                        for (int j = 0; j < val.length; j++) {
                            val[j] = reader.getInt16(tagValueOffset + ((i + j) * 2));
                        }
                        directory.setObjectArray(i, val);
                    } else {
                        int[] val2 = new int[arrayLength];
                        for (int j2 = 0; j2 < val2.length; j2++) {
                            val2[j2] = reader.getUInt16(tagValueOffset + ((i + j2) * 2));
                        }
                        directory.setObjectArray(i, val2);
                    }
                    i += arrayLength - 1;
                }
            }
            i++;
        }
    }

    @NotNull
    private static String getReaderString(@NotNull RandomAccessReader reader, int makernoteOffset, int bytesRequested) throws IOException {
        try {
            return reader.getString(makernoteOffset, bytesRequested, Charsets.UTF_8);
        } catch (BufferBoundsException e) {
            return "";
        }
    }

    private boolean processMakernote(int makernoteOffset, @NotNull Set<Integer> processedIfdOffsets, int tiffHeaderOffset, @NotNull RandomAccessReader reader) throws IOException {
        if (!$assertionsDisabled && this._currentDirectory == null) {
            throw new AssertionError();
        }
        Directory ifd0Directory = this._metadata.getFirstDirectoryOfType(ExifIFD0Directory.class);
        String cameraMake = ifd0Directory == null ? null : ifd0Directory.getString(271);
        String firstTwoChars = getReaderString(reader, makernoteOffset, 2);
        String firstThreeChars = getReaderString(reader, makernoteOffset, 3);
        String firstFourChars = getReaderString(reader, makernoteOffset, 4);
        String firstFiveChars = getReaderString(reader, makernoteOffset, 5);
        String firstSixChars = getReaderString(reader, makernoteOffset, 6);
        String firstSevenChars = getReaderString(reader, makernoteOffset, 7);
        String firstEightChars = getReaderString(reader, makernoteOffset, 8);
        String firstNineChars = getReaderString(reader, makernoteOffset, 9);
        String firstTenChars = getReaderString(reader, makernoteOffset, 10);
        String firstTwelveChars = getReaderString(reader, makernoteOffset, 12);
        boolean byteOrderBefore = reader.isMotorolaByteOrder();
        if ("OLYMP��".equals(firstSixChars) || "EPSON".equals(firstFiveChars) || "AGFA".equals(firstFourChars)) {
            pushDirectory(OlympusMakernoteDirectory.class);
            TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset + 8, tiffHeaderOffset);
        } else if ("OLYMPUS��II".equals(firstTenChars)) {
            pushDirectory(OlympusMakernoteDirectory.class);
            TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset + 12, makernoteOffset);
        } else if (cameraMake != null && cameraMake.toUpperCase().startsWith("MINOLTA")) {
            pushDirectory(OlympusMakernoteDirectory.class);
            TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset, tiffHeaderOffset);
        } else if (cameraMake != null && cameraMake.trim().toUpperCase().startsWith("NIKON")) {
            if ("Nikon".equals(firstFiveChars)) {
                switch (reader.getUInt8(makernoteOffset + 6)) {
                    case 1:
                        pushDirectory(NikonType1MakernoteDirectory.class);
                        TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset + 8, tiffHeaderOffset);
                        break;
                    case 2:
                        pushDirectory(NikonType2MakernoteDirectory.class);
                        TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset + 18, makernoteOffset + 10);
                        break;
                    default:
                        this._currentDirectory.addError("Unsupported Nikon makernote data ignored.");
                        break;
                }
            } else {
                pushDirectory(NikonType2MakernoteDirectory.class);
                TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset, tiffHeaderOffset);
            }
        } else if ("SONY CAM".equals(firstEightChars) || "SONY DSC".equals(firstEightChars)) {
            pushDirectory(SonyType1MakernoteDirectory.class);
            TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset + 12, tiffHeaderOffset);
        } else if (cameraMake != null && cameraMake.startsWith("SONY") && !Arrays.equals(reader.getBytes(makernoteOffset, 2), new byte[]{1, 0})) {
            pushDirectory(SonyType1MakernoteDirectory.class);
            TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset, tiffHeaderOffset);
        } else if ("SEMC MS����������".equals(firstTwelveChars)) {
            reader.setMotorolaByteOrder(true);
            pushDirectory(SonyType6MakernoteDirectory.class);
            TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset + 20, tiffHeaderOffset);
        } else if ("SIGMA������".equals(firstEightChars) || "FOVEON����".equals(firstEightChars)) {
            pushDirectory(SigmaMakernoteDirectory.class);
            TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset + 10, tiffHeaderOffset);
        } else if ("KDK".equals(firstThreeChars)) {
            reader.setMotorolaByteOrder(firstSevenChars.equals("KDK INFO"));
            KodakMakernoteDirectory directory = new KodakMakernoteDirectory();
            this._metadata.addDirectory(directory);
            processKodakMakernote(directory, makernoteOffset, reader);
        } else if ("Canon".equalsIgnoreCase(cameraMake)) {
            pushDirectory(CanonMakernoteDirectory.class);
            TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset, tiffHeaderOffset);
        } else if (cameraMake != null && cameraMake.toUpperCase().startsWith("CASIO")) {
            if ("QVC������".equals(firstSixChars)) {
                pushDirectory(CasioType2MakernoteDirectory.class);
                TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset + 6, tiffHeaderOffset);
            } else {
                pushDirectory(CasioType1MakernoteDirectory.class);
                TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset, tiffHeaderOffset);
            }
        } else if ("FUJIFILM".equals(firstEightChars) || "Fujifilm".equalsIgnoreCase(cameraMake)) {
            reader.setMotorolaByteOrder(false);
            int ifdStart = makernoteOffset + reader.getInt32(makernoteOffset + 8);
            pushDirectory(FujifilmMakernoteDirectory.class);
            TiffReader.processIfd(this, reader, processedIfdOffsets, ifdStart, makernoteOffset);
        } else if ("KYOCERA".equals(firstSevenChars)) {
            pushDirectory(KyoceraMakernoteDirectory.class);
            TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset + 22, tiffHeaderOffset);
        } else if ("LEICA".equals(firstFiveChars)) {
            reader.setMotorolaByteOrder(false);
            if ("LEICA��\u0001��".equals(firstEightChars) || "LEICA��\u0004��".equals(firstEightChars) || "LEICA��\u0005��".equals(firstEightChars) || "LEICA��\u0006��".equals(firstEightChars) || "LEICA��\u0007��".equals(firstEightChars)) {
                pushDirectory(LeicaType5MakernoteDirectory.class);
                TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset + 8, makernoteOffset);
            } else if ("Leica Camera AG".equals(cameraMake)) {
                pushDirectory(LeicaMakernoteDirectory.class);
                TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset + 8, tiffHeaderOffset);
            } else if ("LEICA".equals(cameraMake)) {
                pushDirectory(PanasonicMakernoteDirectory.class);
                TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset + 8, tiffHeaderOffset);
            } else {
                return false;
            }
        } else if ("Panasonic������".equals(firstTwelveChars)) {
            pushDirectory(PanasonicMakernoteDirectory.class);
            TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset + 12, tiffHeaderOffset);
        } else if ("AOC��".equals(firstFourChars)) {
            pushDirectory(CasioType2MakernoteDirectory.class);
            TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset + 6, makernoteOffset);
        } else if (cameraMake != null && (cameraMake.toUpperCase().startsWith("PENTAX") || cameraMake.toUpperCase().startsWith("ASAHI"))) {
            pushDirectory(PentaxMakernoteDirectory.class);
            TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset, makernoteOffset);
        } else if ("SANYO��\u0001��".equals(firstEightChars)) {
            pushDirectory(SanyoMakernoteDirectory.class);
            TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset + 8, makernoteOffset);
        } else if (cameraMake != null && cameraMake.toLowerCase().startsWith("ricoh")) {
            if (firstTwoChars.equals("Rv") || firstThreeChars.equals("Rev")) {
                return false;
            }
            if (firstFiveChars.equalsIgnoreCase("Ricoh")) {
                reader.setMotorolaByteOrder(true);
                pushDirectory(RicohMakernoteDirectory.class);
                TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset + 8, makernoteOffset);
            }
        } else if (firstTenChars.equals("Apple iOS��")) {
            boolean orderBefore = reader.isMotorolaByteOrder();
            reader.setMotorolaByteOrder(true);
            pushDirectory(AppleMakernoteDirectory.class);
            TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset + 14, makernoteOffset);
            reader.setMotorolaByteOrder(orderBefore);
        } else if (reader.getUInt16(makernoteOffset) == 61697) {
            ReconyxHyperFireMakernoteDirectory directory2 = new ReconyxHyperFireMakernoteDirectory();
            this._metadata.addDirectory(directory2);
            processReconyxHyperFireMakernote(directory2, makernoteOffset, reader);
        } else if (firstNineChars.equalsIgnoreCase("RECONYXUF")) {
            ReconyxUltraFireMakernoteDirectory directory3 = new ReconyxUltraFireMakernoteDirectory();
            this._metadata.addDirectory(directory3);
            processReconyxUltraFireMakernote(directory3, makernoteOffset, reader);
        } else if (firstNineChars.equalsIgnoreCase("RECONYXH2")) {
            ReconyxHyperFire2MakernoteDirectory directory4 = new ReconyxHyperFire2MakernoteDirectory();
            this._metadata.addDirectory(directory4);
            processReconyxHyperFire2Makernote(directory4, makernoteOffset, reader);
        } else if ("SAMSUNG".equalsIgnoreCase(cameraMake)) {
            pushDirectory(SamsungType2MakernoteDirectory.class);
            TiffReader.processIfd(this, reader, processedIfdOffsets, makernoteOffset, tiffHeaderOffset);
        } else {
            return false;
        }
        reader.setMotorolaByteOrder(byteOrderBefore);
        return true;
    }

    private static boolean handlePrintIM(@NotNull Directory directory, int tagId) {
        if (tagId == 50341) {
            return true;
        }
        if (tagId == 3584) {
            if ((directory instanceof CasioType2MakernoteDirectory) || (directory instanceof KyoceraMakernoteDirectory) || (directory instanceof NikonType2MakernoteDirectory) || (directory instanceof OlympusMakernoteDirectory) || (directory instanceof PanasonicMakernoteDirectory) || (directory instanceof PentaxMakernoteDirectory) || (directory instanceof RicohMakernoteDirectory) || (directory instanceof SanyoMakernoteDirectory) || (directory instanceof SonyType1MakernoteDirectory)) {
                return true;
            }
            return false;
        }
        return false;
    }

    private static void processPrintIM(@NotNull PrintIMDirectory directory, int tagValueOffset, @NotNull RandomAccessReader reader, int byteCount) throws IOException {
        Boolean resetByteOrder = null;
        if (byteCount == 0) {
            directory.addError("Empty PrintIM data");
            return;
        }
        if (byteCount <= 15) {
            directory.addError("Bad PrintIM data");
            return;
        }
        String header = reader.getString(tagValueOffset, 12, Charsets.UTF_8);
        if (!header.startsWith("PrintIM")) {
            directory.addError("Invalid PrintIM header");
            return;
        }
        int num = reader.getUInt16(tagValueOffset + 14);
        if (byteCount < 16 + (num * 6)) {
            resetByteOrder = Boolean.valueOf(reader.isMotorolaByteOrder());
            reader.setMotorolaByteOrder(!reader.isMotorolaByteOrder());
            num = reader.getUInt16(tagValueOffset + 14);
            if (byteCount < 16 + (num * 6)) {
                directory.addError("Bad PrintIM size");
                return;
            }
        }
        if (header.length() >= 12) {
            directory.setObject(0, header.substring(8, 12));
        }
        for (int n = 0; n < num; n++) {
            int pos = tagValueOffset + 16 + (n * 6);
            int tag = reader.getUInt16(pos);
            long val = reader.getUInt32(pos + 2);
            directory.setObject(tag, Long.valueOf(val));
        }
        if (resetByteOrder != null) {
            reader.setMotorolaByteOrder(resetByteOrder.booleanValue());
        }
    }

    private static void processKodakMakernote(@NotNull KodakMakernoteDirectory directory, int tagValueOffset, @NotNull RandomAccessReader reader) {
        int dataOffset = tagValueOffset + 8;
        try {
            directory.setStringValue(0, reader.getStringValue(dataOffset, 8, Charsets.UTF_8));
            directory.setInt(9, reader.getUInt8(dataOffset + 9));
            directory.setInt(10, reader.getUInt8(dataOffset + 10));
            directory.setInt(12, reader.getUInt16(dataOffset + 12));
            directory.setInt(14, reader.getUInt16(dataOffset + 14));
            directory.setInt(16, reader.getUInt16(dataOffset + 16));
            directory.setByteArray(18, reader.getBytes(dataOffset + 18, 2));
            directory.setByteArray(20, reader.getBytes(dataOffset + 20, 4));
            directory.setInt(24, reader.getUInt16(dataOffset + 24));
            directory.setInt(27, reader.getUInt8(dataOffset + 27));
            directory.setInt(28, reader.getUInt8(dataOffset + 28));
            directory.setInt(29, reader.getUInt8(dataOffset + 29));
            directory.setInt(30, reader.getUInt16(dataOffset + 30));
            directory.setLong(32, reader.getUInt32(dataOffset + 32));
            directory.setInt(36, reader.getInt16(dataOffset + 36));
            directory.setInt(56, reader.getUInt8(dataOffset + 56));
            directory.setInt(64, reader.getUInt8(dataOffset + 64));
            directory.setInt(92, reader.getUInt8(dataOffset + 92));
            directory.setInt(93, reader.getUInt8(dataOffset + 93));
            directory.setInt(94, reader.getUInt16(dataOffset + 94));
            directory.setInt(96, reader.getUInt16(dataOffset + 96));
            directory.setInt(98, reader.getUInt16(dataOffset + 98));
            directory.setInt(100, reader.getUInt16(dataOffset + 100));
            directory.setInt(102, reader.getUInt16(dataOffset + 102));
            directory.setInt(104, reader.getUInt16(dataOffset + 104));
            directory.setInt(107, reader.getInt8(dataOffset + 107));
        } catch (IOException ex) {
            directory.addError("Error processing Kodak makernote data: " + ex.getMessage());
        }
    }

    private static void processReconyxHyperFireMakernote(@NotNull ReconyxHyperFireMakernoteDirectory directory, int makernoteOffset, @NotNull RandomAccessReader reader) throws IOException {
        Integer build;
        directory.setObject(0, Integer.valueOf(reader.getUInt16(makernoteOffset)));
        int major = reader.getUInt16(makernoteOffset + 2);
        int minor = reader.getUInt16(makernoteOffset + 2 + 2);
        int revision = reader.getUInt16(makernoteOffset + 2 + 4);
        String buildYear = String.format("%04X", Integer.valueOf(reader.getUInt16(makernoteOffset + 2 + 6)));
        String buildDate = String.format("%04X", Integer.valueOf(reader.getUInt16(makernoteOffset + 2 + 8)));
        String buildYearAndDate = buildYear + buildDate;
        try {
            build = Integer.valueOf(Integer.parseInt(buildYearAndDate));
        } catch (NumberFormatException e) {
            build = null;
        }
        if (build != null) {
            directory.setString(2, String.format("%d.%d.%d.%s", Integer.valueOf(major), Integer.valueOf(minor), Integer.valueOf(revision), build));
        } else {
            directory.setString(2, String.format("%d.%d.%d", Integer.valueOf(major), Integer.valueOf(minor), Integer.valueOf(revision)));
            directory.addError("Error processing Reconyx HyperFire makernote data: build '" + buildYearAndDate + "' is not in the expected format and will be omitted from Firmware Version.");
        }
        directory.setString(12, String.valueOf((char) reader.getUInt16(makernoteOffset + 12)));
        directory.setIntArray(14, new int[]{reader.getUInt16(makernoteOffset + 14), reader.getUInt16(makernoteOffset + 14 + 2)});
        int eventNumberHigh = reader.getUInt16(makernoteOffset + 18);
        int eventNumberLow = reader.getUInt16(makernoteOffset + 18 + 2);
        directory.setInt(18, (eventNumberHigh << 16) + eventNumberLow);
        int seconds = reader.getUInt16(makernoteOffset + 22);
        int minutes = reader.getUInt16(makernoteOffset + 22 + 2);
        int hour = reader.getUInt16(makernoteOffset + 22 + 4);
        int month = reader.getUInt16(makernoteOffset + 22 + 6);
        int day = reader.getUInt16(makernoteOffset + 22 + 8);
        int year = reader.getUInt16(makernoteOffset + 22 + 10);
        if (seconds >= 0 && seconds < 60 && minutes >= 0 && minutes < 60 && hour >= 0 && hour < 24 && month >= 1 && month < 13 && day >= 1 && day < 32 && year >= 1 && year <= 9999) {
            directory.setString(22, String.format("%4d:%2d:%2d %2d:%2d:%2d", Integer.valueOf(year), Integer.valueOf(month), Integer.valueOf(day), Integer.valueOf(hour), Integer.valueOf(minutes), Integer.valueOf(seconds)));
        } else {
            directory.addError("Error processing Reconyx HyperFire makernote data: Date/Time Original " + year + "-" + month + "-" + day + " " + hour + ":" + minutes + ":" + seconds + " is not a valid date/time.");
        }
        directory.setInt(36, reader.getUInt16(makernoteOffset + 36));
        directory.setInt(38, reader.getInt16(makernoteOffset + 38));
        directory.setInt(40, reader.getInt16(makernoteOffset + 40));
        directory.setStringValue(42, new StringValue(reader.getBytes(makernoteOffset + 42, 28), Charsets.UTF_16LE));
        directory.setInt(72, reader.getUInt16(makernoteOffset + 72));
        directory.setInt(74, reader.getUInt16(makernoteOffset + 74));
        directory.setInt(76, reader.getUInt16(makernoteOffset + 76));
        directory.setInt(78, reader.getUInt16(makernoteOffset + 78));
        directory.setInt(80, reader.getUInt16(makernoteOffset + 80));
        directory.setInt(82, reader.getUInt16(makernoteOffset + 82));
        directory.setDouble(84, reader.getUInt16(makernoteOffset + 84) / 1000.0d);
        directory.setString(86, reader.getNullTerminatedString(makernoteOffset + 86, 44, Charsets.UTF_8));
    }

    private static void processReconyxHyperFire2Makernote(@NotNull ReconyxHyperFire2MakernoteDirectory directory, int makernoteOffset, @NotNull RandomAccessReader reader) throws IOException {
        Integer build;
        int major = reader.getUInt16(makernoteOffset + 42);
        int minor = reader.getUInt16(makernoteOffset + 42 + 2);
        int revision = reader.getUInt16(makernoteOffset + 2 + 4);
        String buildYear = String.format("%04X", Integer.valueOf(reader.getUInt16(makernoteOffset + 42 + 6)));
        String buildDate = String.format("%04X", Integer.valueOf(reader.getUInt16(makernoteOffset + 42 + 8)));
        String buildYearAndDate = buildYear + buildDate;
        try {
            build = Integer.valueOf(Integer.parseInt(buildYearAndDate));
        } catch (NumberFormatException e) {
            build = null;
        }
        if (build != null) {
            directory.setString(42, String.format("%d.%d.%d.%s", Integer.valueOf(major), Integer.valueOf(minor), Integer.valueOf(revision), build));
        } else {
            directory.setString(42, String.format("%d.%d.%d", Integer.valueOf(major), Integer.valueOf(minor), Integer.valueOf(revision)));
            directory.addError("Error processing Reconyx HyperFire 2 makernote data: build '" + buildYearAndDate + "' is not in the expected format and will be omitted from Firmware Version.");
        }
        directory.setIntArray(54, new int[]{reader.getUInt16(makernoteOffset + 54), reader.getUInt16(makernoteOffset + 54 + 2)});
        int eventNumberHigh = reader.getUInt16(makernoteOffset + 58);
        int eventNumberLow = reader.getUInt16(makernoteOffset + 58 + 2);
        directory.setInt(58, (eventNumberHigh << 16) + eventNumberLow);
        int seconds = reader.getUInt16(makernoteOffset + 62);
        int minutes = reader.getUInt16(makernoteOffset + 62 + 2);
        int hour = reader.getUInt16(makernoteOffset + 62 + 4);
        int month = reader.getUInt16(makernoteOffset + 62 + 6);
        int day = reader.getUInt16(makernoteOffset + 62 + 8);
        int year = reader.getUInt16(makernoteOffset + 62 + 10);
        if (seconds >= 0 && seconds < 60 && minutes >= 0 && minutes < 60 && hour >= 0 && hour < 24 && month >= 1 && month < 13 && day >= 1 && day < 32 && year >= 1 && year <= 9999) {
            directory.setString(62, String.format("%4d:%2d:%2d %2d:%2d:%2d", Integer.valueOf(year), Integer.valueOf(month), Integer.valueOf(day), Integer.valueOf(hour), Integer.valueOf(minutes), Integer.valueOf(seconds)));
        } else {
            directory.addError("Error processing Reconyx HyperFire 2 makernote data: Date/Time Original " + year + "-" + month + "-" + day + " " + hour + ":" + minutes + ":" + seconds + " is not a valid date/time.");
        }
        directory.setInt(76, reader.getUInt16(makernoteOffset + 76));
        directory.setInt(78, reader.getInt16(makernoteOffset + 78));
        directory.setInt(80, reader.getInt16(makernoteOffset + 80));
        directory.setInt(82, reader.getUInt16(makernoteOffset + 82));
        directory.setInt(84, reader.getUInt16(makernoteOffset + 84));
        directory.setInt(86, reader.getUInt16(makernoteOffset + 86));
        directory.setInt(88, reader.getUInt16(makernoteOffset + 88));
        directory.setInt(90, reader.getByte(makernoteOffset + 90));
        directory.setInt(92, reader.getUInt16(makernoteOffset + 92));
        directory.setInt(94, reader.getUInt16(makernoteOffset + 94));
        directory.setInt(96, reader.getUInt16(makernoteOffset + 96));
        directory.setDouble(98, reader.getUInt16(makernoteOffset + 98) / 1000.0d);
        directory.setDouble(100, reader.getUInt16(makernoteOffset + 100) / 1000.0d);
        directory.setString(86, reader.getNullTerminatedString(makernoteOffset + 86, 44, Charsets.UTF_8));
        directory.setStringValue(126, new StringValue(reader.getBytes(makernoteOffset + 126, 28), Charsets.UTF_16LE));
    }

    private static void processReconyxUltraFireMakernote(@NotNull ReconyxUltraFireMakernoteDirectory directory, int makernoteOffset, @NotNull RandomAccessReader reader) throws IOException {
        directory.setString(0, reader.getString(makernoteOffset, 9, Charsets.UTF_8));
        directory.setString(52, reader.getString(makernoteOffset + 52, 1, Charsets.UTF_8));
        directory.setIntArray(53, new int[]{reader.getByte(makernoteOffset + 53), reader.getByte(makernoteOffset + 53 + 1)});
        reader.getByte(makernoteOffset + 59);
        reader.getByte(makernoteOffset + 59 + 1);
        reader.getByte(makernoteOffset + 59 + 2);
        reader.getByte(makernoteOffset + 59 + 3);
        reader.getByte(makernoteOffset + 59 + 4);
        directory.setInt(67, reader.getByte(makernoteOffset + 67));
        directory.setInt(72, reader.getByte(makernoteOffset + 72));
        directory.setStringValue(75, new StringValue(reader.getBytes(makernoteOffset + 75, 14), Charsets.UTF_8));
        directory.setString(80, reader.getNullTerminatedString(makernoteOffset + 80, 20, Charsets.UTF_8));
    }
}
