package com.example.doctoolkit.controller.user;

import org.springframework.p009ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/example/doctoolkit/controller/user/IndexController.class */
public class IndexController {
    @RequestMapping({"/"})
    public String select(Model model) {
        model.addAttribute("message", "Have a try?");
        return "select";
    }
}
