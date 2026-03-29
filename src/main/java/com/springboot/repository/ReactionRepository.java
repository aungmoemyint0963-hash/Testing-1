package com.springboot.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.springboot.entity.Reaction;

@Repository
public interface ReactionRepository extends JpaRepository<Reaction, Integer> {
    
    // type အစား reactionType လို့ ပြောင်းပေးရပါမယ်
    long countByVideoIdAndReactionType(Integer videoId, String reactionType);
    
    // ဒါကတော့ အဆင်ပြေပါတယ်
    Optional<Reaction> findByVideoIdAndUserId(Integer videoId, Integer userId);
}