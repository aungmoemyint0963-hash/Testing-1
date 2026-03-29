package com.springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.entity.History;

public interface HistoryRepository extends JpaRepository<History, Integer> {
    // User တစ်ယောက်ချင်းစီရဲ့ History ကို အချိန်အလိုက် နောက်ဆုံးကြည့်တာအရင်ပြဖို့
    List<History> findByUserIdOrderByWatchedAtDesc(Integer userId);
}
