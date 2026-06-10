package com.facient.cx.post.model.dto;

import com.facient.cx.post.utils.enums.ReactionType;

import java.util.Map;

public record ReactionSummaryDTO(
        Map<ReactionType, Long> reactions,
        ReactionType myReaction
) {
}
