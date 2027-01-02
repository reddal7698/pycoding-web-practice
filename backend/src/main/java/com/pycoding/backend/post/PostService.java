package com.pycoding.backend.post;

import com.pycoding.backend.member.MemberReposotory;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class PostService {
    private final PostRepository posts;
    private final MemberReposotory members;

    public PostService(PostRepository posts, MemberReposotory members) {
        this.posts = posts;
        this.members = members;
    }

    public PostPage list(int page, String keyword) {
        var order = Sort.by(Sort.Direction.DESC, "createdAt", "id");
        var pageable = PageRequest.of(page, PostPage.SIZE, order);
        String word = keyword.strip();
        var result = word.isEmpty()
                ? posts.findAll(pageable)
                : posts.findByTitleContainingOrContentContaining(word, word, pageable);
        return PostPage.from(result);
    }

    private Post find(Long id) {
        return posts.findById(id).orElseThrow(PostMissingException::new);
    }

    public PostDetail detail(Long id) {
        return PostDetail.from(find(id));
    }

    @Transactional
    public PostDetail create(PostRequest request, String username) {
        var author = members.findByUsername(username)
                .orElseThrow(PostPermissionException::new);
        Post post = new Post(author, request.title(), request.content());
        return PostDetail.from(posts.save(post));
    }

    private Post owned(Long id, String username) {
        Post post = find(id);
        if(!post.getAuthor().getUsername().equals(username)) {
            throw new PostPermissionException();
        }
        return post;
    }

    @Transactional
    public PostDetail update(Long id, PostRequest request, String username) {
        Post post = owned(id, username);
        post.edit(request.title(), request.content());
        return PostDetail.from(post);
    }

    @Transactional
    public void delete(Long id, String username) {
        posts.delete(owned(id, username));
    }
}

class PostMissingException extends RuntimeException {}
