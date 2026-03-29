package com.springboot.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.entity.WatchLater;

public interface WatchLaterRepository extends JpaRepository<WatchLater, Integer> {
    // User ရဲ့ Watch Later list အားလုံးကို ပြမယ်
    List<WatchLater> findByUserIdOrderByAddedAtDesc(Integer userId);

    // ဒီဗီဒီယိုက list ထဲမှာ ရှိပြီးသားလား စစ်မယ်
    Optional<WatchLater> findByUserIdAndVideoId(Integer userId, Integer videoId);
}
