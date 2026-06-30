package com.trabalho.senai.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.trabalho.senai.model.Evento;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {
}
