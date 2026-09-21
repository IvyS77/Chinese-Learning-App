package com.ChineseLearningApp.service;

import com.chineselearningapp.service.DictionaryService;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class DictionaryServiceTest {

    @Test
    void autoFill_shouldHandleCommonWordWithoutDictionaryEntry() {
        DictionaryService dictionaryService = new DictionaryService();

        Map<String, String> result = dictionaryService.autoFill("你好", "", "");

        assertNotNull(result);
        assertEquals("你好", result.get("hanzi"));
        assertEquals("nǐ hǎo", result.get("pinyin"));
        assertEquals("hello", result.get("english"));
    }

    @Test
    void autoFill_shouldUseFallbackForCommonMultiCharacterWords() {
        DictionaryService dictionaryService = new DictionaryService();

        Map<String, String> result = dictionaryService.autoFill("玩具", "", "");

        assertNotNull(result);
        assertEquals("玩具", result.get("hanzi"));
        assertEquals("wán jù", result.get("pinyin"));
        assertEquals("toy", result.get("english"));
    }
}
