package com.chineselearningapp.service;

import com.chineselearningapp.entity.Word;
import com.chineselearningapp.repository.WordRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class WordService {

    private final WordRepository wordRepository;

    public WordService(WordRepository wordRepository) {
        this.wordRepository = wordRepository;
    }

    public List<Word> addWordsFromText(String text) {
        List<Word> addedWords = new ArrayList<>();

        if (text == null || text.isBlank()) {
            return addedWords;
        }

        String[] lines = text.split("\\n");

        for (String line : lines) {
            String trimmedWord = line.trim();

            if (!trimmedWord.isEmpty()) {
                if (!wordRepository.existsByWord(trimmedWord)) {
                    Word word = new Word(trimmedWord);
                    Word savedWord = wordRepository.save(word);
                    addedWords.add(savedWord);
                }
            }
        }

        return addedWords;
    }

    public List<Word> getAllWords() {
        return wordRepository.findAll().stream()
                .sorted((w1, w2) -> w2.getCreatedAt().compareTo(w1.getCreatedAt()))
                .collect(Collectors.toList());
    }

    public Word getWordById(Long id) {
        return wordRepository.findById(id).orElse(null);
    }

    public void deleteWord(Long id) {
        wordRepository.deleteById(id);
    }

    public int getTotalWordCount() {
        return (int) wordRepository.count();
    }
}
