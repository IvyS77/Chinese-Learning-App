package com.chineselearningapp.dto;

public class AddWordsRequest {
    private String text;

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
}
