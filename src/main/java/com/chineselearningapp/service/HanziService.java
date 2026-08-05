package com.chineselearningapp.service;

import com.chineselearningapp.entity.HanziEntry;
import com.chineselearningapp.repository.HanziRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class HanziService {
    @Autowired
    private HanziRepository hanziRepository;

    public Map<String, String> autoFill(String hanzi, String pinyin, String english) {
        Map<String, String> result = new HashMap<>();
        result.put("hanzi", hanzi != null ? hanzi : "");
        result.put("pinyin", pinyin != null ? pinyin : "");
        result.put("english", english != null ? english : "");

        try {
            // 如果提供了汉字，查询拼音和英文
            if (hanzi != null && !hanzi.isEmpty()) {
                Optional<HanziEntry> entry = hanziRepository.findByHanzi(hanzi);
                if (entry.isPresent()) {
                    result.put("hanzi", entry.get().getHanzi());
                    result.put("pinyin", entry.get().getPinyin());
                    result.put("english", entry.get().getEnglish());
                    return result;
                }
            }

            // 如果提供了拼音，查询汉字和英文
            if (pinyin != null && !pinyin.isEmpty()) {
                List<HanziEntry> entries = hanziRepository.findByPinyinIgnoreCase(pinyin);
                if (!entries.isEmpty()) {
                    HanziEntry entry = entries.get(0);
                    result.put("hanzi", entry.getHanzi());
                    result.put("pinyin", entry.getPinyin());
                    result.put("english", entry.getEnglish());
                    return result;
                }
            }

            // 如果提供了英文，查询汉字和拼音
            if (english != null && !english.isEmpty()) {
                String searchEnglish = english.toLowerCase();
                List<HanziEntry> entries = hanziRepository.findByEnglishContainingIgnoreCase(english);

                if (!entries.isEmpty()) {
                    // 优先返回完全匹配或最相关的结果
                    HanziEntry bestMatch = entries.stream()
                        .filter(e -> e.getEnglish().toLowerCase().contains(searchEnglish))
                        .findFirst()
                        .orElse(entries.get(0));

                    result.put("hanzi", bestMatch.getHanzi());
                    result.put("pinyin", bestMatch.getPinyin());
                    result.put("english", bestMatch.getEnglish());
                    return result;
                }
            }
        } catch (Exception e) {
            // 字典查询失败，返回用户输入的内容
            e.printStackTrace();
        }

        return result;
    }
}
