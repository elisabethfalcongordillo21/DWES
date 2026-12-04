package com.proyecto.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.proyecto.model.Agrupacion;

public interface AgrupacionRepository extends JpaRepository<Agrupacion, Long> {

    // Buscar por localidad y modalidad
    List<Agrupacion> findByLocalidadAndModalidadId(String localidad, Long modalidadId);

    // Buscar por nombre y localidad
    List<Agrupacion> findByNombreContainingIgnoreCaseAndLocalidadContainingIgnoreCase(String nombre, String localidad);

    // Ordenar por nombre
    List<Agrupacion> findAllByOrderByNombreAsc();

    // Contar agrupaciones por modalidad
    long countByModalidadId(Long modalidadId);

    // Mostrar las 5 agrupaciones más antiguas
    List<Agrupacion> findTop5ByOrderByAnioFundacionAsc();

    // Buscar por nombre o descripción
    @Query("SELECT a FROM Agrupacion a WHERE LOWER(a.nombre) LIKE LOWER(CONCAT('%', :texto, '%')) "
         + "OR LOWER(a.descripcion) LIKE LOWER(CONCAT('%', :texto, '%'))")
    List<Agrupacion> buscarPorTexto(@Param("texto") String texto);

}
