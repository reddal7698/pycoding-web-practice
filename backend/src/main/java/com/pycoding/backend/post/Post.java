package com.pycoding.backend.post;

import com.pycoding.backend.member.Member;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "posts")
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id", nullable = false, updatable = false)
    private Member author;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(nullable = false, length = 5000)
    private String content;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected Post() {}

    public Post(Member author, String title, String content) {
        this.author = author;
        this.createdAt = LocalDateTime.now().withNano(0);
        edit(title, content);
    }

    public void edit(String title, String content) {
        this.title = title.strip();
        this.content = content.strip();
    }

    public Long getId() {
        return id;
    }
    public Member getAuthor() {
        return author;
    }
    public String getTitle() {
        return title;
    }
    public String getContent() {
        return content;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

}
