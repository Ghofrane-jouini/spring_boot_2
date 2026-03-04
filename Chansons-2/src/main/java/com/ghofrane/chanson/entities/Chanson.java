package com.ghofrane.chanson.entities;

import java.util.Date;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Chanson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idChanson;

    private String titre;
    private String artiste;
    private double duree;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dateSortie;

    @ManyToOne
    @JoinColumn(name = "id_genre")
    private Genre genre;

    public Chanson(String titre, String artiste, double duree, Date dateSortie, Genre genre) {
        this.titre = titre;
        this.artiste = artiste;
        this.duree = duree;
        this.dateSortie = dateSortie;
        this.genre = genre;
    }
}