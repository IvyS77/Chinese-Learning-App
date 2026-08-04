package com.chineselearningapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "forward:/index.html";
    }

    @GetMapping("/home")
    public String dashboard() {
        return "forward:/home.html";
    }

    @GetMapping("/add-words")
    public String addWords() {
        return "forward:/add-words.html";
    }

    @GetMapping("/view-words")
    public String viewWords() {
        return "forward:/view-words.html";
    }

    @GetMapping("/profile")
    public String profile() {
        return "forward:/profile.html";
    }

    @GetMapping("/dashboard")
    public String dashboardOld() {
        return "forward:/home.html";
    }

    @GetMapping("/categories")
    public String categories() {
        return "forward:/categories.html";
    }

    @GetMapping("/word-detail")
    public String wordDetail() {
        return "forward:/word-detail.html";
    }

    @GetMapping("/practice")
    public String practice() {
        return "forward:/practice.html";
    }
}