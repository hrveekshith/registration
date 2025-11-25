package com.app.login.controller;

import com.app.login.model.RegistrationForm;
import jakarta.validation.Valid;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class loginContoller {

    @GetMapping("/")
    public String showHomePage(){
        return "home";
    }

    @GetMapping("/register")
    public String showRegistrationPage(Model model){
        model.addAttribute("registrationForm", new RegistrationForm());
        return "registration";
    }

    @PostMapping("/register")
    public String handleRegistration(@Valid RegistrationForm registrationForm){
        return "success";
    }
}