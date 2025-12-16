package com.example.doctoolkit.parser;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import javax.imageio.ImageIO;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;
import org.apache.pdfbox.pdmodel.PDDocumentInformation;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDDocumentOutline;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItem;
import org.apache.pdfbox.text.PDFTextStripper;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/example/doctoolkit/parser/PDFParser.class */
public class PDFParser {
    public static String dateFormat(Calendar calendar) {
        if (null == calendar) {
            return null;
        }
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String date = format.format(calendar.getTime());
        return date == null ? "" : date;
    }

    public static void getPDFOutline(String filePath) throws IOException {
        File file = new File(filePath);
        try {
            FileInputStream fis = new FileInputStream(file);
            PDDocument document = PDDocument.load(fis);
            PDDocumentCatalog catalog = document.getDocumentCatalog();
            PDDocumentOutline outline = catalog.getDocumentOutline();
            if (outline != null) {
                for (PDOutlineItem item = outline.getFirstChild(); item != null; item = item.getNextSibling()) {
                    System.out.println("Item:" + item.getTitle());
                    for (PDOutlineItem child = item.getFirstChild(); child != null; child = child.getNextSibling()) {
                        System.out.println(" Child:" + child.getTitle());
                    }
                }
            }
            document.close();
            fis.close();
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public static void getPDFCatalog(String filePath) throws IOException {
        File file = new File(filePath);
        try {
            FileInputStream fis = new FileInputStream(file);
            PDDocument document = PDDocument.load(fis);
            PDDocumentCatalog catalog = document.getDocumentCatalog();
            PDDocumentOutline outline = catalog.getDocumentOutline();
            if (outline != null) {
                for (PDOutlineItem item = outline.getFirstChild(); item != null; item = item.getNextSibling()) {
                    System.out.println("Item: " + item.getTitle());
                }
            }
            document.close();
            fis.close();
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public static void getPDFInformation(String filePath, String infoSavePath) throws IOException {
        File file = new File(filePath);
        try {
            FileInputStream fis = new FileInputStream(file);
            PDDocument document = PDDocument.load(fis);
            PDDocumentInformation info = document.getDocumentInformation();
            String PDFInformation = "Pages: " + document.getNumberOfPages() + "\n";
            String PDFInformation2 = ((((((((PDFInformation + "Title: " + info.getTitle() + "\n") + "Topic: " + info.getSubject() + "\n") + "Author: " + info.getAuthor() + "\n") + "keyword: " + info.getKeywords() + "\n") + "Application: " + info.getCreator() + "\n") + "PDF Maker: " + info.getProducer() + "\n") + "Trapped: " + info.getTrapped() + "\n") + "Build Time: " + dateFormat(info.getCreationDate()) + "\n") + "Modification time: " + dateFormat(info.getModificationDate()) + "\n";
            Writer writer = new OutputStreamWriter(new FileOutputStream(infoSavePath));
            writer.write(PDFInformation2);
            writer.close();
            document.close();
            fis.close();
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public static void extractTXT(String filePath) throws IOException {
        File file = new File(filePath);
        try {
            InputStream fis = new FileInputStream(file);
            PDDocument document = PDDocument.load(fis);
            PDFTextStripper stripper = new PDFTextStripper();
            String content = stripper.getText(document);
            System.out.println(content);
            document.close();
            fis.close();
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public static void extractTXT(String filePath, String txtSavePath) throws IOException {
        File file = new File(filePath);
        try {
            InputStream fis = new FileInputStream(file);
            PDDocument document = PDDocument.load(fis);
            PDFTextStripper stripper = new PDFTextStripper();
            Writer writer = new OutputStreamWriter(new FileOutputStream(txtSavePath));
            stripper.writeText(document, writer);
            writer.close();
            document.close();
            fis.close();
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public static void extractImage(String filePath, String imgSavePath) throws IOException {
        File imgSaveDir = new File(imgSavePath);
        if (!imgSaveDir.exists()) {
            imgSaveDir.mkdir();
        }
        File file = new File(filePath);
        try {
            PDDocument document = PDDocument.load(file);
            int pages_size = document.getNumberOfPages();
            int j = 0;
            for (int i = 0; i < pages_size; i++) {
                PDPage page = document.getPage(i);
                PDResources resources = page.getResources();
                Iterable<COSName> xobjects = resources.getXObjectNames();
                if (xobjects != null) {
                    for (COSName key : xobjects) {
                        if (resources.isImageXObject(key)) {
                            try {
                                PDImageXObject image = (PDImageXObject) resources.getXObject(key);
                                File file_2 = new File(imgSavePath + File.separator + j + ".png");
                                FileOutputStream out = new FileOutputStream(file_2);
                                BufferedImage input = image.getImage();
                                ImageIO.write(input, "png", out);
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            j++;
                        }
                    }
                }
            }
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }
}
