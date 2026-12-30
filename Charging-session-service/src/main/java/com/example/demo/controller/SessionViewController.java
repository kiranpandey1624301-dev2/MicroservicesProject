package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SessionViewController {

    @GetMapping("/session")
    public String session() {
        return "session";   // templates/session.html
    }
}
