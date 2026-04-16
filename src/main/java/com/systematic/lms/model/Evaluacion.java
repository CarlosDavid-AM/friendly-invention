package com.systematic.lms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "evaluaciones")
public class Evaluacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idevaluacion")
    private Long idEvaluacion;

    @ManyToOne
    @JoinColumn(name = "idcapacitacion", referencedColumnName = "idcapacitacion", nullable = false)
    private Capacitacion capacitacion;

    @Column(name = "titulo", length = 150)
    private String titulo;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "fechainicio")
    private LocalDateTime fechaInicio;

    @Column(name = "fechafin")
    private LocalDateTime fechaFin;

    @Column(name = "intentospermitidos")
    private Integer intentosPermitidos;

    @Column(name = "activo")
    private Boolean activo;

    @OneToMany(mappedBy = "evaluacion")
    private List<Pregunta> preguntas;

    @OneToMany(mappedBy = "evaluacion")
    private List<IntentoEvaluacion> intentos;
}