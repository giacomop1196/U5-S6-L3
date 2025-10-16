package com.giacomopillitteri.giacomopillitteri.controller;

import com.giacomopillitteri.giacomopillitteri.dto.BlogPostPayloadDTO;
import com.giacomopillitteri.giacomopillitteri.entity.BlogPost;
import com.giacomopillitteri.giacomopillitteri.service.BlogPostService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/blogPosts")
public class BlogPostController {
    @Autowired
    private BlogPostService blogPostService;

    // GET /blogPosts (con paginazione e ordinamento)
    @GetMapping
    public Page<BlogPost> getBlogPosts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {

        return blogPostService.findAll(page, size, sortBy);
    }

    // GET /blogPosts/123
    @GetMapping("/{id}")
    public BlogPost findById(@PathVariable UUID id) {
        return blogPostService.findById(id);
    }

    // POST /blogPosts (usa il DTO per accettare l'authorId)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BlogPost create(@RequestBody @Valid BlogPostPayloadDTO payload) {
        return blogPostService.create(payload);
    }

    // PUT /blogPosts/123 -> modifica lo specifico blog post
    @PutMapping("/{id}")
    public BlogPost update(@PathVariable UUID id, @RequestBody @Valid BlogPostPayloadDTO payload) {
        // Usa il DTO per accettare il payload (incluso l'authorId)
        return blogPostService.update(id, payload);
    }

    // DELETE /blogPosts/123 -> cancella lo specifico blog post
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        blogPostService.deleteById(id);
    }
}