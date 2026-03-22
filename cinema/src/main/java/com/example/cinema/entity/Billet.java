package com.example.cinema.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.Date;

@Entity
public class Billet {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @Min(value = 0, message = "Le prix du billet doit être supérieur ou égal à 0")
    private Double prix;

    @NotBlank(message = "Le statut du billet est obligatoire")
    private String statut;

    @NotNull(message = "La date d'achat du billet est obligatoire")
    private LocalDate dateAchat;

    @ManyToOne
    @JoinColumn(name = "seance_id")
    private Seance seance;

    public Billet() {
    }

    public Billet(Double prix, String statut, @NotNull LocalDate dateAchat, Seance seance) {
        this.prix = prix;
        this.statut = statut;
        this.dateAchat = dateAchat;
        this.seance = seance;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getPrix() {
        return prix;
    }

    public void setPrix(Double prix) {
        this.prix = prix;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public LocalDate getDateAchat() {
        return dateAchat;
    }

    public void setDateAchat(LocalDate dateAchat) {
        this.dateAchat = dateAchat;
    }

    public Seance getSeance() {
        return seance;
    }

    public void setSeance(Seance seance) {
        this.seance = seance;
    }
}
