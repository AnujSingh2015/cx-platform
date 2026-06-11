package com.facient.cx.post.service;


import com.facient.cx.auth.model.entity.User;
import com.facient.cx.auth.repository.UserRepository;
import com.facient.cx.auth.utils.exception.customexception.AccessDeniedException;
import com.facient.cx.post.model.dto.CommentDTO;
import com.facient.cx.post.model.entity.Comment;
import com.facient.cx.post.model.entity.Post;
import com.facient.cx.post.model.request.CommentRequest;
import com.facient.cx.post.model.request.UpdateCommentRequest;
import com.facient.cx.post.repository.CommentRepository;
import com.facient.cx.post.repository.PostRepository;
import com.facient.cx.post.utils.CommentMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

    @Transactional
    public CommentDTO addComment(
            Long userId,
            CommentRequest request) {
        LOGGER.info("Adding comment from User Id: {}",userId);
        Post post = postRepository.findById(request.getPostId())
                .orElseThrow(() -> new RuntimeException("Post not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Comment parent = null;
        if(null != request.getParentCommentId()) {
            parent = commentRepository.findById(request.getParentCommentId()
            ).orElseThrow();
        }

        Comment comment = Comment.builder()
                .post(post)
                .user(user)
                .commentText(request.getContent())
                .parentComment(parent)
                .createdAt(LocalDateTime.now())
                .build();

        Comment saved =
                commentRepository.save(comment);

        postRepository.incrementCommentCount(
                request.getPostId());

        return CommentMapper.toDto(saved);
    }

    public List<CommentDTO> getComments(
            Long postId) {
        LOGGER.info("fetching comments for post id: {}",postId);
        return commentRepository
                .findByPostIdOrderByCreatedAtDesc(postId)
                .stream()
                .map(CommentMapper::toDto)
                .toList();
    }

    @Transactional
    public CommentDTO updateComment(
            Long commentId,
            UpdateCommentRequest request,
            Long currentUserId) {

        Comment comment = commentRepository
                .findById(commentId)
                .orElseThrow(() ->
                        new RuntimeException("Comment not found"));

        if (!comment.getUser().getId().equals(currentUserId)) {
            throw new AccessDeniedException("You are not authorized to update this comment");
        }

        if (request.getContent() != null) {
            comment.setCommentText(request.getContent());
        }

        return CommentMapper.toDto(comment);
    }

}