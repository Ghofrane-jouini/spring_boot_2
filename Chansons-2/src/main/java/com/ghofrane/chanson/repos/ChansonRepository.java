package com.ghofrane.chanson.repos;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.ghofrane.chanson.entities.Chanson;
import com.ghofrane.chanson.entities.Genre;

public interface ChansonRepository extends JpaRepository<Chanson, Long> {

    List<Chanson> findByTitre(String titre);
    List<Chanson> findByTitreContains(String titre);
    List<Chanson> findByGenre(Genre genre);
    List<Chanson> findByGenreIdGenre(Long id);
    List<Chanson> findByOrderByTitreAsc();

    @Query("select c from Chanson c order by c.titre asc, c.duree desc")
    List<Chanson> trierChansonsTitreDuree();

    @Query("select c from Chanson c where c.titre like %?1% and c.duree > ?2")
    List<Chanson> findByTitreDuree(String titre, double duree);
}