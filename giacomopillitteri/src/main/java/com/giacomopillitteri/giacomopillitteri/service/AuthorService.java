package com.giacomopillitteri.giacomopillitteri.service;

import com.giacomopillitteri.giacomopillitteri.exception.ResourceNotFoundException;
import com.giacomopillitteri.giacomopillitteri.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.giacomopillitteri.giacomopillitteri.entity.Author;
import java.util.List;
import java.util.UUID;

@Service
public class AuthorService {
    @Autowired
    private AuthorRepository authorRepo;

    public Author findById(UUID id) {
        return authorRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException(id));
    }

    public List<Author> findAll() {
        return authorRepo.findAll();
    }

    public Author save(Author author) {
        return authorRepo.save(author);
    }

    // Metodo per Modificare (PUT)
    public Author update(UUID id, Author updatedAuthor) {
        // 1. Trova l'autore esistente (lancerà 404 se non trovato)
        Author existingAuthor = findById(id);

        // 2. Aggiorna i campi necessari
        existingAuthor.setNome(updatedAuthor.getNome());
        existingAuthor.setCognome(updatedAuthor.getCognome());
        existingAuthor.setEmail(updatedAuthor.getEmail());
        existingAuthor.setDataDiNascita(updatedAuthor.getDataDiNascita());

        // La logica @PreUpdate sull'entità aggiornerà l'avatar automaticamente

        // 3. Salva l'entità aggiornata
        return authorRepo.save(existingAuthor);
    }

    // Metodo per Cancellare (DELETE)
    public void deleteById(UUID id) {
        // Verifica se esiste prima di cancellare
        if (!authorRepo.existsById(id)) {
            throw new ResourceNotFoundException(id);
        }
        authorRepo.deleteById(id);
    }
}