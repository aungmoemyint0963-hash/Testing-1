package com.springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.entity.Comment;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Integer> {
    // ဗီဒီယိုအလိုက် Comment တွေကို အသစ်ဆုံးကနေ အရင်ပြမယ်
    List<Comment> findByVideoIdOrderByCreatedAtDesc(Integer videoId);
}
