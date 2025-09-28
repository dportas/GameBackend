package com.mafumet.login.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "index"; // busca templates/index.html
    }

    @GetMapping("/login")
    public String login() {
        return "login"; // busca templates/login.html
    }

    @GetMapping("/register")
    public String register() {
        return "register"; // busca templates/register.html
    }

    @GetMapping("/mundo")
    public String mundo() {
        return "mundo";
    }

    @GetMapping("/novedades")
    public String novedades() {
        return "novedades";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        //System.out.println("🚀 Entrando en PageController -> /dashboard");
        return "dashboard";
    }
}
