package com.springboot.service;

import java.util.Optional; // Optional အတွက် import လိုအပ်ပါတယ်
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Data တိကျဖို့အတွက်

import com.springboot.entity.Reaction;
import com.springboot.entity.User;
import com.springboot.entity.Video;
import com.springboot.repository.ReactionRepository;
import com.springboot.repository.UserRepository;
import com.springboot.repository.VideoRepository;

@Service
public class ReactionService {

    @Autowired private ReactionRepository reactionRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private VideoRepository videoRepository;

    @Transactional // Database operation တွေ အဆင်ပြေအောင် ဒါလေးထည့်တာ ကောင်းပါတယ်
    public void setReaction(Integer videoId, Integer userId, String type) {
        // ၁။ အရင်ရှိပြီးသား Reaction ကို ရှာမယ်
        Optional<Reaction> existing = reactionRepository.findByVideoIdAndUserId(videoId, userId);

        if (existing.isPresent()) {
            Reaction reaction = existing.get();
            
            // ၂။ လက်ရှိရှိနေတဲ့ reaction type နဲ့ ပို့လိုက်တဲ့ type တူရင် (ဥပမာ Like ပေးထားတာကို Like ထပ်နှိပ်ရင်) ဖြုတ်မယ်
            if (reaction.getReactionType().equalsIgnoreCase(type)) {
                reactionRepository.delete(reaction);
            } else {
                // ၃။ မတူရင် (ဥပမာ Like ကနေ Dislike ပြောင်းရင်) Update လုပ်မယ်
                reaction.setReactionType(type.toUpperCase());
                reactionRepository.save(reaction);
            }
        } else {
            // ၄။ အသစ်သိမ်းမယ့် အပိုင်း
            User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));
            Video video = videoRepository.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video not found with ID: " + videoId));

            Reaction nr = new Reaction();
            nr.setUser(user);
            nr.setVideo(video);
            nr.setReactionType(type.toUpperCase());
            
            reactionRepository.save(nr);
        }
    }
}