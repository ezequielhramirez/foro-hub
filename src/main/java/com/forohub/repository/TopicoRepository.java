package com.forohub.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.forohub.model.Topico;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
    // Aquí se pueden agregar métodos personalizados para consultas específicas
}
