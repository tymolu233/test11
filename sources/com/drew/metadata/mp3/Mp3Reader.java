package com.drew.metadata.mp3;

import com.adobe.internal.xmp.XMPConst;
import com.drew.imaging.ImageProcessingException;
import com.drew.lang.SequentialReader;
import com.drew.lang.StreamReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.Metadata;
import com.drew.metadata.avi.AviDirectory;
import com.drew.metadata.exif.makernotes.CanonMakernoteDirectory;
import java.io.IOException;
import java.io.InputStream;
import javax.servlet.http.HttpServletResponse;
import org.springframework.asm.Opcodes;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/mp3/Mp3Reader.class */
public class Mp3Reader {
    public void extract(@NotNull InputStream inputStream, @NotNull Metadata metadata) throws ImageProcessingException {
        Mp3Directory directory = new Mp3Directory();
        metadata.addDirectory(directory);
        try {
            SequentialReader reader = new StreamReader(inputStream);
            int header = reader.getInt32();
            int id = 0;
            switch ((header & 1572864) >> 19) {
                case 0:
                    throw new ImageProcessingException("MPEG-2.5 not supported.");
                case 2:
                    directory.setString(1, "MPEG-2");
                    id = 2;
                    break;
                case 3:
                    directory.setString(1, "MPEG-1");
                    id = 1;
                    break;
            }
            int layer = (header & Opcodes.ASM6) >> 17;
            switch (layer) {
                case 0:
                    directory.setString(2, "Not defined");
                    break;
                case 1:
                    directory.setString(2, "Layer III");
                    break;
                case 2:
                    directory.setString(2, "Layer II");
                    break;
                case 3:
                    directory.setString(2, "Layer I");
                    break;
            }
            int i = (header & 65536) >> 16;
            int bitrate = (header & 61440) >> 12;
            if (bitrate != 0 && bitrate != 15) {
                directory.setInt(3, setBitrate(bitrate, layer, id));
            }
            int frequency = (header & 3072) >> 10;
            int[][] frequencyMapping = {new int[]{44100, 48000, 32000}, new int[]{22050, 24000, 16000}};
            if (frequency <= 2) {
                if (id == 2) {
                    directory.setInt(4, frequencyMapping[1][frequency]);
                    frequency = frequencyMapping[1][frequency];
                } else if (id == 1) {
                    directory.setInt(4, frequencyMapping[0][frequency]);
                    frequency = frequencyMapping[0][frequency];
                }
            } else {
                directory.addError("Invalid frequency index.");
                frequency = -1;
            }
            int i2 = (header & 512) >> 9;
            int mode = (header & Opcodes.CHECKCAST) >> 6;
            switch (mode) {
                case 0:
                    directory.setString(5, "Stereo");
                    break;
                case 1:
                    directory.setString(5, "Joint stereo");
                    break;
                case 2:
                    directory.setString(5, "Dual channel");
                    break;
                case 3:
                    directory.setString(5, "Mono");
                    break;
            }
            int copyright = (header & 8) >> 3;
            switch (copyright) {
                case 0:
                    directory.setString(7, XMPConst.FALSESTR);
                    break;
                case 1:
                    directory.setString(7, XMPConst.TRUESTR);
                    break;
            }
            int emphasis = header & 3;
            switch (emphasis) {
                case 0:
                    directory.setString(6, "none");
                    break;
                case 1:
                    directory.setString(6, "50/15ms");
                    break;
                case 3:
                    directory.setString(6, "CCITT j.17");
                    break;
            }
            if (frequency != -1 && bitrate != 0 && bitrate != 15) {
                int frameSize = ((setBitrate(bitrate, layer, id) * 1000) * 144) / frequency;
                directory.setString(8, frameSize + " bytes");
            }
        } catch (ImageProcessingException e) {
            directory.addError(e.getMessage());
        } catch (IOException e2) {
            directory.addError(e2.getMessage());
        }
    }

    private static int setBitrate(int bitrate, int layer, int id) {
        int[][] bitrateMapping = {new int[]{32, 32, 32, 32, 32, 8}, new int[]{64, 48, 40, 64, 48, 16}, new int[]{96, 56, 48, 96, 56, 24}, new int[]{128, 64, 56, 128, 64, 32}, new int[]{160, 80, 64, 160, 80, 64}, new int[]{Opcodes.CHECKCAST, 96, 80, Opcodes.CHECKCAST, 96, 80}, new int[]{CanonMakernoteDirectory.TAG_SENSOR_INFO_ARRAY, 112, 96, CanonMakernoteDirectory.TAG_SENSOR_INFO_ARRAY, 112, 56}, new int[]{256, 128, 112, 256, 128, 64}, new int[]{288, 160, 128, 28, 160, 128}, new int[]{AviDirectory.TAG_DATETIME_ORIGINAL, Opcodes.CHECKCAST, 160, AviDirectory.TAG_DATETIME_ORIGINAL, Opcodes.CHECKCAST, 160}, new int[]{352, CanonMakernoteDirectory.TAG_SENSOR_INFO_ARRAY, Opcodes.CHECKCAST, 352, CanonMakernoteDirectory.TAG_SENSOR_INFO_ARRAY, 112}, new int[]{384, 256, CanonMakernoteDirectory.TAG_SENSOR_INFO_ARRAY, 384, 256, 128}, new int[]{HttpServletResponse.SC_REQUESTED_RANGE_NOT_SATISFIABLE, AviDirectory.TAG_DATETIME_ORIGINAL, 256, HttpServletResponse.SC_REQUESTED_RANGE_NOT_SATISFIABLE, AviDirectory.TAG_DATETIME_ORIGINAL, 256}, new int[]{448, 384, AviDirectory.TAG_DATETIME_ORIGINAL, 448, 384, AviDirectory.TAG_DATETIME_ORIGINAL}};
        int xPos = 0;
        int yPos = bitrate - 1;
        if (id == 2) {
            switch (layer) {
                case 1:
                    xPos = 5;
                    break;
                case 2:
                    xPos = 4;
                    break;
                case 3:
                    xPos = 3;
                    break;
            }
        } else if (id == 1) {
            switch (layer) {
                case 1:
                    xPos = 2;
                    break;
                case 2:
                    xPos = 1;
                    break;
                case 3:
                    xPos = 0;
                    break;
            }
        }
        return bitrateMapping[yPos][xPos];
    }
}
