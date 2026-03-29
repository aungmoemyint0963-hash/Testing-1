package com.springboot.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.springboot.entity.Comment;
import com.springboot.entity.User;
import com.springboot.entity.Video;
import com.springboot.repository.CommentRepository;

@Service
public class CommentService {
    @Autowired private CommentRepository commentRepository;
    @Autowired private NotificationService notificationService; // Notification လွှတ်ရန်

    public Comment addComment(String content, User user, Video video) {
        Comment comment = new Comment();
        comment.setContent(content);
        comment.setUser(user);
        comment.setVideo(video);
        
        // ၁။ Comment ကို အရင်သိမ်းမယ်
        Comment savedComment = commentRepository.save(comment);

        // ၂။ ဗီဒီယိုပိုင်ရှင် (Channel Owner) ဆီကို Notification ပို့မယ်
        notificationService.createNotification(
            video.getChannel().getUser(), 
            user.getName() + " က မင်းရဲ့ဗီဒီယို [" + video.getTitle() + "] မှာ မှတ်ချက်ပေးခဲ့ပါတယ်", 
            "COMMENT"
        );

        return savedComment;
    }

    public List<Comment> getCommentsByVideo(Integer videoId) {
        return commentRepository.findByVideoIdOrderByCreatedAtDesc(videoId);
    }
}