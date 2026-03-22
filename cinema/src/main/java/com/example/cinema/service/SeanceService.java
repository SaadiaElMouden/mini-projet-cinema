package com.example.cinema.service;


import com.example.cinema.entity.Film;
import com.example.cinema.entity.Seance;
import com.example.cinema.repository.SeanceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SeanceService {

    private final SeanceRepository seanceRepository;

    public SeanceService(SeanceRepository seanceRepository) {
        this.seanceRepository = seanceRepository;
    }


    public List<Seance> getAllSeances() {
        return (List<Seance>) seanceRepository.findAll();

    }
    public Seance saveSeance(Seance seance) {
        return seanceRepository.save(seance);
    }
    public Seance getSeanceById(Long id) {
        return seanceRepository.findById(id).orElse(null);
    }

    public void deleteSeance(Long id) {
        seanceRepository.deleteById(id);
    }
    public List<Seance> getSeancesBySalle(String salle) {
        return seanceRepository.findBySalle(salle);
    }
     public List<Seance> getSeancesByDateHeureBetween(LocalDateTime debut, LocalDateTime fin) {
        return seanceRepository.findByDateHeureBetween(debut, fin);
    }
}
