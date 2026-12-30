package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserViewController {

    @GetMapping("/user")
    public String user() {
        return "user";   // templates/user.html
    }
    

    @GetMapping("/")
    public String view() {
        return "index";   // templates/user.html
    }
}
