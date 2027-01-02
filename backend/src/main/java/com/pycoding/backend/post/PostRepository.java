package com.pycoding.backend.post;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PostRepository extends JpaRepository<Post, Long> {
    @EntityGraph(attributePaths = "author")
    List<Post> findTop10ByOrderByCreatedAtDescIdDesc();

    @Override
    @EntityGraph(attributePaths = "author")
    Optional<Post> findById(Long aLong);
}
