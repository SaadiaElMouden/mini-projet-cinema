package com.example.cinema.service;

import com.example.cinema.entity.Film;
import com.example.cinema.repository.FilmRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilmService {

    private final FilmRepository filmRepository;

    public FilmService(FilmRepository filmRepository) {
        this.filmRepository = filmRepository;
    }

    public List<Film> getAllFilms() {
        return (List<Film>) filmRepository.findAll();

    }
    public Film saveFilm(Film film) {
        return filmRepository.save(film);
    }
    public Film getFilmById(Long id) {
        return filmRepository.findById(id).orElse(null);
    }

    public void deleteFilm(Long id) {
        filmRepository.deleteById(id);
    }
    public List<Film> getFilmsByGenre(String genre) {
        return filmRepository.findByGenre(genre);
    }
}
