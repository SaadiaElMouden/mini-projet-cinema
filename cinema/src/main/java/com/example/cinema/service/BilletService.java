package com.example.cinema.service;

import com.example.cinema.entity.Billet;
import com.example.cinema.entity.Film;
import com.example.cinema.entity.Seance;
import com.example.cinema.repository.BilletRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BilletService {

    private final BilletRepository billetRepository;

    public BilletService(BilletRepository billetRepository) {
        this.billetRepository = billetRepository;
    }

    public List<Billet> getAllBillets() {
        return (List<Billet>) billetRepository.findAll();

    }
    public Billet saveBillet(Billet billet) {
        return billetRepository.save(billet);
    }
    public Billet getBilletById(Long id) {
        return billetRepository.findById(id).orElse(null);
    }

    public void deleteBillet(Long id) {
        billetRepository.deleteById(id);
    }

    public List<Billet> getBilletsByStatut(String statut) {
        return billetRepository.findByStatut(statut);
    }
}
