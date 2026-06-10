package com.facient.cx.post.model.request;

import com.facient.cx.post.utils.enums.ReactionType;

public record ReactionRequest(
        ReactionType reactionType
) {
}
