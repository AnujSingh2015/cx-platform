package com.facient.cx.post.model.request;

import lombok.Data;

@Data
public class CommentRequest {

    private Long postId;

    private String commentText;

    private Long parentCommentId;
}
