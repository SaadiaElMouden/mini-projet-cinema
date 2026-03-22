package com.example.cinema.controller;

import com.example.cinema.entity.Film;
import com.example.cinema.entity.Seance;
import com.example.cinema.service.FilmService;
import com.example.cinema.service.SeanceService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/seances")
public class SeanceController {

    private final SeanceService seanceService;
    private final FilmService filmService;

    public SeanceController(SeanceService seanceService, FilmService filmService) {
        this.seanceService = seanceService;
        this.filmService = filmService;
    }

    @GetMapping
    public String listSeances(Model model) {
        model.addAttribute("seances", seanceService.getAllSeances());
        return "seances/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("seance", new Seance());
        model.addAttribute("films", filmService.getAllFilms());
        return "seances/form";
    }

    @PostMapping("/save")
    public String saveSeance(@Valid @ModelAttribute("seance") Seance seance,
                             BindingResult result,
                             @RequestParam("filmId") Long filmId,
                             Model model) {

        if (result.hasErrors()) {
            model.addAttribute("films", filmService.getAllFilms());
            return "seances/form";
        }

        Film film = filmService.getFilmById(filmId);
        seance.setFilm(film);

        seanceService.saveSeance(seance);
        return "redirect:/seances";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Seance seance = seanceService.getSeanceById(id);

        model.addAttribute("seance", seance);
        model.addAttribute("films", filmService.getAllFilms());
        return "seances/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteSeance(@PathVariable Long id) {
        seanceService.deleteSeance(id);
        return "redirect:/seances";
    }
}