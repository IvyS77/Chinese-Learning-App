package com.chineselearningapp.controller;

import com.chineselearningapp.service.HanziService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dictionary")
public class DictionaryController {
    @Autowired
    private HanziService hanziService;

    @PostMapping("/auto-fill")
    public Map<String, Object> autoFill(@RequestBody(required = false) Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();

        try {
            String hanzi = request != null ? request.get("hanzi") : null;
            String pinyin = request != null ? request.get("pinyin") : null;
            String english = request != null ? request.get("english") : null;

            Map<String, String> filled = hanziService.autoFill(hanzi, pinyin, english);
            response.put("success", true);
            response.put("data", filled);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error: " + e.getMessage());
        }

        return response;
    }

    @PostMapping("/auto-fill-query")
    public Map<String, Object> autoFillQuery(
            @RequestParam(required = false) String hanzi,
            @RequestParam(required = false) String pinyin,
            @RequestParam(required = false) String english) {

        Map<String, Object> response = new HashMap<>();

        try {
            Map<String, String> filled = hanziService.autoFill(hanzi, pinyin, english);
            response.put("success", true);
            response.put("data", filled);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error: " + e.getMessage());
        }

        return response;
    }
}
