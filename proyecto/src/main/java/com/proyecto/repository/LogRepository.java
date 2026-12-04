package com.proyecto.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.model.Log;

public interface LogRepository extends JpaRepository<Log, Long> {

    // Ordenar los logs del más reciente al más antiguo
    Page<Log> findAllByOrderByFechaDesc(Pageable pageable);

}