package com.chineselearningapp.dto;

import java.util.List;

public class AddWordsRequest {
    private String text;
    private List<WordEntry> words;

    public AddWordsRequest() {}

    public AddWordsRequest(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public List<WordEntry> getWords() {
        return words;
    }

    public void setWords(List<WordEntry> words) {
        this.words = words;
    }

    public static class WordEntry {
        private String word;
        private String pinyin;

        public WordEntry() {}

        public WordEntry(String word, String pinyin) {
            this.word = word;
            this.pinyin = pinyin;
        }

        public String getWord() {
            return word;
        }

        public void setWord(String word) {
            this.word = word;
        }

        public String getPinyin() {
            return pinyin;
        }

        public void setPinyin(String pinyin) {
            this.pinyin = pinyin;
        }
    }
}
