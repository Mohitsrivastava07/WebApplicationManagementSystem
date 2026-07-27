package com.springsecurityy.springsecurityproject.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    @GetMapping("/user/home")
    public String userPage() {
        return "user_page";
    }

    @GetMapping("/admin/home")
    public String adminPage() {
        return "admin_page";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "custome_page";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }
}
