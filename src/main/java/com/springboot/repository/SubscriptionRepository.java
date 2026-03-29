package com.springboot.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.entity.Subscription;

public interface SubscriptionRepository extends JpaRepository<Subscription, Integer> {
    // User က ဒီ Channel ကို Subscribe လုပ်ထားပြီးပြီလား စစ်မယ်
    Optional<Subscription> findByUserIdAndChannelId(Integer userId, Integer channelId);
    
    // Channel တစ်ခုရဲ့ Subscriber အရေအတွက်ကို တွက်မယ်
    long countByChannelId(Integer channelId);
}
