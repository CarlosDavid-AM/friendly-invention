package com.systematic.lms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "preguntas")
public class Pregunta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idpregunta")
    private Long idPregunta;

    @ManyToOne
    @JoinColumn(name = "idevaluacion", referencedColumnName = "idevaluacion", nullable = false)
    private Evaluacion evaluacion;

    @Column(name = "textopregunta", columnDefinition = "TEXT", nullable = false)
    private String textoPregunta;

    @Column(name = "puntaje")
    private Double puntaje;

    @Column(name = "orden")
    private Integer orden;

    @OneToMany(mappedBy = "pregunta")
    private List<Alternativa> alternativas;
}