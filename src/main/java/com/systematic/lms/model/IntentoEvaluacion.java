package com.systematic.lms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "intentosevaluaciones")
public class IntentoEvaluacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idintentoevaluacion")
    private Long idIntentoEvaluacion;

    @ManyToOne
    @JoinColumn(name = "idmatricula", referencedColumnName = "idmatricula", nullable = false)
    private Matricula matricula;

    @ManyToOne
    @JoinColumn(name = "idevaluacion", referencedColumnName = "idevaluacion", nullable = false)
    private Evaluacion evaluacion;

    @Column(name = "numintento")
    private Integer numIntento;

    @Column(name = "fecha")
    private LocalDateTime fecha;

    @Column(name = "puntaje")
    private Double puntaje;
}