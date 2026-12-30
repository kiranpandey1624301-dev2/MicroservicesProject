package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FeedbackViewController {

    @GetMapping("/feedback")
    public String feedback() {
        return "feedback";   // templates/feedback.html
    }
}
