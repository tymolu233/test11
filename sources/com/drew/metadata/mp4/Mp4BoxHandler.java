package com.drew.metadata.mp4;

import com.drew.imaging.ImageProcessingException;
import com.drew.imaging.mp4.Mp4Handler;
import com.drew.lang.DateUtil;
import com.drew.lang.Rational;
import com.drew.lang.SequentialByteArrayReader;
import com.drew.lang.SequentialReader;
import com.drew.lang.annotations.NotNull;
import com.drew.lang.annotations.Nullable;
import com.drew.metadata.Metadata;
import com.drew.metadata.mp4.media.Mp4HintHandler;
import com.drew.metadata.mp4.media.Mp4MetaHandler;
import com.drew.metadata.mp4.media.Mp4SoundHandler;
import com.drew.metadata.mp4.media.Mp4TextHandler;
import com.drew.metadata.mp4.media.Mp4UuidBoxHandler;
import com.drew.metadata.mp4.media.Mp4VideoHandler;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.asm.Opcodes;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mp4/Mp4BoxHandler.class */
public class Mp4BoxHandler extends Mp4Handler<Mp4Directory> {
    private static final Pattern COORDINATE_PATTERN = Pattern.compile("([+-]\\d+\\.\\d+)([+-]\\d+\\.\\d+)");

    public Mp4BoxHandler(Metadata metadata) {
        super(metadata);
    }

    @Override // com.drew.imaging.mp4.Mp4Handler
    @NotNull
    protected Mp4Directory getDirectory() {
        return new Mp4Directory();
    }

    @Override // com.drew.imaging.mp4.Mp4Handler
    public boolean shouldAcceptBox(@NotNull String type) {
        return type.equals("ftyp") || type.equals("mvhd") || type.equals("hdlr") || type.equals("mdhd") || type.equals("tkhd") || type.equals("udta") || type.equals(Mp4BoxTypes.BOX_USER_DEFINED);
    }

    @Override // com.drew.imaging.mp4.Mp4Handler
    public boolean shouldAcceptContainer(@NotNull String type) {
        return type.equals("trak") || type.equals("meta") || type.equals("moov") || type.equals("mdia");
    }

    @Override // com.drew.imaging.mp4.Mp4Handler
    public Mp4Handler<?> processBox(@NotNull String type, @Nullable byte[] payload, long boxSize, Mp4Context context) throws ImageProcessingException, IOException, NumberFormatException {
        if (payload != null) {
            SequentialReader reader = new SequentialByteArrayReader(payload);
            if (type.equals("mvhd")) {
                processMovieHeader(reader);
            } else if (type.equals("ftyp")) {
                processFileType(reader, boxSize);
            } else {
                if (type.equals("hdlr")) {
                    reader.skip(4L);
                    reader.skip(4L);
                    String handlerType = reader.getString(4);
                    reader.skip(12L);
                    reader.getNullTerminatedString(((int) boxSize) - 32, Charset.defaultCharset());
                    if (handlerType.equals("soun")) {
                        return new Mp4SoundHandler(this.metadata, context);
                    }
                    if (handlerType.equals("vide")) {
                        return new Mp4VideoHandler(this.metadata, context);
                    }
                    if (handlerType.equals("hint")) {
                        return new Mp4HintHandler(this.metadata, context);
                    }
                    if (handlerType.equals("text")) {
                        return new Mp4TextHandler(this.metadata, context);
                    }
                    if (handlerType.equals("meta")) {
                        return new Mp4MetaHandler(this.metadata, context);
                    }
                    return this;
                }
                if (type.equals("mdhd")) {
                    processMediaHeader(reader, context);
                } else if (type.equals("tkhd")) {
                    processTrackHeader(reader);
                } else if (type.equals(Mp4BoxTypes.BOX_USER_DEFINED)) {
                    Mp4UuidBoxHandler userBoxHandler = new Mp4UuidBoxHandler(this.metadata);
                    userBoxHandler.processBox(type, payload, boxSize, context);
                } else if (type.equals("udta")) {
                    processUserData(reader, payload.length);
                }
            }
        } else if (type.equals("cmov")) {
            this.directory.addError("Compressed MP4 movies not supported");
        }
        return this;
    }

    private void processUserData(@NotNull SequentialReader reader, int length) throws IOException, NumberFormatException {
        String coordinateString = null;
        while (reader.getPosition() < length) {
            long size = reader.getUInt32();
            if (size <= 4) {
                break;
            }
            int kind = reader.getInt32();
            if (kind == -1451722374) {
                int xyzLength = reader.getUInt16();
                reader.skip(2L);
                coordinateString = reader.getString(xyzLength, "UTF-8");
            } else if (size >= 8) {
                reader.skip(size - 8);
            } else {
                return;
            }
        }
        if (coordinateString != null) {
            Matcher matcher = COORDINATE_PATTERN.matcher(coordinateString);
            if (matcher.find()) {
                double latitude = Double.parseDouble(matcher.group(1));
                double longitude = Double.parseDouble(matcher.group(2));
                this.directory.setDouble(8193, latitude);
                this.directory.setDouble(8194, longitude);
            }
        }
    }

    private void processFileType(@NotNull SequentialReader reader, long boxSize) throws IOException {
        String majorBrand = reader.getString(4);
        long minorVersion = reader.getUInt32();
        ArrayList<String> compatibleBrands = new ArrayList<>();
        for (int i = 16; i < boxSize; i += 4) {
            compatibleBrands.add(reader.getString(4));
        }
        this.directory.setString(1, majorBrand);
        this.directory.setLong(2, minorVersion);
        this.directory.setStringArray(3, (String[]) compatibleBrands.toArray(new String[compatibleBrands.size()]));
    }

    private void processMovieHeader(@NotNull SequentialReader reader) throws IOException {
        long creationTime;
        long modificationTime;
        long timescale;
        long duration;
        short version = reader.getUInt8();
        reader.skip(3L);
        if (version == 1) {
            creationTime = reader.getInt64();
            modificationTime = reader.getInt64();
            timescale = reader.getUInt32();
            duration = reader.getInt64();
        } else {
            creationTime = reader.getUInt32();
            modificationTime = reader.getUInt32();
            timescale = reader.getUInt32();
            duration = reader.getUInt32();
        }
        int rate = reader.getInt32();
        int volume = reader.getInt16();
        reader.skip(2L);
        reader.skip(8L);
        int[] matrix = {reader.getInt32(), reader.getInt32(), reader.getInt32(), reader.getInt32(), reader.getInt32(), reader.getInt32(), reader.getInt32(), reader.getInt32(), reader.getInt32()};
        reader.skip(24L);
        long nextTrackID = reader.getUInt32();
        this.directory.setDate(256, DateUtil.get1Jan1904EpochDate(creationTime));
        this.directory.setDate(257, DateUtil.get1Jan1904EpochDate(modificationTime));
        this.directory.setLong(259, duration);
        this.directory.setLong(258, timescale);
        this.directory.setRational(260, new Rational(duration, timescale));
        this.directory.setIntArray(271, matrix);
        double preferredRateInteger = (rate & Opcodes.V_PREVIEW) >> 16;
        double preferredRateFraction = (rate & 65535) / Math.pow(2.0d, 4.0d);
        this.directory.setDouble(261, preferredRateInteger + preferredRateFraction);
        double preferredVolumeInteger = (volume & 65280) >> 8;
        double preferredVolumeFraction = (volume & 255) / Math.pow(2.0d, 2.0d);
        this.directory.setDouble(262, preferredVolumeInteger + preferredVolumeFraction);
        this.directory.setLong(270, nextTrackID);
    }

    private void processMediaHeader(@NotNull SequentialReader reader, Mp4Context context) throws IOException {
        int version = reader.getUInt8();
        reader.skip(3L);
        if (version == 1) {
            context.creationTime = Long.valueOf(reader.getInt64());
            context.modificationTime = Long.valueOf(reader.getInt64());
            context.timeScale = Long.valueOf(reader.getInt32());
            context.duration = Long.valueOf(reader.getInt64());
        } else {
            context.creationTime = Long.valueOf(reader.getUInt32());
            context.modificationTime = Long.valueOf(reader.getUInt32());
            context.timeScale = Long.valueOf(reader.getUInt32());
            context.duration = Long.valueOf(reader.getUInt32());
        }
        int languageBits = reader.getInt16();
        context.language = new String(new char[]{(char) (((languageBits & 31744) >> 10) + 96), (char) (((languageBits & 992) >> 5) + 96), (char) ((languageBits & 31) + 96)});
    }

    private void processTrackHeader(@NotNull SequentialReader reader) throws IOException {
        int version = reader.getUInt8();
        reader.skip(3L);
        if (version == 1) {
            reader.getInt64();
            reader.getInt64();
            reader.getInt32();
            reader.skip(4L);
            reader.getInt64();
        } else {
            reader.getUInt32();
            reader.getUInt32();
            reader.getUInt32();
            reader.skip(4L);
            reader.getUInt32();
        }
        reader.skip(8L);
        reader.getInt16();
        reader.getInt16();
        reader.getInt16();
        reader.skip(2L);
        int[] matrix = new int[9];
        for (int i = 0; i < 9; i++) {
            matrix[i] = reader.getInt32();
        }
        long width = reader.getInt32();
        long height = reader.getInt32();
        if (width != 0 && height != 0 && this.directory.getDoubleObject(512) == null) {
            int x = matrix[1] + matrix[4];
            int y = matrix[0] + matrix[3];
            double theta = Math.atan2(y, x);
            double degree = Math.toDegrees(theta);
            this.directory.setDouble(512, degree - 45.0d);
        }
    }
}
