package com.pycoding.backend.post;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    private final PostService service;

    public PostController(PostService service) {
        this.service = service;
    }

    @GetMapping
    public List<PostSummary> recent() {
        return service.recent();
    }

    @GetMapping("/{id}")
    public PostDetail detail(@PathVariable("id") Long id) {
        return service.detail(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PostDetail create(@Valid @RequestBody PostRequest request, Principal user) {
        return service.create(request, user.getName());
    }

    @PutMapping("/{id}")
    public PostDetail update(@PathVariable("id") Long id, @Valid @RequestBody PostRequest request, Principal user) {
        return service.update(id, request, user.getName());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id, Principal user) {
        service.delete(id, user.getName());
    }

}
