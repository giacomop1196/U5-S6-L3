package com.giacomopillitteri.giacomopillitteri.service;

import com.giacomopillitteri.giacomopillitteri.dto.BlogPostPayloadDTO;
import com.giacomopillitteri.giacomopillitteri.entity.Author;
import com.giacomopillitteri.giacomopillitteri.entity.BlogPost;
import com.giacomopillitteri.giacomopillitteri.exception.ResourceNotFoundException;
import com.giacomopillitteri.giacomopillitteri.repository.BlogPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*; // Import per Paginazione
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class BlogPostService {
    @Autowired
    private BlogPostRepository blogPostRepo;
    @Autowired
    private AuthorService authorService;

    // Implementa la Paginazione e l'Ordinamento
    public Page<BlogPost> findAll(int page, int size, String sortBy) {
        // Crea l'oggetto Pageable per la query al DB
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return blogPostRepo.findAll(pageable);
    }

    public BlogPost findById(UUID id) {
        return blogPostRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException(id));
    }

    // Metodo per la creazione (POST)
    public BlogPost create(BlogPostPayloadDTO payload) {
        // 1. Recupera l'Autore (gestendo il 404 se non esiste)
        Author author = authorService.findById(payload.getAuthorId());

        // 2. Mappa DTO a Entity e imposta la relazione
        BlogPost newPost = new BlogPost();
        newPost.setTitolo(payload.getTitolo());
        newPost.setContenuto(payload.getContenuto());
        newPost.setTempoDiLettura(payload.getTempoDiLettura());
        newPost.setCategoria(payload.getCategoria());
        newPost.setAuthor(author); // Imposta l'oggetto Author

        return blogPostRepo.save(newPost);
    }

    // Metodo per Modificare (PUT)
    public BlogPost update(UUID id, BlogPostPayloadDTO payload) {
        // 1. Trova il post esistente
        BlogPost existingPost = findById(id);

        // 2. Trova il nuovo autore (se l'ID è cambiato)
        Author newAuthor = authorService.findById(payload.getAuthorId());

        // 3. Aggiorna i campi
        existingPost.setTitolo(payload.getTitolo());
        existingPost.setContenuto(payload.getContenuto());
        existingPost.setTempoDiLettura(payload.getTempoDiLettura());
        existingPost.setCategoria(payload.getCategoria());
        existingPost.setAuthor(newAuthor); // Aggiorna anche l'autore

        // La logica @PreUpdate sull'entità aggiornerà la cover automaticamente

        return blogPostRepo.save(existingPost);
    }

    // Metodo per Cancellare (DELETE)
    public void deleteById(UUID id) {
        if (!blogPostRepo.existsById(id)) {
            throw new ResourceNotFoundException(id);
        }
        blogPostRepo.deleteById(id);
    }

}