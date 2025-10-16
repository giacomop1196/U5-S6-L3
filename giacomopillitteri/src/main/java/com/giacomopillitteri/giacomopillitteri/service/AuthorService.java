package com.giacomopillitteri.giacomopillitteri.service;

import com.giacomopillitteri.giacomopillitteri.exception.ResourceNotFoundException;
import com.giacomopillitteri.giacomopillitteri.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.giacomopillitteri.giacomopillitteri.entity.Author;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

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

    @Autowired
    private Cloudinary cloudinary; // Inietta il bean Cloudinary

    // Nuovo metodo per l'upload e l'aggiornamento dell'avatar
    public Author uploadAvatar(UUID id, MultipartFile file) throws IOException {
        Author author = findById(id);

        // Esegue l'upload su Cloudinary
        Map uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());

        // Estrae l'URL e lo salva nell'entità
        String url = (String) uploadResult.get("url");
        author.setAvatar(url);

        // Rimuove la generazione automatica dell'avatar se il campo è popolato
        // NOTA: Devi rimuovere @PrePersist/Update dalla classe Author per l'avatar

        return authorRepo.save(author);
    }
}