package com.ghofrane.chanson.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ghofrane.chanson.entities.Chanson;
import com.ghofrane.chanson.entities.Genre;
import com.ghofrane.chanson.repos.ChansonRepository;

@Service
public class ChansonServiceImpl implements ChansonService {

    @Autowired
    private ChansonRepository chansonRepository;

    @Override
    public Chanson saveChanson(Chanson c) {
        return chansonRepository.save(c);
    }

    @Override
    public Chanson updateChanson(Chanson c) {
        return chansonRepository.save(c);
    }

    @Override
    public void deleteChanson(Chanson c) {
        chansonRepository.delete(c);
    }

    @Override
    public void deleteChansonById(Long id) {
        chansonRepository.deleteById(id);
    }

    @Override
    public Chanson getChanson(Long id) {
        return chansonRepository.findById(id).orElse(null);
    }

    @Override
    public List<Chanson> getAllChansons() {
        return chansonRepository.findAll();
    }

    @Override
    public List<Chanson> findByTitre(String titre) {
        return chansonRepository.findByTitre(titre);
    }

    @Override
    public List<Chanson> findByTitreContains(String titre) {
        return chansonRepository.findByTitreContains(titre);
    }

    @Override
    public List<Chanson> findByTitreDuree(String titre, double duree) {
        return chansonRepository.findByTitreDuree(titre, duree);
    }

    @Override
    public List<Chanson> findByGenre(Genre genre) {
        return chansonRepository.findByGenre(genre);
    }

    @Override
    public List<Chanson> findByGenreIdGenre(Long id) {
        return chansonRepository.findByGenreIdGenre(id);
    }

    @Override
    public List<Chanson> findByOrderByTitreAsc() {
        return chansonRepository.findByOrderByTitreAsc();
    }

    @Override
    public List<Chanson> trierChansonsTitreDuree() {
        return chansonRepository.trierChansonsTitreDuree();
    }
}