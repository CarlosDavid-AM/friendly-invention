package com.systematic.lms.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "alternativas")
public class Alternativa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idalternativa")
    private Long idAlternativa;

    @ManyToOne
    @JoinColumn(name = "idpregunta", referencedColumnName = "idpregunta", nullable = false)
    private Pregunta pregunta;

    @Column(name = "textoopcion", columnDefinition = "TEXT", nullable = false)
    private String textoOpcion;

    @Column(name = "respuestacorrecta")
    private Boolean respuestaCorrecta;
}