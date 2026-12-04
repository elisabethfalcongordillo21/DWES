package com.proyecto.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Agrupacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(length = 2000)
    private String descripcion;

    private String localidad;
    private Integer anioFundacion;
    private String fotoUrl;

    @ManyToOne
    @JoinColumn(name = "modalidad_id")
    private Modalidad modalidad;

    @OneToOne(mappedBy = "agrupacion", cascade = CascadeType.ALL)
    private Tipo tipo;

    @OneToMany(mappedBy = "agrupacion")
    private List<Participacion> participaciones = new ArrayList<>();

    @ManyToMany(mappedBy = "agrupaciones")
    private List<Autor> autores = new ArrayList<>();
}
