package com.example.sms.controller;

import com.example.sms.entity.Admin;
import com.example.sms.service.AdminService;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private AdminService service;

    @GetMapping("/")
    public String loginPage(Model model) {

        model.addAttribute("admin", new Admin());

        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {

        model.addAttribute("admin", new Admin());

        return "register";
    }

    @PostMapping("/register")
    public String saveAdmin(@ModelAttribute Admin admin, Model model) {

        Admin existing = service.findByEmail(admin.getEmail());

        if (existing != null) {

            model.addAttribute("error", "Email already exists!");
            model.addAttribute("admin", admin);

            return "register";
        }

        service.register(admin);

        return "redirect:/";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        Admin admin = service.login(email, password);

        if (admin != null) {

            session.setAttribute("admin", admin);

            return "redirect:/students";
        }

        model.addAttribute("error", "Invalid Email or Password");
        model.addAttribute("admin", new Admin());

        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/";
    }

}