package com.ghofrane.chanson.service;

import java.util.List;
import com.ghofrane.chanson.entities.Chanson;
import com.ghofrane.chanson.entities.Genre;

public interface ChansonService {

    Chanson saveChanson(Chanson c);
    Chanson updateChanson(Chanson c);
    void deleteChanson(Chanson c);
    void deleteChansonById(Long id);
    Chanson getChanson(Long id);
    List<Chanson> getAllChansons();

    List<Chanson> findByTitre(String titre);
    List<Chanson> findByTitreContains(String titre);
    List<Chanson> findByTitreDuree(String titre, double duree);

    List<Chanson> findByGenre(Genre genre);
    List<Chanson> findByGenreIdGenre(Long id);

    List<Chanson> findByOrderByTitreAsc();
    List<Chanson> trierChansonsTitreDuree();
}