package com.facient.cx.post.utils;

import com.facient.cx.post.model.dto.CommentDTO;
import com.facient.cx.post.model.entity.Comment;

public class CommentMapper {
    public static CommentDTO toDto(Comment comment) {
        return CommentDTO.builder()
                .id(comment.getId())
                .postId(comment.getPost().getId())
                .userId(comment.getUser().getId())
                .commentText(comment.getCommentText())
                .createdAt(comment.getCreatedAt())
                .build();
    }
}
