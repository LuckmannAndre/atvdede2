package com.example.atvdede2.Repository;

import com.example.atvdede2.Modelo.Partida;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
public interface PartidaRepository extends JpaRepository<Partida, Long> {
    List<Partida> findAllByOrderByDataPartidaDesc();
}

