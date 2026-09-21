package com.chineselearningapp.service;

import org.springframework.stereotype.Service;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DictionaryService {

    private static final Map<String, String> FALLBACK_PINYIN_MAP = createFallbackPinyinMap();
    private static final Map<String, String[]> FALLBACK_ENGLISH_MAP = createFallbackEnglishMap();
    private static final Map<String, String> FALLBACK_HANZI_ENGLISH_MAP = createFallbackHanziEnglishMap();

    private final Map<String, String> hanziPinyinMap = new HashMap<>();  // hanzi -> pinyin
    private final Map<String, DictionaryEntry> wordDict = new HashMap<>();  // multi-char words
    private final Map<String, String> pinyinHanziMap = new HashMap<>();  // pinyin -> hanzi (for reverse lookup)
    private final List<DictionaryEntry> allWords = new ArrayList<>();

    private static Map<String, String> createFallbackPinyinMap() {
        Map<String, String> fallback = new HashMap<>();
        fallback.put("你", "nǐ");
        fallback.put("好", "hǎo");
        fallback.put("我", "wǒ");
        fallback.put("他", "tā");
        fallback.put("她", "tā");
        fallback.put("是", "shì");
        fallback.put("吗", "ma");
        fallback.put("呢", "ne");
        fallback.put("学", "xué");
        fallback.put("习", "xí");
        fallback.put("上", "shàng");
        fallback.put("下", "xià");
        fallback.put("中", "zhōng");
        fallback.put("人", "rén");
        fallback.put("天", "tiān");
        fallback.put("地", "dì");
        fallback.put("日", "rì");
        fallback.put("月", "yuè");
        fallback.put("老师", "lǎo shī");
        fallback.put("学生", "xué sheng");
        fallback.put("朋友", "péng you");
        fallback.put("学习", "xué xí");
        fallback.put("工作", "gōng zuò");
        fallback.put("休息", "xiū xi");
        fallback.put("阅读", "yuè dú");
        fallback.put("写作", "xiě zuò");
        fallback.put("语言", "yǔ yán");
        fallback.put("玩具", "wán jù");
        fallback.put("汽车", "qì chē");
        fallback.put("球", "qiú");
        fallback.put("翻译", "fān yì");
        fallback.put("考试", "kǎo shì");
        fallback.put("谢谢", "xiè xie");
        fallback.put("你好", "nǐ hǎo");
        fallback.put("早上好", "zǎo shang hǎo");
        fallback.put("晚上好", "wǎn shang hǎo");
        fallback.put("早安", "zǎo ān");
        fallback.put("午安", "wǔ ān");
        fallback.put("晚安", "wǎn ān");
        fallback.put("再见", "zài jiàn");
        fallback.put("谢谢你", "xiè xie nǐ");
        fallback.put("很高兴", "hěn gāo xìng");
        fallback.put("我们", "wǒ men");
        fallback.put("你好吗", "nǐ hǎo ma");
        fallback.put("我喜欢你", "wǒ xǐ huan nǐ");
        fallback.put("我喜欢", "wǒ xǐ huan");
        fallback.put("喜欢", "xǐ huan");
        fallback.put("书", "shū");
        fallback.put("吃饭", "chī fàn");
        fallback.put("喝水", "hē shuǐ");
        fallback.put("看书", "kàn shū");
        fallback.put("工作", "gōng zuò");
        fallback.put("学校", "xué xiào");
        fallback.put("家", "jiā");
        fallback.put("朋友", "péng you");
        return fallback;
    }

    private static Map<String, String[]> createFallbackEnglishMap() {
        Map<String, String[]> fallback = new HashMap<>();
        fallback.put("hello", new String[]{"你好", "nǐ hǎo"});
        fallback.put("hi", new String[]{"你好", "nǐ hǎo"});
        fallback.put("good", new String[]{"好", "hǎo"});
        fallback.put("well", new String[]{"好", "hǎo"});
        fallback.put("you", new String[]{"你", "nǐ"});
        fallback.put("i", new String[]{"我", "wǒ"});
        fallback.put("me", new String[]{"我", "wǒ"});
        fallback.put("study", new String[]{"学习", "xué xí"});
        fallback.put("learn", new String[]{"学习", "xué xí"});
        fallback.put("teacher", new String[]{"老师", "lǎo shī"});
        fallback.put("student", new String[]{"学生", "xué sheng"});
        fallback.put("friend", new String[]{"朋友", "péng you"});
        fallback.put("language", new String[]{"语言", "yǔ yán"});
        fallback.put("toy", new String[]{"玩具", "wán jù"});
        fallback.put("toys", new String[]{"玩具", "wán jù"});
        fallback.put("car", new String[]{"汽车", "qì chē"});
        fallback.put("ball", new String[]{"球", "qiú"});
        fallback.put("translate", new String[]{"翻译", "fān yì"});
        fallback.put("exam", new String[]{"考试", "kǎo shì"});
        fallback.put("thanks", new String[]{"谢谢", "xiè xie"});
        fallback.put("thank you", new String[]{"谢谢你", "xiè xie nǐ"});
        fallback.put("goodbye", new String[]{"再见", "zài jiàn"});
        fallback.put("bye", new String[]{"再见", "zài jiàn"});
        fallback.put("morning", new String[]{"早上好", "zǎo shang hǎo"});
        fallback.put("good morning", new String[]{"早上好", "zǎo shang hǎo"});
        fallback.put("good night", new String[]{"晚安", "wǎn ān"});
        fallback.put("book", new String[]{"书", "shū"});
        fallback.put("eat", new String[]{"吃饭", "chī fàn"});
        fallback.put("drink", new String[]{"喝水", "hē shuǐ"});
        fallback.put("read", new String[]{"看书", "kàn shū"});
        fallback.put("school", new String[]{"学校", "xué xiào"});
        fallback.put("home", new String[]{"家", "jiā"});
        return fallback;
    }

    private static Map<String, String> createFallbackHanziEnglishMap() {
        Map<String, String> fallback = new HashMap<>();
        fallback.put("你好", "hello");
        fallback.put("早上好", "good morning");
        fallback.put("晚上好", "good evening");
        fallback.put("再见", "goodbye");
        fallback.put("谢谢", "thanks");
        fallback.put("谢谢你", "thank you");
        fallback.put("学习", "study");
        fallback.put("老师", "teacher");
        fallback.put("学生", "student");
        fallback.put("朋友", "friend");
        fallback.put("语言", "language");
        fallback.put("玩具", "toy");
        fallback.put("汽车", "car");
        fallback.put("球", "ball");
        fallback.put("翻译", "translate");
        fallback.put("考试", "exam");
        fallback.put("家", "home");
        fallback.put("学校", "school");
        fallback.put("书", "book");
        fallback.put("吃饭", "eat");
        fallback.put("喝水", "drink");
        fallback.put("看书", "read");
        fallback.put("好", "good");
        fallback.put("你", "you");
        fallback.put("我", "I");
        fallback.put("我们", "we");
        return fallback;
    }

    private static class DictionaryEntry {
        String hanzi;
        String pinyin;
        String english;

        DictionaryEntry(String hanzi, String pinyin, String english) {
            this.hanzi = hanzi;
            this.pinyin = pinyin;
            this.english = english;
        }
    }

    public DictionaryService() {
        loadHanziPinyinMap();
        loadWordDictionary();
        buildIndexes();
    }

    /**
     * Load comprehensive hanzi->pinyin mapping (1695+ characters)
     */
    private void loadHanziPinyinMap() {
        try (InputStream is = getClass().getResourceAsStream("/hanzi_pinyin.txt")) {
            if (is != null) {
                BufferedReader reader = new BufferedReader(new InputStreamReader(is, "UTF-8"));
                String line;
                while ((line = reader.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty() || line.startsWith("#")) continue;

                    String[] parts = line.split("\\|");
                    if (parts.length == 2) {
                        String hanzi = parts[0].trim();
                        String pinyin = parts[1].trim();
                        if (!hanzi.isEmpty() && !pinyin.isEmpty()) {
                            hanziPinyinMap.put(hanzi, pinyin);
                        }
                    }
                }
                System.out.println("✓ Loaded " + hanziPinyinMap.size() + " hanzi-pinyin mappings");
            }
        } catch (Exception e) {
            System.err.println("Error loading hanzi-pinyin map: " + e.getMessage());
        }
    }

    /**
     * Load word dictionary (1193+ words with English translations)
     */
    private void loadWordDictionary() {
        try (InputStream is = getClass().getResourceAsStream("/chinese_vocab.txt")) {
            if (is != null) {
                BufferedReader reader = new BufferedReader(new InputStreamReader(is, "UTF-8"));
                String line;
                while ((line = reader.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty() || line.startsWith("#")) continue;

                    String[] parts = line.split("\\|");
                    if (parts.length == 3) {
                        String hanzi = parts[0].trim();
                        String pinyin = parts[1].trim();
                        String english = parts[2].trim();

                        if (!hanzi.isEmpty()) {
                            DictionaryEntry entry = new DictionaryEntry(hanzi, pinyin, english);
                            allWords.add(entry);
                            wordDict.put(hanzi, entry);
                        }
                    }
                }
                System.out.println("✓ Loaded " + allWords.size() + " vocabulary words");
            }
        } catch (Exception e) {
            System.err.println("Error loading word dictionary: " + e.getMessage());
        }
    }

    private void buildIndexes() {
        for (DictionaryEntry entry : allWords) {
            String cleanPinyin = removeToneMarks(entry.pinyin).toLowerCase();
            pinyinHanziMap.put(cleanPinyin, entry.hanzi);
        }
        for (Map.Entry<String, String> entry : FALLBACK_PINYIN_MAP.entrySet()) {
            pinyinHanziMap.put(removeToneMarks(entry.getValue()).toLowerCase(), entry.getKey());
        }
    }

    /**
     * Auto-fill: Accept hanzi/pinyin/English and return all three
     * Now supports ANY Chinese character, not just dictionary words!
     */
    public Map<String, String> autoFill(String hanzi, String pinyin, String english) {
        Map<String, String> result = new HashMap<>();

        if (hanzi != null && !hanzi.trim().isEmpty()) {
            result.put("hanzi", hanzi.trim());
        }
        if (pinyin != null && !pinyin.trim().isEmpty()) {
            result.put("pinyin", pinyin.trim());
        }
        if (english != null && !english.trim().isEmpty()) {
            result.put("english", english.trim());
        }

        // 1. Check if it's in word dictionary first (gets English translation)
        if (!isBlank(hanzi)) {
            DictionaryEntry wordEntry = wordDict.get(hanzi.trim());
            if (wordEntry != null) {
                result.put("hanzi", wordEntry.hanzi);
                result.put("pinyin", wordEntry.pinyin);
                result.put("english", wordEntry.english);
                return result;
            }

            String fallbackPinyin = FALLBACK_PINYIN_MAP.get(hanzi.trim());
            String fallbackEnglish = FALLBACK_HANZI_ENGLISH_MAP.get(hanzi.trim());
            if (!isBlank(fallbackPinyin) || !isBlank(fallbackEnglish)) {
                result.put("hanzi", hanzi.trim());
                if (!isBlank(fallbackPinyin)) {
                    result.put("pinyin", fallbackPinyin);
                }
                if (!isBlank(fallbackEnglish)) {
                    result.put("english", fallbackEnglish);
                }
                if (isBlank(result.get("english")) && !isBlank(fallbackEnglish)) {
                    result.put("english", fallbackEnglish);
                }
                return result;
            }

            // 2. Not in dictionary, but try to auto-generate pinyin from hanzi-pinyin map
            String autoGeneratedPinyin = generatePinyinForHanzi(hanzi.trim());
            if (!autoGeneratedPinyin.isEmpty()) {
                result.put("hanzi", hanzi.trim());
                result.put("pinyin", autoGeneratedPinyin);
                if (isBlank(english)) {
                    String generatedEnglish = generateEnglishForHanzi(hanzi.trim());
                    if (!generatedEnglish.isEmpty()) {
                        result.put("english", generatedEnglish);
                    }
                }
                return result;
            }
        }

        // 3. Search by pinyin
        if (!isBlank(pinyin)) {
            String cleanPinyin = normalizePinyinForMatch(pinyin.trim());

            // Try exact word match first
            for (DictionaryEntry entry : allWords) {
                String entryPinyin = normalizePinyinForMatch(entry.pinyin);
                if (matchesPinyinSequence(entryPinyin, cleanPinyin)) {
                    result.put("hanzi", entry.hanzi);
                    result.put("pinyin", entry.pinyin);
                    result.put("english", entry.english);
                    return result;
                }
            }

            // Try single character from hanzi-pinyin map
            for (Map.Entry<String, String> entry : hanziPinyinMap.entrySet()) {
                String normalizedValue = normalizePinyinForMatch(entry.getValue());
                if (matchesPinyinSequence(normalizedValue, cleanPinyin)) {
                    result.put("hanzi", entry.getKey());
                    result.put("pinyin", entry.getValue());
                    if (isBlank(english)) {
                        result.put("english", generateEnglishForHanzi(entry.getKey()));
                    }
                    return result;
                }
            }
        }

        // 4. Search by English
        if (!isBlank(english)) {
            String normalizedEnglish = english.trim().toLowerCase();
            DictionaryEntry found = allWords.stream()
                    .filter(e -> e.english.toLowerCase().contains(normalizedEnglish))
                    .findFirst()
                    .orElse(null);
            if (found != null) {
                result.put("hanzi", found.hanzi);
                result.put("pinyin", found.pinyin);
                result.put("english", found.english);
                return result;
            }

            String[] fallback = FALLBACK_ENGLISH_MAP.get(normalizedEnglish);
            if (fallback != null) {
                result.put("hanzi", fallback[0]);
                result.put("pinyin", fallback[1]);
                result.put("english", english.trim());
                return result;
            }
        }

        if (!result.isEmpty()) {
            if (isBlank(result.get("english")) && !isBlank(hanzi) && !isBlank(pinyin)) {
                result.put("english", "");
            }
            return result;
        }

        return null;
    }

    /**
     * Generate pinyin for hanzi by looking up individual characters
     * Handles multi-character words character by character
     */
    private String generatePinyinForHanzi(String hanzi) {
        if (hanzi == null || hanzi.trim().isEmpty()) {
            return "";
        }

        String trimmed = hanzi.trim();
        String exactFallbackPinyin = FALLBACK_PINYIN_MAP.get(trimmed);
        if (exactFallbackPinyin != null && !exactFallbackPinyin.trim().isEmpty()) {
            return exactFallbackPinyin;
        }

        StringBuilder pinyinBuilder = new StringBuilder();

        for (int i = 0; i < trimmed.length(); i++) {
            String character = trimmed.substring(i, i + 1);
            String charPinyin = hanziPinyinMap.getOrDefault(character, FALLBACK_PINYIN_MAP.get(character));

            if (charPinyin != null) {
                if (pinyinBuilder.length() > 0) {
                    pinyinBuilder.append(" ");
                }
                pinyinBuilder.append(charPinyin);
            }
        }

        return pinyinBuilder.toString();
    }

    /**
     * Generate English definition based on hanzi
     * Returns a description of the character's meaning
     */
    private String generateEnglishForHanzi(String hanzi) {
        if (hanzi == null || hanzi.trim().isEmpty()) {
            return "";
        }

        String trimmed = hanzi.trim();

        DictionaryEntry entry = wordDict.get(trimmed);
        if (entry != null && entry.english != null && !entry.english.trim().isEmpty()) {
            return entry.english;
        }

        String fallbackEnglish = FALLBACK_HANZI_ENGLISH_MAP.get(trimmed);
        if (fallbackEnglish != null && !fallbackEnglish.trim().isEmpty()) {
            return fallbackEnglish;
        }

        // For single characters or unknown words, leave English empty so user can enter it manually.
        return "";
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    /**
     * Remove tone marks from pinyin for comparison
     */
    private String removeToneMarks(String pinyin) {
        return pinyin
                .replaceAll("[āáǎà]", "a")
                .replaceAll("[ēéěè]", "e")
                .replaceAll("[īíǐì]", "i")
                .replaceAll("[ōóǒò]", "o")
                .replaceAll("[ūúǔù]", "u")
                .replaceAll("[ǖǘǚǜü]", "u")
                .replaceAll("[vV]", "u")
                .toLowerCase();
    }

    private String normalizePinyinForMatch(String input) {
        if (input == null) {
            return "";
        }
        String normalized = input.trim().toLowerCase();
        normalized = normalized.replaceAll("[\\s\u3000]+", " ");
        normalized = normalized.replaceAll("[①②③④⑤]", "");
        normalized = normalized.replaceAll("[1-5]", "");
        normalized = normalized.replaceAll("[，,;:。.!?\\-]", " ");
        normalized = removeToneMarks(normalized).replaceAll("\\s+", " ").trim();
        return normalized;
    }

    private boolean matchesPinyinSequence(String candidate, String target) {
        if (candidate == null || target == null) {
            return false;
        }
        if (candidate.equals(target)) {
            return true;
        }
        String[] candidateTokens = candidate.split("\\s+");
        String[] targetTokens = target.split("\\s+");
        if (candidateTokens.length != targetTokens.length) {
            return false;
        }
        for (int i = 0; i < candidateTokens.length; i++) {
            if (!candidateTokens[i].equals(targetTokens[i])) {
                return false;
            }
        }
        return true;
    }
}
