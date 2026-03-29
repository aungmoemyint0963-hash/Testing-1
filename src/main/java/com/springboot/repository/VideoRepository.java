package com.springboot.repository;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.springboot.entity.Video;

@Repository
public interface VideoRepository extends JpaRepository<Video, Integer> {
    
    // Category ID တူပြီး လက်ရှိဗီဒီယို မဟုတ်တဲ့ တခြားဗီဒီယိုတွေကို ရှာမယ်
    List<Video> findByCategoryIdAndIdNot(Integer categoryId, Integer videoId);
    
    List<Video> findByCategoryIdOrderByIdDesc(Integer categoryId);
    // Admin က Category တစ်ခုကို ဖျက်လိုက်ရင် အဲဒီ ID သုံးထားတဲ့ Video တွေကို NULL ပြောင်းပေးဖို့
    @Transactional
    @Modifying
    @Query("UPDATE Video v SET v.categoryId = NULL WHERE v.categoryId = :catId")
    void setCategoryToNull(@Param("catId") Integer catId);
    
    @Query("SELECT v FROM Video v WHERE " +
    	       "LOWER(v.title) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
    	       "LOWER(v.channel.channelName) LIKE LOWER(CONCAT('%', :query, '%'))")
    	List<Video> searchByAllFields(@Param("query") String query);

 // ၁။ Views အများဆုံးဗီဒီယို ၁၀ ခုကို ဆွဲထုတ်မယ် (Trending)
    @Query("SELECT v FROM Video v ORDER BY v.viewsCount DESC")
    List<Video> findTopTrendingVideos();

    // ၂။ အချိန်ကာလအလိုက် Filter လုပ်မယ် (ဥပမာ- ဒီနေ့တင်တဲ့ဗီဒီယိုများ)
    List<Video> findByCreatedAtAfterOrderByViewsCountDesc(LocalDateTime date);
    
    // Dashboard မှာပြဖို့ Video အားလုံးကို ရေတွက်ခြင်း
    long count();
}