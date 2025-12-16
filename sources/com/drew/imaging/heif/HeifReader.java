package com.drew.imaging.heif;

import com.drew.lang.SequentialReader;
import com.drew.lang.StreamReader;
import com.drew.metadata.heif.HeifDirectory;
import com.drew.metadata.heif.boxes.Box;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/imaging/heif/HeifReader.class */
public class HeifReader {
    private static final Set<String> ACCEPTABLE_PRE_META_BOX_TYPES = new HashSet(Arrays.asList("ftyp", "meta"));

    public void extract(InputStream inputStream, HeifHandler<?> handler) {
        try {
            boolean markSupported = false;
            if (inputStream.markSupported()) {
                markSupported = true;
                inputStream.mark(inputStream.available() + 1);
            }
            StreamReader reader = new StreamReader(inputStream);
            reader.setMotorolaByteOrder(true);
            processTopLevelBoxes(inputStream, reader, -1L, handler, markSupported);
        } catch (IOException e) {
        }
    }

    private void processTopLevelBoxes(InputStream inputStream, SequentialReader reader, long atomEnd, HeifHandler<?> handler, boolean markSupported) throws IOException {
        HeifDirectory heifDirectory;
        boolean foundMetaBox = false;
        boolean needToReset = false;
        while (true) {
            if (atomEnd != -1) {
                try {
                    if (reader.getPosition() >= atomEnd) {
                        break;
                    }
                } catch (IOException e) {
                }
            }
            Box box = new Box(reader);
            if (!foundMetaBox && !ACCEPTABLE_PRE_META_BOX_TYPES.contains(box.type)) {
                needToReset = true;
            }
            if ("meta".equalsIgnoreCase(box.type)) {
                foundMetaBox = true;
            }
            handler = processBox(reader, box, handler);
        }
        if (needToReset && markSupported) {
            inputStream.reset();
            processBoxes(new StreamReader(inputStream), -1L, handler);
        } else if (needToReset && (heifDirectory = (HeifDirectory) handler.metadata.getFirstDirectoryOfType(HeifDirectory.class)) != null) {
            heifDirectory.addError("Unable to extract Exif data because inputStream was not resettable and 'meta' was not first box");
        }
    }

    private HeifHandler<?> processBoxes(SequentialReader reader, long atomEnd, HeifHandler<?> handler) {
        while (true) {
            if (atomEnd != -1) {
                try {
                    if (reader.getPosition() >= atomEnd) {
                        break;
                    }
                } catch (IOException e) {
                }
            }
            Box box = new Box(reader);
            handler = processBox(reader, box, handler);
        }
        return handler;
    }

    private HeifHandler<?> processBox(SequentialReader reader, Box box, HeifHandler<?> handler) throws IOException {
        if (handler.shouldAcceptContainer(box)) {
            handler.processContainer(box, reader);
            handler = processBoxes(reader, (box.size + reader.getPosition()) - 8, handler);
        } else if (handler.shouldAcceptBox(box)) {
            handler = handler.processBox(box, reader.getBytes(((int) box.size) - 8));
        } else if (box.size > 1) {
            reader.skip(box.size - 8);
        }
        return handler;
    }
}
