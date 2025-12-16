package com.example.doctoolkit.controller.admin;

import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.subject.Subject;
import org.apache.shiro.web.filter.authc.FormAuthenticationFilter;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping({"/admin"})
@Controller
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/example/doctoolkit/controller/admin/AdminController.class */
public class AdminController {
    @RequestMapping({"/"})
    public String index() {
        return "redirect:/admin/home";
    }

    @RequestMapping({"/home"})
    public String home() {
        return "admin";
    }

    @GetMapping({"/login"})
    public String login() {
        return "login";
    }

    @PostMapping({"/doLogin"})
    public String doLogin(@RequestParam(FormAuthenticationFilter.DEFAULT_USERNAME_PARAM) String username, @RequestParam("password") String password, @RequestParam(name = "r3memberY0u", defaultValue = "") String rememberMe) {
        Subject subject = SecurityUtils.getSubject();
        try {
            subject.login(new UsernamePasswordToken(username, password, rememberMe.equals("r3memberY0u")));
            return "forward:/admin/home";
        } catch (AuthenticationException e) {
            return "forward:/admin/loginFailed";
        }
    }

    @RequestMapping({"/loginFailed"})
    public String loginFailed() {
        return "loginFailed";
    }
}
