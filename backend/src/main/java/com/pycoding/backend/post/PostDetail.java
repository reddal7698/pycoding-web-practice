package com.pycoding.backend.post;

import java.time.LocalDateTime;

public record PostDetail(Long id, String title, String content, String author, LocalDateTime createdAt) {
    public static PostDetail from(Post post) {
        return new PostDetail(post.getId(), post.getTitle(), post.getContent(), post.getAuthor().getUsername(), post.getCreatedAt());
    }
}
