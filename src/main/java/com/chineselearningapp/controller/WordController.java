package com.chineselearningapp.controller;

import com.chineselearningapp.dto.AddWordsRequest;
import com.chineselearningapp.entity.Word;
import com.chineselearningapp.service.WordService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/words")
@CrossOrigin(origins = "*", maxAge = 3600)
public class WordController {

    private final WordService wordService;

    public WordController(WordService wordService) {
        this.wordService = wordService;
    }

    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addWords(@RequestBody AddWordsRequest request) {
        Map<String, Object> response = new HashMap<>();

        try {
            List<Word> addedWords;

            if (request.getWords() != null && !request.getWords().isEmpty()) {
                addedWords = wordService.addWordsWithPinyin(request.getWords());
            } else {
                addedWords = wordService.addWordsFromText(request.getText());
            }

            response.put("success", true);
            response.put("message", "Successfully added " + addedWords.size() + " new word(s)");
            response.put("addedCount", addedWords.size());
            response.put("totalWords", wordService.getTotalWordCount());
            response.put("words", addedWords);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error adding words: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @GetMapping("/all")
    public ResponseEntity<Map<String, Object>> getAllWords() {
        Map<String, Object> response = new HashMap<>();

        try {
            List<Word> words = wordService.getAllWords();
            response.put("success", true);
            response.put("totalCount", words.size());
            response.put("words", words);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error fetching words: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @GetMapping("/count")
    public ResponseEntity<Map<String, Object>> getWordCount() {
        Map<String, Object> response = new HashMap<>();
        response.put("totalCount", wordService.getTotalWordCount());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteWord(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();

        try {
            wordService.deleteWord(id);
            response.put("success", true);
            response.put("message", "Word deleted successfully");
            response.put("totalWords", wordService.getTotalWordCount());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error deleting word: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
