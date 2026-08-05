package com.chineselearningapp.service;

import com.chineselearningapp.dto.AddWordsRequest;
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

    public List<Word> addWordsWithPinyin(List<AddWordsRequest.WordEntry> wordEntries) {
        List<Word> addedWords = new ArrayList<>();

        if (wordEntries == null || wordEntries.isEmpty()) {
            return addedWords;
        }

        for (AddWordsRequest.WordEntry entry : wordEntries) {
            String word = entry.getWord() != null ? entry.getWord().trim() : "";
            String pinyin = entry.getPinyin() != null ? entry.getPinyin().trim() : "";

            if (!word.isEmpty() && !wordRepository.existsByWord(word)) {
                Word newWord = new Word(word);
                if (!pinyin.isEmpty()) {
                    newWord.setPinyin(pinyin);
                }
                Word savedWord = wordRepository.save(newWord);
                addedWords.add(savedWord);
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

    public Word addSingleWord(Word word) {
        if (word.getWord() == null || word.getWord().trim().isEmpty()) {
            throw new IllegalArgumentException("Word cannot be empty");
        }

        String wordStr = word.getWord().trim();

        if (wordRepository.existsByWord(wordStr)) {
            throw new IllegalArgumentException("Word already exists");
        }

        word.setWord(wordStr);
        if (word.getPinyin() != null) {
            word.setPinyin(word.getPinyin().trim());
        }
        if (word.getDefinition() != null) {
            word.setDefinition(word.getDefinition().trim());
        }

        return wordRepository.save(word);
    }
}
