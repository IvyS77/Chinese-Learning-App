package com.chineselearningapp.controller;

import com.chineselearningapp.service.DictionaryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dictionary")
@CrossOrigin(origins = "*")
public class DictionaryController {

    private final DictionaryService dictionaryService;

    public DictionaryController(DictionaryService dictionaryService) {
        this.dictionaryService = dictionaryService;
    }

    @PostMapping("/auto-fill")
    public ResponseEntity<Map<String, Object>> autoFill(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();

        try {
            String hanzi = request.getOrDefault("hanzi", "").trim();
            String pinyin = request.getOrDefault("pinyin", "").trim();
            String english = request.getOrDefault("english", "").trim();

            Map<String, String> result = dictionaryService.autoFill(hanzi, pinyin, english);

            if (result != null && !result.isEmpty()) {
                response.put("success", true);
                response.put("data", result);

                if (result.get("pinyin") != null && !result.get("pinyin").trim().isEmpty()
                        && result.get("english") != null && !result.get("english").trim().isEmpty()) {
                    response.put("message", "Found in vocabulary dictionary");
                } else if (result.get("pinyin") != null && !result.get("pinyin").trim().isEmpty()) {
                    response.put("message", "Pinyin generated; please add the English definition manually");
                } else {
                    response.put("message", "Found partial match; please complete the remaining fields manually");
                }
            } else {
                response.put("success", false);
                response.put("message", "词典中未找到，请自行输入拼音和英文");
            }

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
