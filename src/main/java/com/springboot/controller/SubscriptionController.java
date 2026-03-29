package com.springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.service.SubscriptionService;

@RestController
@RequestMapping("/api/subscriptions") // API ရဲ့ အစက /api/subscriptions ဖြစ်မယ်
public class SubscriptionController {

    @Autowired
    private SubscriptionService subscriptionService;

    // မင်းပို့ထားတဲ့ @PostMapping ကို ဒီနေရာမှာ ထည့်ပါမယ်
    @PostMapping("/subscribe/{channelId}")
    public ResponseEntity<String> subscribeChannel(
            @PathVariable Integer channelId,
            @RequestParam Integer userId) {
        
        subscriptionService.toggleSubscription(userId, channelId);
        return ResponseEntity.ok("Subscription updated!");
    }
}
