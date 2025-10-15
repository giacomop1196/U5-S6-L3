package com.giacomopillitteri.giacomopillitteri.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "authors")
@Data
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String nome;
    private String cognome;
    private String email;
    private LocalDate dataDiNascita;
    private String avatar;

    @PrePersist
    @PreUpdate
    public void generateAvatarUrl() {
        if (nome != null && cognome != null) {
            String nameForUrl = nome + "+" + cognome;
            this.avatar = "https://ui-avatars.com/api/?name=" + nameForUrl;
        }
    }
}