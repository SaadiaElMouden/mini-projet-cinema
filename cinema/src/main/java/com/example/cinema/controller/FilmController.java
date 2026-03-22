package com.example.cinema.controller;


import com.example.cinema.entity.Film;
import com.example.cinema.service.FilmService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/films")
public class FilmController {
    private final FilmService filmService;

    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }

    @GetMapping
    public String listFilms(Model model){
        model.addAttribute("films",filmService.getAllFilms());
        return "films/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model){
        model.addAttribute("film",new Film());
        return "films/form";
    }
    @PostMapping("/save")
    public String saveFilm(@Valid @ModelAttribute("film") Film film, BindingResult result){
        if (result.hasErrors()){
            return "films/form";
        }
        filmService.saveFilm(film);
        return "redirect:/films";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model){
        model.addAttribute("film",filmService.getFilmById(id));
        return "films/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteFilm(@PathVariable Long id){
        filmService.deleteFilm(id);
        return "redirect:/films";
    }
}
