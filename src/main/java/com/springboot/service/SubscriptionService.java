package com.springboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.springboot.entity.Channel;
import com.springboot.entity.Subscription;
import com.springboot.entity.User;
import com.springboot.repository.ChannelRepository;
import com.springboot.repository.SubscriptionRepository;
import com.springboot.repository.UserRepository;
import jakarta.transaction.Transactional;

@Service
public class SubscriptionService {
    @Autowired private SubscriptionRepository subscriptionRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private ChannelRepository channelRepository;
    @Autowired private NotificationService notificationService; // Notification လွှတ်ရန်

    @Transactional
    public void toggleSubscription(Integer userId, Integer channelId) {
        var existing = subscriptionRepository.findByUserIdAndChannelId(userId, channelId);

        if (existing.isPresent()) {
            // ရှိပြီးသားဆိုရင် Unsubscribe လုပ်မယ် (Noti လွှတ်ရန် မလိုပါ)
            subscriptionRepository.delete(existing.get());
        } else {
            // မရှိသေးရင် Subscribe လုပ်မယ်
            User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
            Channel channel = channelRepository.findById(channelId)
                .orElseThrow(() -> new RuntimeException("Channel not found"));

            Subscription sub = new Subscription();
            sub.setUser(user);
            sub.setChannel(channel);
            subscriptionRepository.save(sub);

            // Channel ပိုင်ရှင်ဆီကို Notification ပို့မယ်
            notificationService.createNotification(
                channel.getUser(), 
                user.getName() + " က မင်းရဲ့ Channel ကို Subscribe လုပ်လိုက်ပါပြီ", 
                "SUBSCRIBE"
            );
        }
    }
}