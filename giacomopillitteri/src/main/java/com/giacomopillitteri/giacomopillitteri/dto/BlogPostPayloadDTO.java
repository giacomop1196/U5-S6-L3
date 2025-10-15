package com.giacomopillitteri.giacomopillitteri.dto;

import lombok.Data;
import java.util.UUID;

@Data
public class BlogPostPayloadDTO {
    private String titolo;
    private String contenuto;
    private Integer tempoDiLettura;
    private String categoria;
    private UUID authorId;
}