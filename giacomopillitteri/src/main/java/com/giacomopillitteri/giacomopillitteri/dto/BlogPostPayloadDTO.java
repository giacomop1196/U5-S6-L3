package com.giacomopillitteri.giacomopillitteri.dto;


import jakarta.validation.constraints.*;
import lombok.Data;
import java.util.UUID;

@Data
public class BlogPostPayloadDTO {

    @NotNull(message = "Il titolo è obbligatorio")
    @Size(min = 3, max = 50, message = "Il titolo deve avere tra 3 e 50 caratteri")
    private String titolo;

    @NotNull(message = "Il contenuto è obbligatorio")
    @Size(min = 10, message = "Il contenuto deve avere almeno 10 caratteri")
    private String contenuto;

    @NotNull(message = "Il tempo di lettura è obbligatorio")
    @Min(value = 1, message = "Il tempo di lettura deve essere almeno di 1 minuto")
    private Integer tempoDiLettura;

    @NotNull(message = "La categoria è obbligatoria")
    private String categoria;

    @NotNull(message = "L'ID dell'autore è obbligatorio")
    private UUID authorId;
}