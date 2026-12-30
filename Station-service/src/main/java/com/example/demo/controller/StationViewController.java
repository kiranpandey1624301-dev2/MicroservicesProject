package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StationViewController {

    @GetMapping("/station")
    public String station() {
        return "station";   // templates/station.html
    }
}
