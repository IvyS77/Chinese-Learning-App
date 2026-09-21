package com.chineselearningapp.controller;

import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api/usage")
@CrossOrigin(origins = "*")
public class UsageController {

    // Simple in-memory storage for usage tracking (in production, use database)
    private static Map<String, List<LocalDate>> userUsageMap = new HashMap<>();
    private static Map<String, LocalDateTime> lastActiveMap = new HashMap<>();

    /**
     * Record user's daily usage
     */
    @PostMapping("/record")
    public Map<String, Object> recordUsage(@RequestBody Map<String, String> request) {
        String userEmail = request.getOrDefault("userEmail", "anonymous");
        LocalDate today = LocalDate.now();

        // Track usage
        userUsageMap.computeIfAbsent(userEmail, k -> new ArrayList<>())
                .stream()
                .filter(d -> !d.equals(today))
                .findFirst();

        List<LocalDate> usageDates = userUsageMap.get(userEmail);
        if (!usageDates.contains(today)) {
            usageDates.add(today);
        }

        lastActiveMap.put(userEmail, LocalDateTime.now());

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("streak", calculateStreak(userEmail));
        response.put("totalDays", usageDates.size());
        return response;
    }

    /**
     * Get user's streak
     */
    @GetMapping("/streak")
    public Map<String, Object> getStreak(@RequestParam String userEmail) {
        int streak = calculateStreak(userEmail);

        Map<String, Object> response = new HashMap<>();
        response.put("streak", streak);
        response.put("totalDays", userUsageMap.getOrDefault(userEmail, new ArrayList<>()).size());
        return response;
    }

    /**
     * Calculate consecutive days streak
     */
    private int calculateStreak(String userEmail) {
        List<LocalDate> usageDates = userUsageMap.getOrDefault(userEmail, new ArrayList<>());

        if (usageDates.isEmpty()) {
            return 0;
        }

        // Sort dates in descending order
        List<LocalDate> sortedDates = new ArrayList<>(usageDates);
        Collections.sort(sortedDates, Collections.reverseOrder());

        int streak = 1;
        LocalDate currentDate = sortedDates.get(0);

        // Check if today is included, if not, streak is broken
        if (!currentDate.equals(LocalDate.now())) {
            LocalDate yesterday = LocalDate.now().minusDays(1);
            if (!currentDate.equals(yesterday)) {
                return 0;
            }
        }

        // Count consecutive days
        for (int i = 1; i < sortedDates.size(); i++) {
            LocalDate prevDate = sortedDates.get(i);
            LocalDate expectedDate = currentDate.minusDays(i);

            if (prevDate.equals(expectedDate)) {
                streak++;
            } else {
                break;
            }
        }

        return streak;
    }

    /**
     * Get greeting based on time of day with pinyin and translation
     */
    @GetMapping("/greeting")
    public Map<String, Object> getGreeting() {
        LocalDateTime now = LocalDateTime.now();
        int hour = now.getHour();

        String greeting;
        String pinyin;
        String translation;
        String emoji;
        String timeOfDay;

        if (hour >= 5 && hour < 12) {
            greeting = "早上好";
            pinyin = "zao3 shang4 hao3";
            translation = "Good morning";
            emoji = "☀️";
            timeOfDay = "morning";
        } else if (hour >= 12 && hour < 18) {
            greeting = "下午好";
            pinyin = "xia4 wu3 hao3";
            translation = "Good afternoon";
            emoji = "🌤️";
            timeOfDay = "afternoon";
        } else if (hour >= 18 && hour < 21) {
            greeting = "晚上好";
            pinyin = "wan3 shang4 hao3";
            translation = "Good evening";
            emoji = "🌆";
            timeOfDay = "evening";
        } else {
            greeting = "晚安";
            pinyin = "wan3 an1";
            translation = "Good night";
            emoji = "🌙";
            timeOfDay = "night";
        }

        Map<String, Object> response = new HashMap<>();
        response.put("greeting", greeting);
        response.put("pinyin", pinyin);
        response.put("translation", translation);
        response.put("emoji", emoji);
        response.put("timeOfDay", timeOfDay);
        response.put("hour", hour);
        return response;
    }
}
