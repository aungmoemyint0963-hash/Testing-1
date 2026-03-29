package com.springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.service.ReactionService;

@RestController
@RequestMapping("/api/reactions")
public class ReactionController {

    @Autowired
    private ReactionService reactionService;

    // Like သို့မဟုတ် Dislike လုပ်ဖို့ endpoint
    @PostMapping("/{videoId}")
    public ResponseEntity<String> toggleReaction(
            @PathVariable Integer videoId,
            @RequestParam Integer userId,
            @RequestParam("type") String reactionType) { // Postman မှာ 'type' လို့ ပို့ရင် ရအောင် @RequestParam("type") သုံးထားပါတယ်
        
        // reactionType က null ဖြစ်မဖြစ် စစ်တာ ပိုစိတ်ချရပါတယ်
        if (reactionType == null || reactionType.isEmpty()) {
            return ResponseEntity.badRequest().body("Reaction type is required (LIKE/DISLIKE)");
        }

        reactionService.setReaction(videoId, userId, reactionType.toUpperCase());
        return ResponseEntity.ok("Reaction updated successfully!");
    }
}