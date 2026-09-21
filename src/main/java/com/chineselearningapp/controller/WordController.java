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
    public ResponseEntity<Map<String, Object>> addWords(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();

        try {
            String word = request.get("word");
            String pinyin = request.get("pinyin");
            String definition = request.get("definition");

            if (word == null || word.trim().isEmpty()) {
                response.put("success", false);
                response.put("message", "Word cannot be empty");
                return ResponseEntity.badRequest().body(response);
            }

            Word newWord = new Word();
            newWord.setWord(word.trim());
            newWord.setPinyin(pinyin != null ? pinyin.trim() : "");
            newWord.setDefinition(definition != null ? definition.trim() : "");

            Word savedWord = wordService.addSingleWord(newWord);

            response.put("success", true);
            response.put("message", "Word added successfully");
            response.put("addedCount", 1);
            response.put("totalWords", wordService.getTotalWordCount());
            response.put("word", savedWord);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error adding word: " + e.getMessage());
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

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateWord(@PathVariable Long id, @RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();

        try {
            String definition = request.get("definition");
            String pinyin = request.get("pinyin");

            Word updatedWord = wordService.updateWord(id, pinyin, definition);

            if (updatedWord != null) {
                response.put("success", true);
                response.put("message", "Word updated successfully");
                response.put("word", updatedWord);
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("message", "Word not found");
                return ResponseEntity.badRequest().body(response);
            }
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error updating word: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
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
