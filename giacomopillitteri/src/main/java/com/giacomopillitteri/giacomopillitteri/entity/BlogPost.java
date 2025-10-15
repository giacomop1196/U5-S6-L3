package com.giacomopillitteri.giacomopillitteri.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;

@Entity
@Table(name = "blog_posts")
@Data
public class BlogPost {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String categoria;
    private String titolo;
    private String contenuto;
    private Integer tempoDiLettura;
    private String cover;

    // RELAZIONE UNIDIREZIONALE: Molti BlogPost hanno un solo Author
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "author_id") // Chiave esterna che punta all'autore
    private Author author;

    @PrePersist
    @PreUpdate
    public void generateCoverUrl() {
        this.cover = "https://picsum.photos/200/300?random=" + Math.random();
    }
}