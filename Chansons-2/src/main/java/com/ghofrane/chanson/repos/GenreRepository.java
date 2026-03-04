package com.ghofrane.chanson.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ghofrane.chanson.entities.Genre;

public interface GenreRepository extends JpaRepository<Genre, Long> {
}