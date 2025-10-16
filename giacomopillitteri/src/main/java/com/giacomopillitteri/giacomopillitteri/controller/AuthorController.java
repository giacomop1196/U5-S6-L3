package com.giacomopillitteri.giacomopillitteri.controller;

import com.giacomopillitteri.giacomopillitteri.entity.Author;
import com.giacomopillitteri.giacomopillitteri.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/authors")
public class AuthorController {
    @Autowired
    private AuthorService authorService;

    // GET /authors
    @GetMapping
    public List<Author> getAuthors() {
        return authorService.findAll();
    }

    // GET /authors/123
    @GetMapping("/{id}")
    public Author findById(@PathVariable UUID id) {
        return authorService.findById(id);
    }

    // POST /authors
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Author create(@RequestBody Author author) {
        return authorService.save(author);
    }

    @PutMapping("/{id}")
    public Author update(@PathVariable UUID id, @RequestBody Author updatedAuthor) {
        // Usa il metodo 'update' del Service
        return authorService.update(id, updatedAuthor);
    }

    // DELETE /authors/123 -> cancella lo specifico autore
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        // Usa il metodo 'deleteById' del Service
        authorService.deleteById(id);
    }

    @PatchMapping("/{id}/avatar")
    public Author uploadAvatar(@PathVariable UUID id, @RequestParam("file") MultipartFile file) {
        try {
            return authorService.uploadAvatar(id, file);
        } catch (IOException e) {
            throw new RuntimeException("Errore durante l'upload del file: " + e.getMessage());
        }
    }
}