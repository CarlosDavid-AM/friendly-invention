package com.systematic.lms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Entity
@Table(name = "cursos")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idcurso")
    private Long idCurso;

    @ManyToOne
    @JoinColumn(name = "idespecialidad", referencedColumnName = "idespecialidad", nullable = false)
    private Especialidad especialidad;

    @Column(name = "pathbanner", length = 255)
    private String pathBanner;

    @Column(name = "titulo", length = 150, nullable = false)
    private String titulo;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "cantidadhoras")
    private Integer cantidadHoras;

    @Column(name = "precioreferencial", precision = 10, scale = 2)
    private BigDecimal precioReferencial;

    @OneToMany(mappedBy = "curso")
    private List<Capacitacion> capacitaciones;
}