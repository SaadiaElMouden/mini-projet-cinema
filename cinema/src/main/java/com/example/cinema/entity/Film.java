package com.example.cinema.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Entity
public class Film {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Le titre du film est obligatoire")
    private String titre;
    @NotBlank(message = "Le genre du film est obligatoire")
    private String genre;
    @Min(value = 1, message = "La durée du film doit être supérieure à 0")
    private int dureeMin;
    @OneToMany(mappedBy = "film")
    private java.util.List<Seance> seances;

    public Film() {
    }

    public Film(String titre, String genre, int dureeMin) {
        this.titre = titre;
        this.genre = genre;
        this.dureeMin = dureeMin;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getDureeMin() {
        return dureeMin;
    }

    public void setDureeMin(int dureeMin) {
        this.dureeMin = dureeMin;
    }

    public List<Seance> getSeances() {
        return seances;
    }

    public void setSeances(List<Seance> seances) {
        this.seances = seances;
    }
}
