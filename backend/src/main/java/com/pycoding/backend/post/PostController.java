package com.pycoding.backend.post;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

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
    public PostPage list(@RequestParam(name = "page", defaultValue = "0") int page,
                         @RequestParam(name = "keyword", defaultValue = "") String keyword) {
        if(page < 0 || page > 999_999) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid page number");
        }
        return service.list(page, keyword);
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
