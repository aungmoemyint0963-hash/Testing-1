package com.springboot.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.springboot.entity.Comment;
import com.springboot.service.CommentService;
import com.springboot.service.UserService;
import com.springboot.service.VideoService;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired private CommentService commentService;
    @Autowired private UserService userService;
    @Autowired private VideoService videoService;

    // ၁။ Comment အသစ်ပေးခြင်း
    @PostMapping("/add")
    public ResponseEntity<?> addComment(
            @RequestParam String content,
            @RequestParam Integer userId,
            @RequestParam Integer videoId) {
        
        var user = userService.findById(userId); // UserService မှာ ဒီ method ရှိရပါမယ်
        if (user.isBanned()) { // Entity မှာ isBanned boolean ရှိရပါမယ်
            return ResponseEntity.status(403).body("Your account is banned. You cannot comment.");
        }
        var video = videoService.getVideoById(videoId);
        
        Comment savedComment = commentService.addComment(content, user, video);
        return ResponseEntity.ok(savedComment);
    }

    // ၂။ ဗီဒီယိုတစ်ခုချင်းစီရဲ့ Comment များအားလုံးကို ကြည့်ခြင်း
    @GetMapping("/video/{videoId}")
    public List<Comment> getCommentsByVideo(@PathVariable Integer videoId) {
        return commentService.getCommentsByVideo(videoId);
    }
}
