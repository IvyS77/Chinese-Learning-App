package com.chineselearningapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "forward:/auth.html";
    }

    @GetMapping("/add-words")
    public String addWords() {
        return "forward:/add-words.html";
    }

    @GetMapping("/view-words")
    public String viewWords() {
        return "forward:/view-words.html";
    }
}