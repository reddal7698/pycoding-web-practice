package com.pycoding.backend.post;

import org.springframework.data.domain.Page;

import java.util.List;

public record PostPage(List<PostSummary> items, int page, int size, long totalElements, int totalPages) {
    public static final int SIZE = 3;

    public static PostPage from(Page<Post> result) {
        var items = result.getContent().stream().map(PostSummary::from).toList();
        return new PostPage(items, result.getNumber(), result.getSize(), result.getTotalElements(), result.getTotalPages());
    }
}