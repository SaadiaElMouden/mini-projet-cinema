package com.example.cinema.repository;

import com.example.cinema.entity.Seance;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SeanceRepository  extends CrudRepository<Seance,Long> {

List<Seance> findBySalle(String salle);
List<Seance> findByDateHeureBetween(LocalDateTime debut, LocalDateTime fin);

}
