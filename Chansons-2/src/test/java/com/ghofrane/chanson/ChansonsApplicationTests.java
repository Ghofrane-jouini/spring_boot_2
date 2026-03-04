package com.ghofrane.chanson;

import java.util.Date;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.ghofrane.chanson.entities.Chanson;
import com.ghofrane.chanson.entities.Genre;
import com.ghofrane.chanson.repos.ChansonRepository;
import com.ghofrane.chanson.repos.GenreRepository;

@SpringBootTest
class ChansonsApplicationTests {

    @Autowired
    private ChansonRepository chansonRepository;

    @Autowired
    private GenreRepository genreRepository;

    @Test
    public void testCreateChanson() {
        Genre pop = genreRepository.save(new Genre(null, "Pop", "Musique Pop"));
        Genre rock = genreRepository.save(new Genre(null, "Rock", "Musique Rock"));

        chansonRepository.save(new Chanson("Bohemian Rhapsody", "Queen", 5.55, new Date(), rock));
        chansonRepository.save(new Chanson("Shape of You", "Ed Sheeran", 3.54, new Date(), pop));
        chansonRepository.save(new Chanson("Billie Jean", "Michael Jackson", 4.54, new Date(), pop));
    }

    @Test
    public void testFindChanson() {
        Chanson c = chansonRepository.findById(81L).get();
        System.out.println(c);
    }

    @Test
    public void testUpdateChanson() {
        Chanson c = chansonRepository.findById(82L).get();
        c.setDuree(6.0);
        chansonRepository.save(c);
        System.out.println(c);
    }

    @Test
    public void testDeleteChanson() {
        chansonRepository.deleteById(80L);
    }

    @Test
    public void testFindAllChansons() {
        List<Chanson> chansons = chansonRepository.findAll();
        for (Chanson c : chansons)
            System.out.println(c);
    }

    @Test
    public void testFindChansonByTitre() {
        List<Chanson> chansons = chansonRepository.findByTitre("Billie Jean");
        for (Chanson c : chansons)
            System.out.println(c);
    }

    @Test
    public void testFindChansonByTitreContains() {
        List<Chanson> chansons = chansonRepository.findByTitreContains("S");
        for (Chanson c : chansons)
            System.out.println(c);
    }

    @Test
    public void testFindByTitreDuree() {
        List<Chanson> chansons = chansonRepository.findByTitreDuree("Shape of You", 5);
        for (Chanson c : chansons)
            System.out.println(c);
    }

    @Test
    public void testFindByGenre() {
        Genre genre = new Genre();
        genre.setIdGenre(1L);
        List<Chanson> chansons = chansonRepository.findByGenre(genre);
        for (Chanson c : chansons)
            System.out.println(c);
    }

    @Test
    public void testFindByGenreIdGenre() {
        List<Chanson> chansons = chansonRepository.findByGenreIdGenre(7L);
        for (Chanson c : chansons)
            System.out.println(c);
    }

    @Test
    public void testFindByOrderByTitreAsc() {
        List<Chanson> chansons = chansonRepository.findByOrderByTitreAsc();
        for (Chanson c : chansons)
            System.out.println(c);
    }

    @Test
    public void testTrierChansonsTitreDuree() {
        List<Chanson> chansons = chansonRepository.trierChansonsTitreDuree();
        for (Chanson c : chansons)
            System.out.println(c);
    }
}