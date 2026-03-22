package com.example.cinema.repository;

import com.example.cinema.entity.Billet;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BilletRepository extends CrudRepository<Billet,Long> {
    List<Billet> findByStatut(String statut);
}
