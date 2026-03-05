package com.nour.film.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.nour.film.entities.Film;

public interface FilmRepository extends JpaRepository<Film, Long> {
}
