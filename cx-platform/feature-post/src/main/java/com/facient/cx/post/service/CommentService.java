package com.facient.cx.post.service;


import com.facient.cx.auth.model.entity.User;
import com.facient.cx.auth.repository.UserRepository;
import com.facient.cx.post.controller.CommentController;
import com.facient.cx.post.model.dto.CommentDTO;
import com.facient.cx.post.model.entity.Comment;
import com.facient.cx.post.model.entity.Post;
import com.facient.cx.post.model.request.CommentRequest;
import com.facient.cx.post.repository.CommentRepository;
import com.facient.cx.post.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@RequiredArgsConstructor
@Service
public class CommentService {
    private static final Logger LOGGER = LoggerFactory.getLogger(CommentService.class);

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public CommentDTO addComment(
            Long userId,
            CommentRequest request) {
        LOGGER.info("Adding comment from User Id: {}",userId);
        Post post = postRepository.findById(request.getPostId())
                .orElseThrow(() -> new RuntimeException("Post not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Comment comment = Comment.builder()
                .post(post)
                .user(user)
                .commentText(request.getCommentText())
                .parentCommentId(request.getParentCommentId())
                .createdAt(LocalDateTime.now())
                .build();

        Comment saved =
                commentRepository.save(comment);

        return CommentDTO.builder()
                .id(saved.getId())
                .userId(saved.getUser().getId())
                .commentText(saved.getCommentText())
                .createdAt(saved.getCreatedAt())
                .build();
    }

    public List<CommentDTO> getComments(
            Long postId) {
        LOGGER.info("fetching comments for post id: {}",postId);
        return commentRepository
                .findByPostIdOrderByCreatedAtDesc(postId)
                .stream()
                .map(comment -> CommentDTO.builder()
                        .id(comment.getId())
                        .userId(comment.getUser().getId())
                        .commentText(comment.getCommentText())
                        .createdAt(comment.getCreatedAt())
                        .build())
                .toList();
    }
}