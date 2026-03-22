package com.example.cinema.repository;

import com.example.cinema.entity.Film;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FilmRepository extends CrudRepository<Film,Long> {
    List<Film> findByGenre(String genre);

}
