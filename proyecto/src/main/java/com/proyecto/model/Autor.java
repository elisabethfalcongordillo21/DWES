package com.proyecto.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String apellidos;
    private String apodo;
    private LocalDate fechaNacimiento;
    private String localidad;

    @Column(length = 3000)
    private String biografia;

    @ManyToMany
    @JoinTable(name = "autor_agrupacion",
            joinColumns = @JoinColumn(name = "autor_id"),
            inverseJoinColumns = @JoinColumn(name = "agrupacion_id"))
    private List<Agrupacion> agrupaciones = new ArrayList<>();

    @OneToMany(mappedBy = "autor")
    private List<Cancion> canciones = new ArrayList<>();
}
