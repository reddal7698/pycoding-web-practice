package com.pycoding.backend.post;

import java.time.LocalDateTime;

public record PostSummary(Long id, String title, String author, LocalDateTime createdAt) {
    public static PostSummary from(Post post) {
        return new PostSummary(post.getId(), post.getTitle(), post.getAuthor().getUsername(), post.getCreatedAt());
    }
}
