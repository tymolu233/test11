package com.example.doctoolkit.controller.user;

import com.example.doctoolkit.parser.ExifParser;
import com.example.doctoolkit.utils.Crypt;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Paths;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import org.springframework.p009ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.yaml.snakeyaml.Yaml;

@RequestMapping({"/image"})
@Controller
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/example/doctoolkit/controller/user/ImageController.class */
public class ImageController {
    private static final String UPLOAD_DIRECTORY = "upload";
    private static final String OUTPUT_DIRECTORY = "output";

    @GetMapping({"/"})
    public String index(Model model) {
        model.addAttribute("title", "EXIF Parser");
        model.addAttribute("description", "Upload Image To Parse");
        model.addAttribute("message", "Have a try?");
        model.addAttribute("action", "/image/upload");
        return UPLOAD_DIRECTORY;
    }

    @PostMapping({"/upload"})
    public String handleFileUpload(@RequestParam("uploadFile") MultipartFile file, Model model) {
        if (file.isEmpty()) {
            model.addAttribute("title", "EXIF Parser");
            model.addAttribute("description", "Upload Image To Parse");
            model.addAttribute("message", "Please select a file to upload");
            model.addAttribute("action", "/image/upload");
            return UPLOAD_DIRECTORY;
        }
        try {
            String fileName = file.getOriginalFilename();
            if (fileName != null && !fileName.endsWith(".jpg") && !fileName.endsWith(".png") && !fileName.endsWith(".jpeg") && !fileName.endsWith(".gif")) {
                model.addAttribute("title", "EXIF Parser");
                model.addAttribute("description", "Upload Image To Parse");
                model.addAttribute("message", "Only .jpg/.png/.jpeg/.gif files are allowed");
                model.addAttribute("action", "/image/upload");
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
            ExifParser exifParser = new ExifParser(filePath);
            File saveFile = new File(parsePath + File.separator + fileName);
            Yaml yaml = new Yaml();
            yaml.dump(exifParser.exifResult, new FileWriter(saveFile));
            return "redirect:/image/display?imageName=" + fileName;
        } catch (Exception ex) {
            model.addAttribute("title", "EXIF Parser");
            model.addAttribute("description", "Upload Image To Parse");
            model.addAttribute("message", "Something went wrong.");
            model.addAttribute("action", "/image/upload");
            ex.printStackTrace();
            return UPLOAD_DIRECTORY;
        }
    }

    @GetMapping({"/display"})
    public String display(@RequestParam("imageName") String imageName, Model model) throws NoSuchAlgorithmException, FileNotFoundException {
        if (!imageName.isEmpty()) {
            String userDir = Crypt.md5(Paths.get(imageName, new String[0]).getFileName().toString());
            String parsePath = OUTPUT_DIRECTORY + File.separator + userDir + File.separator + imageName;
            if (new File(parsePath).exists()) {
                Yaml yaml = new Yaml();
                HashMap<String, String> exifData = (HashMap) yaml.load(new FileReader(new File(parsePath)));
                model.addAttribute("exifData", exifData);
                return "display";
            }
        }
        model.addAttribute("title", "EXIF Parser");
        model.addAttribute("description", "Upload Image To Parse");
        model.addAttribute("message", "Have a try?");
        model.addAttribute("action", "/image/upload");
        return UPLOAD_DIRECTORY;
    }
}
