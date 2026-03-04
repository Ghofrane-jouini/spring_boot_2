package com.ghofrane.chanson.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Genre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idGenre;
    private String nomGenre;
    private String descriptionGenre;
    public Genre(String nomGenre, String descriptionGenre) {
        this.nomGenre = nomGenre;
        this.descriptionGenre = descriptionGenre;
    }
}