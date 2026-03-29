package com.springboot.repository;

import com.springboot.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Integer> {
    // နောက်ဆုံးရတဲ့ Noti ကို အပေါ်ဆုံးကပြမယ်
    List<Notification> findByRecipientIdOrderByCreatedAtDesc(Integer userId);
    
    // မဖတ်ရသေးတဲ့ Noti အရေအတွက်ကို သိချင်ရင်
    long countByRecipientIdAndIsReadFalse(Integer userId);
}
