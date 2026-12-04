package com.proyecto.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.proyecto.model.Autor;

public interface AutorRepository extends JpaRepository<Autor, Long> {

    // Borrar autores por localidad
    @Transactional
    void deleteByLocalidad(String localidad);

    // Borrar autores nacidos antes de una fecha
    @Transactional
    void deleteByFechaNacimientoBefore(LocalDate fecha);

    // Buscar por nombre y apellidos
    List<Autor> findByNombreContainingIgnoreCaseAndApellidosContainingIgnoreCase(String nombre, String apellidos);

    // Buscar autores asociados a una agrupación
    @Query("SELECT a FROM Autor a JOIN a.agrupaciones g WHERE g.id = :agrupacionId")
    List<Autor> findByAgrupacionId(@Param("agrupacionId") Long agrupacionId);

    // Buscar autores no asociados a una agrupación
    @Query("SELECT a FROM Autor a WHERE a.id NOT IN "
         + "(SELECT a2.id FROM Autor a2 JOIN a2.agrupaciones g WHERE g.id = :agrupacionId)")
    List<Autor> findNoAsociadosA(@Param("agrupacionId") Long agrupacionId);

}
