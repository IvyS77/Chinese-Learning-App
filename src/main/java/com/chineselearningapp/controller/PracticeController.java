package com.chineselearningapp.controller;

import com.chineselearningapp.service.GeminiAIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/practice")
@CrossOrigin(origins = "*")
public class PracticeController {

    @Autowired
    private GeminiAIService geminiAIService;

    /**
     * Receive user input from speech recognition and return AI response
     * @param request JSON with userInput field
     * @return AI response with pinyin, translation, etc.
     */
    @PostMapping("/respond")
    public Map<String, Object> respond(@RequestBody Map<String, String> request) {
        String userInput = request.get("userInput");
        String scenario = request.get("scenario");

        System.out.println("User input: " + userInput);
        System.out.println("Scenario: " + scenario);

        // Call Gemini AI service to generate response
        return geminiAIService.generateResponse(userInput, scenario);
    }
}
