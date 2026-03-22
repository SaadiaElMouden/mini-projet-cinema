package com.example.cinema.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
public class Seance {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La date et l'heure de la séance sont obligatoires")
    private LocalDateTime dateHeure;

    @NotBlank(message = "La salle de la séance est obligatoire")
    private String salle;

    @NotBlank(message = "La version de la séance est obligatoire")
    private String version;

    @ManyToOne
    @JoinColumn(name = "film_id")
    private Film film;

    public Seance() {
    }

    public Seance(LocalDateTime dateHeure, String salle, String version, Film film) {
        this.dateHeure = dateHeure;
        this.salle = salle;
        this.version = version;
        this.film = film;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDateHeure() {
        return dateHeure;
    }

    public void setDateHeure(LocalDateTime dateHeure) {
        this.dateHeure = dateHeure;
    }

    public String getSalle() {
        return salle;
    }

    public void setSalle(String salle) {
        this.salle = salle;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }
}
