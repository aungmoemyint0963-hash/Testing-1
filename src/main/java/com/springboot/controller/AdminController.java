package com.springboot.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.springboot.entity.Category;
import com.springboot.entity.Video;
import com.springboot.service.CategoryService;
import com.springboot.service.UserService;
import com.springboot.service.VideoService;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:3000") // React နဲ့ ချိတ်ဖို့
public class AdminController {

    @Autowired private CategoryService categoryService;
    @Autowired private UserService userService;
    @Autowired private VideoService videoService;

    // --- ၁။ Dashboard Statistics (Summary) ---
    @GetMapping("/dashboard/stats")
    public ResponseEntity<Map<String, Object>> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        // မင်းရဲ့ ပုံထဲကအတိုင်း count logic တွေကို ခေါ်သုံးထားပါတယ်
        stats.put("totalUsers", userService.countAllUsers());
        stats.put("totalVideos", videoService.countAllVideos());
        stats.put("totalCategories", categoryService.countAllCategories());
        return ResponseEntity.ok(stats);
    }

    // --- ၂။ Category Management (Add, Rename, Drop) ---
    
    @GetMapping("/categories/all")
    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @PostMapping("/categories/add")
    public ResponseEntity<?> addCategory(@RequestParam String name) {
        try {
            Category newCategory = categoryService.addCategory(name);
            return ResponseEntity.ok(newCategory);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/categories/rename/{id}")
    public ResponseEntity<?> renameCategory(@PathVariable Integer id, @RequestParam String name) {
        try {
            Category updatedCategory = categoryService.renameCategory(id, name);
            return ResponseEntity.ok(updatedCategory);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/categories/delete/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable Integer id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.ok("Category and its associations deleted successfully");
    }

    // --- ၃။ User Management (Ban/Unban) ---
    
    @PutMapping("/users/ban/{id}")
    public ResponseEntity<String> banUser(@PathVariable Integer id) {
        userService.toggleUserBan(id, true);
        return ResponseEntity.ok("User has been banned");
    }

    @PutMapping("/users/unban/{id}")
    public ResponseEntity<String> unbanUser(@PathVariable Integer id) {
        userService.toggleUserBan(id, false);
        return ResponseEntity.ok("User has been unbanned");
    }
 // --- Video Moderation ---

 // Dashboard မှာ Video အားလုံးကို စာရင်းကြည့်ဖို့
 @GetMapping("/videos/all")
 public ResponseEntity<List<Video>> getAllVideosForAdmin() {
     return ResponseEntity.ok(videoService.getAllVideos());
 }

 // မသင့်တော်တဲ့ Video ကို Dashboard ကနေ ဖျက်ချဖို့
 @DeleteMapping("/videos/delete/{id}")
 public ResponseEntity<String> adminDeleteVideo(@PathVariable Integer id) {
     videoService.deleteVideoByAdmin(id);
     return ResponseEntity.ok("Video and associated files deleted by Admin");
 }
}