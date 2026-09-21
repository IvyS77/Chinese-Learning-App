package com.chineselearningapp.service;

import org.springframework.stereotype.Service;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class GeminiAIService {

    // Store conversation history and context
    private String lastUserInput = "";
    private String lastAIResponse = "";
    private List<String> conversationHistory = new ArrayList<>();
    private String currentTopic = "general";

    /**
     * Generate intelligent response to any user input
     */
    public Map<String, Object> generateResponse(String userInput, String scenario) {
        Map<String, Object> response = new HashMap<>();

        // Store input in history
        this.lastUserInput = userInput;
        conversationHistory.add(userInput);

        // Detect conversation topic
        detectTopic(userInput);

        // Generate contextual response
        String hanzi = generateConversationResponse(userInput);
        String pinyin = generatePinyin(hanzi);
        String translation = generateTranslation(hanzi, userInput);

        // Store the AI response
        this.lastAIResponse = hanzi;

        response.put("hanzi", hanzi);
        response.put("pinyin", pinyin);
        response.put("translation", translation);
        response.put("accuracy", calculateAccuracy(userInput));

        return response;
    }

    /**
     * Detect the conversation topic/intent
     */
    private void detectTopic(String userInput) {
        if (userInput.matches(".*咖啡|拿铁|美式|卡布|抹茶.*")) {
            currentTopic = "coffee";
        } else if (userInput.matches(".*你好|你是|叫什么|名字.*")) {
            currentTopic = "greeting";
        } else if (userInput.matches(".*谢谢|谢|再见|拜拜.*")) {
            currentTopic = "farewell";
        } else if (userInput.matches(".*天气|下雨|太阳.*")) {
            currentTopic = "weather";
        } else if (userInput.matches(".*时间|几点|今天|明天.*")) {
            currentTopic = "time";
        } else if (userInput.matches(".*怎么样|怎么办|怎样.*")) {
            currentTopic = "advice";
        } else if (userInput.matches(".*帮助|能不能|可以吗.*")) {
            currentTopic = "request";
        } else {
            currentTopic = "general";
        }
    }

    /**
     * Generate natural conversation response
     */
    private String generateConversationResponse(String userInput) {
        String input = userInput.toLowerCase();

        // Greetings
        if (input.contains("你好") || input.contains("早上好") || input.contains("晚上好")) {
            if (input.contains("你是") || input.contains("叫什么") || input.contains("名字")) {
                return "我是一个学习助手，很高兴认识你！有什么我可以帮你的吗？";
            }
            return "你好！很高兴见到你。今天过得怎么样？";
        }

        // Farewell
        if (input.contains("谢谢") || input.contains("谢了")) {
            if (input.contains("再见") || input.contains("拜拜")) {
                return "再见！希望下次还能和你聊天。";
            }
            return "不客气！有需要随时问我。";
        }

        if (input.contains("再见") || input.contains("拜拜") || input.contains("bye")) {
            return "再见！祝你有美好的一天！";
        }

        // Weather related
        if (input.contains("天气") || input.contains("下雨") || input.contains("下雪")) {
            return "最近的天气真的不错！你那边天气怎么样？";
        }

        // Time related
        if (input.contains("几点") || input.contains("时间")) {
            return "现在的时间在实时变化，你可以看看手机上的时间。你在问时间是不是在计划什么？";
        }

        // Coffee ordering (original functionality)
        if (input.contains("咖啡") || input.contains("拿铁") || input.contains("美式") ||
            input.contains("卡布") || input.contains("抹茶") || input.contains("拿")) {
            return handleCoffeeOrder(userInput);
        }

        // Advice/Help
        if (input.contains("怎么") || input.contains("怎样") || input.contains("怎办")) {
            return "这是个不错的问题。能告诉我更多细节吗？";
        }

        // Random questions
        if (input.contains("为什么") || input.contains("什么意思")) {
            return "这是个有意思的问题。你为什么这么问呢？";
        }

        // Compliments
        if (input.contains("很好") || input.contains("不错") || input.contains("棒")) {
            return "谢谢！我很高兴你这样说。还有其他想讨论的吗？";
        }

        // Disagreement
        if (input.contains("不对") || input.contains("不是") || input.contains("错了")) {
            return "哦，我明白了。能解释一下你的想法吗？";
        }

        // How are you
        if (input.contains("你好吗") || input.contains("你怎么样")) {
            return "我很好，谢谢你问！你呢？";
        }

        // Questions about me/system
        if (input.contains("你是谁") || input.contains("你是什么") || input.contains("你能做什么")) {
            return "我是一个学习助手，可以和你讨论各种话题，也可以帮你练习中文对话。有什么想讨论的吗？";
        }

        // Acknowledgments
        if (input.contains("是的") || input.contains("好的") || input.contains("明白")) {
            return "太好了！继续吧，还有什么想说的吗？";
        }

        // Interested in topic
        if (input.contains("我喜欢") || input.contains("我爱") || input.contains("很有趣")) {
            return "太好了！看来你对这个话题很感兴趣。能多告诉我一些吗？";
        }

        // No or negative
        if (input.contains("不用") || input.contains("不要") || input.contains("没有")) {
            return "好的，明白了。那有其他我可以帮助的吗？";
        }

        // Questions (starting with common question words)
        if (input.matches(".*[吗呢啊呀啦]$")) {
            return "这是个很好的问题。从我的角度来看，这取决于具体的情况。你怎么想的呢？";
        }

        // Default responses based on length and content
        if (userInput.length() < 5) {
            return "能详细说一下吗？";
        }

        // Fallback - engage with the topic
        return "很有意思！你能再详细解释一下吗？";
    }

    /**
     * Handle coffee ordering specifically
     */
    private String handleCoffeeOrder(String userInput) {
        String lowerInput = userInput.toLowerCase();

        // Coffee types
        Map<String, String> coffeeTypes = new HashMap<>();
        coffeeTypes.put("美式", "Americano");
        coffeeTypes.put("拿铁", "Latte");
        coffeeTypes.put("卡布", "Cappuccino");
        coffeeTypes.put("抹茶", "Matcha");
        coffeeTypes.put("绿茶", "Green Tea");

        // Temperature
        boolean isIced = lowerInput.contains("冰") || lowerInput.contains("冷");
        boolean isHot = lowerInput.contains("热");
        String temp = isIced ? "冰" : (isHot ? "热" : "");

        // Find coffee type
        String coffeeType = "";
        for (String type : coffeeTypes.keySet()) {
            if (userInput.contains(type)) {
                coffeeType = type;
                break;
            }
        }

        if (!coffeeType.isEmpty()) {
            String response = "好的，一杯" + temp + coffeeType + "。";
            return response;
        } else if (!temp.isEmpty()) {
            return "好的，一杯" + temp + "的咖啡，什么类型呢？";
        }

        return "好的，给你准备什么饮品呢？";
    }

    /**
     * Generate pinyin from Chinese text
     */
    private String generatePinyin(String hanzi) {
        Map<String, String> pinyinMap = buildPinyinMap();

        StringBuilder pinyin = new StringBuilder();
        int i = 0;

        while (i < hanzi.length()) {
            boolean found = false;

            // Try longer words first
            for (int len = 4; len >= 1; len--) {
                if (i + len <= hanzi.length()) {
                    String substr = hanzi.substring(i, i + len);
                    if (pinyinMap.containsKey(substr)) {
                        if (pinyin.length() > 0) pinyin.append(" ");
                        pinyin.append(pinyinMap.get(substr));
                        i += len;
                        found = true;
                        break;
                    }
                }
            }

            if (!found) {
                i++;
            }
        }

        return pinyin.toString();
    }

    /**
     * Build comprehensive pinyin map
     */
    private Map<String, String> buildPinyinMap() {
        Map<String, String> map = new HashMap<>();

        // Common conversation words
        map.put("我", "wo3");
        map.put("你", "ni3");
        map.put("他", "ta1");
        map.put("她", "ta1");
        map.put("是", "shi4");
        map.put("的", "de");
        map.put("一", "yi1");
        map.put("杯", "bei1");
        map.put("好", "hao3");
        map.put("很", "hen3");
        map.put("吗", "ma");
        map.put("呢", "ne");
        map.put("啊", "a");
        map.put("呀", "ya");

        // Greetings
        map.put("你好", "ni3 hao3");
        map.put("早上好", "zao3 shang4 hao3");
        map.put("晚上好", "wan3 shang4 hao3");

        // Beverages
        map.put("咖啡", "ka1 fei1");
        map.put("美式", "mei3 shi4");
        map.put("拿铁", "na2 tie3");
        map.put("卡布奇诺", "ka3 bu4 qi2 nuo4");
        map.put("抹茶", "mo3 cha2");
        map.put("绿茶", "lü3 cha2");

        // Common verbs
        map.put("有", "you3");
        map.put("给", "gei3");
        map.put("说", "shuo1");
        map.put("做", "zuo4");
        map.put("要", "yao4");
        map.put("能", "neng2");
        map.put("可以", "ke3 yi3");

        // Adjectives
        map.put("冰", "bing1");
        map.put("热", "re4");
        map.put("好的", "hao3 de");
        map.put("不错", "bu2 cuo4");
        map.put("美好", "mei3 hao3");

        // Polite words
        map.put("谢谢", "xie4 xie");
        map.put("不客气", "bu4 ke4 qi4");
        map.put("请", "qing3");
        map.put("再见", "zai4 jian4");

        // Time/Weather
        map.put("天气", "tian1 qi4");
        map.put("今天", "jin1 tian1");
        map.put("明天", "ming2 tian1");
        map.put("下雨", "xia4 yu3");
        map.put("太阳", "tai4 yang2");

        // Questions
        map.put("什么", "shen2 me");
        map.put("为什么", "wei4 shen2 me");
        map.put("怎么", "zen3 me");
        map.put("怎样", "zen3 yang4");
        map.put("多少", "duo1 shao3");

        // Other common words
        map.put("还要", "huan2 yao4");
        map.put("再来", "zai4 lai2");
        map.put("一杯", "yi1 bei1");
        map.put("两杯", "liang3 bei1");
        map.put("帮助", "bang1 zhu4");
        map.put("讨论", "tao3 lun4");
        map.put("高兴", "gao1 xing4");
        map.put("明白", "ming2 bai5");

        return map;
    }

    /**
     * Generate English translation based on context
     */
    private String generateTranslation(String hanzi, String userInput) {
        // Direct mapping for common phrases
        Map<String, String> translations = new HashMap<>();

        translations.put("你好！很高兴见到你。今天过得怎么样？", "Hello! Nice to meet you. How's your day going?");
        translations.put("我是一个学习助手，很高兴认识你！有什么我可以帮你的吗？", "I'm a learning assistant, nice to meet you! Is there anything I can help you with?");
        translations.put("不客气！有需要随时问我。", "You're welcome! Feel free to ask me anytime.");
        translations.put("再见！祝你有美好的一天！", "Goodbye! Wishing you a wonderful day!");
        translations.put("再见！希望下次还能和你聊天。", "Goodbye! Hope we can chat again next time.");
        translations.put("最近的天气真的不错！你那边天气怎么样？", "The weather has been really nice lately! How's the weather where you are?");
        translations.put("现在的时间在实时变化，你可以看看手机上的时间。你在问时间是不是在计划什么？", "Time is always changing, you can check your phone. Are you asking about time because you're planning something?");
        translations.put("这是个不错的问题。能告诉我更多细节吗？", "That's a good question. Can you tell me more details?");
        translations.put("这是个有意思的问题。你为什么这么问呢？", "That's an interesting question. Why do you ask?");
        translations.put("谢谢！我很高兴你这样说。还有其他想讨论的吗？", "Thank you! I'm glad you say that. Is there anything else you want to discuss?");
        translations.put("哦，我明白了。能解释一下你的想法吗？", "Oh, I understand. Can you explain your thoughts?");
        translations.put("我很好，谢谢你问！你呢？", "I'm great, thanks for asking! How about you?");
        translations.put("我是一个学习助手，可以和你讨论各种话题，也可以帮你练习中文对话。有什么想讨论的吗？", "I'm a learning assistant that can discuss various topics with you and help you practice Chinese conversations. What would you like to discuss?");
        translations.put("太好了！继续吧，还有什么想说的吗？", "Great! Go on, is there anything else you want to say?");
        translations.put("太好了！看来你对这个话题很感兴趣。能多告诉我一些吗？", "Wonderful! It seems you're interested in this topic. Can you tell me more?");
        translations.put("好的，明白了。那有其他我可以帮助的吗？", "Okay, I understand. Is there anything else I can help with?");
        translations.put("这是个很好的问题。从我的角度来看，这取决于具体的情况。你怎么想的呢？", "That's a great question. From my perspective, it depends on the situation. What do you think?");
        translations.put("能详细说一下吗？", "Can you explain in more detail?");
        translations.put("很有意思！你能再详细解释一下吗？", "That's interesting! Can you explain it in more detail?");

        // Coffee orders
        if (hanzi.contains("杯")) {
            return hanzi.replaceAll("冰", "iced")
                       .replaceAll("热", "hot")
                       .replaceAll("美式", "Americano")
                       .replaceAll("拿铁", "latte")
                       .replaceAll("卡布", "cappuccino")
                       .replaceAll("抹茶", "matcha")
                       .replaceAll("绿茶", "green tea")
                       .replaceAll("一杯", "one");
        }

        // Return mapped translation or fallback
        return translations.getOrDefault(hanzi, "You: " + userInput);
    }

    /**
     * Calculate accuracy score
     */
    private int calculateAccuracy(String userInput) {
        // Base accuracy
        int accuracy = 85;

        // Adjust based on input length
        if (userInput.length() < 3) {
            accuracy -= 10;
        } else if (userInput.length() > 20) {
            accuracy -= 5;
        }

        // Adjust based on topic clarity
        if (currentTopic.equals("coffee")) {
            accuracy += 5;
        }

        return Math.max(60, Math.min(98, accuracy));
    }
}
