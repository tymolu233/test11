package com.example.doctoolkit.parser;

import com.drew.imaging.ImageMetadataReader;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.Tag;
import java.io.File;
import java.util.HashMap;
import org.apache.pdfbox.contentstream.operator.OperatorName;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/example/doctoolkit/parser/ExifParser.class */
public class ExifParser {
    public HashMap<String, String> exifResult;

    public ExifParser(String filePath) throws Exception {
        this.exifResult = parserImageExif(filePath);
    }

    private static HashMap<String, String> parserImageExif(String filePath) throws Exception {
        String tagName;
        String desc;
        File file = new File(filePath);
        Metadata metadata = ImageMetadataReader.readMetadata(file);
        HashMap<String, String> imageMetadata = new HashMap<>();
        for (Directory directory : metadata.getDirectories()) {
            for (Tag tag : directory.getTags()) {
                tagName = tag.getTagName();
                desc = tag.getDescription();
                switch (tagName) {
                    case "GPS Longitude":
                        String lat = pointToLatlong(desc);
                        imageMetadata.put(tagName, lat);
                        break;
                    case "GPS Latitude":
                        String log = pointToLatlong(desc);
                        imageMetadata.put(tagName, log);
                        break;
                    default:
                        imageMetadata.put(tagName, desc);
                        break;
                }
            }
        }
        return imageMetadata;
    }

    public static String pointToLatlong(String point) {
        Double du = Double.valueOf(Double.parseDouble(point.substring(0, point.indexOf("°")).trim()));
        Double fen = Double.valueOf(Double.parseDouble(point.substring(point.indexOf("°") + 1, point.indexOf(OperatorName.SHOW_TEXT_LINE)).trim()));
        Double miao = Double.valueOf(Double.parseDouble(point.substring(point.indexOf(OperatorName.SHOW_TEXT_LINE) + 1, point.indexOf(OperatorName.SHOW_TEXT_LINE_AND_SPACE)).trim()));
        Double duStr = Double.valueOf(du.doubleValue() + (fen.doubleValue() / 60.0d) + ((miao.doubleValue() / 60.0d) / 60.0d));
        return duStr.toString();
    }
}
