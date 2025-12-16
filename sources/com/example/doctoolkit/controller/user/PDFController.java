package com.example.doctoolkit.controller.user;

import com.example.doctoolkit.parser.PDFParser;
import com.example.doctoolkit.utils.Crypt;
import com.example.doctoolkit.utils.ZipUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import org.springframework.p009ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@RequestMapping({"/pdf"})
@Controller
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/example/doctoolkit/controller/user/PDFController.class */
public class PDFController {
    private static final String UPLOAD_DIRECTORY = "upload";
    private static final String OUTPUT_DIRECTORY = "output";

    @GetMapping({"/"})
    public String index(Model model) {
        model.addAttribute("title", "PDF Parser");
        model.addAttribute("description", "Upload PDF To Parse");
        model.addAttribute("message", "Have a try?");
        model.addAttribute("action", "/pdf/upload");
        return UPLOAD_DIRECTORY;
    }

    @PostMapping({"/upload"})
    public String handleFileUpload(@RequestParam("uploadFile") MultipartFile file, Model model) {
        if (file.isEmpty()) {
            model.addAttribute("title", "PDF Parser");
            model.addAttribute("description", "Upload PDF To Parse");
            model.addAttribute("message", "Please select a file to upload");
            model.addAttribute("action", "/pdf/upload");
            return UPLOAD_DIRECTORY;
        }
        try {
            String fileName = file.getOriginalFilename();
            if (fileName != null && !fileName.endsWith(".pdf")) {
                model.addAttribute("title", "PDF Parser");
                model.addAttribute("description", "Upload PDF To Parse");
                model.addAttribute("message", "Only .pdf files are allowed");
                model.addAttribute("action", "/pdf/upload");
                return UPLOAD_DIRECTORY;
            }
            String userDir = Crypt.md5(fileName);
            String uploadPath = File.separator + "tmp" + File.separator + UPLOAD_DIRECTORY + File.separator + userDir;
            String parsePath = OUTPUT_DIRECTORY + File.separator + userDir;
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            File parseDir = new File(parsePath);
            if (!parseDir.exists()) {
                parseDir.mkdirs();
            }
            String filePath = uploadPath + File.separator + fileName;
            File storeFile = new File(filePath);
            file.transferTo(storeFile);
            PDFHandle(filePath, parsePath);
            return "redirect:/download/" + userDir + ".zip";
        } catch (Exception e) {
            model.addAttribute("title", "PDF Parser");
            model.addAttribute("description", "Upload PDF To Parse");
            model.addAttribute("message", "Something went wrong.");
            model.addAttribute("action", "/pdf/upload");
            return UPLOAD_DIRECTORY;
        }
    }

    protected static void PDFHandle(String filePath, String savePath) throws IOException, RuntimeException {
        File file = new File(filePath);
        if (file.exists()) {
            String infoSavePath = savePath + File.separator + "PDFInformation.txt";
            String txtSavePath = savePath + File.separator + "PDFContent.txt";
            String imgSavePath = savePath + File.separator + "images";
            System.out.println(imgSavePath);
            PDFParser.getPDFInformation(filePath, infoSavePath);
            PDFParser.extractTXT(filePath, txtSavePath);
            PDFParser.extractImage(filePath, imgSavePath);
            FileOutputStream fos = new FileOutputStream(new File(savePath + ".zip"));
            ZipUtils.toZip(savePath, fos, true);
        }
    }
}
