package com.chineselearningapp.controller;

import com.chineselearningapp.entity.Category;
import com.chineselearningapp.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*", maxAge = 3600)
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping("/create")
    public ResponseEntity<Map<String, Object>> createCategory(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();

        try {
            String name = request.get("name");
            String description = request.get("description");
            String icon = request.getOrDefault("icon", "📁");

            if (name == null || name.trim().isEmpty()) {
                response.put("success", false);
                response.put("message", "Category name is required");
                return ResponseEntity.badRequest().body(response);
            }

            Category category = categoryService.createCategory(name, description, icon);

            response.put("success", true);
            response.put("message", "Category created successfully");
            response.put("category", Map.of(
                    "id", category.getId(),
                    "name", category.getName(),
                    "icon", category.getIcon(),
                    "description", category.getDescription()
            ));

            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error creating category: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @GetMapping("/all")
    public ResponseEntity<Map<String, Object>> getAllCategories() {
        Map<String, Object> response = new HashMap<>();

        try {
            List<Category> categories = categoryService.getAllCategories();

            response.put("success", true);
            response.put("totalCount", categories.size());
            response.put("categories", categories.stream().map(c -> Map.of(
                    "id", c.getId(),
                    "name", c.getName(),
                    "icon", c.getIcon(),
                    "description", c.getDescription(),
                    "wordCount", c.getWords().size()
            )).toList());

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error fetching categories: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/{categoryId}/add-word/{wordId}")
    public ResponseEntity<Map<String, Object>> addWordToCategory(
            @PathVariable Long categoryId,
            @PathVariable Long wordId) {
        Map<String, Object> response = new HashMap<>();

        try {
            categoryService.addWordToCategory(categoryId, wordId);

            response.put("success", true);
            response.put("message", "Word added to category successfully");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @DeleteMapping("/{categoryId}/remove-word/{wordId}")
    public ResponseEntity<Map<String, Object>> removeWordFromCategory(
            @PathVariable Long categoryId,
            @PathVariable Long wordId) {
        Map<String, Object> response = new HashMap<>();

        try {
            categoryService.removeWordFromCategory(categoryId, wordId);

            response.put("success", true);
            response.put("message", "Word removed from category successfully");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteCategory(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();

        try {
            categoryService.deleteCategory(id);

            response.put("success", true);
            response.put("message", "Category deleted successfully");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
