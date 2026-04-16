package com.systematic.lms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "progresos")
public class Progreso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idprogreso")
    private Long idProgreso;

    @ManyToOne
    @JoinColumn(name = "idmatricula", referencedColumnName = "idmatricula", nullable = false)
    private Matricula matricula;

    @ManyToOne
    @JoinColumn(name = "idcontenido", referencedColumnName = "idcontenido", nullable = false)
    private Contenido contenido;

    @Column(name = "porcentaje")
    private Double porcentaje;

    @Column(name = "fechaactividad")
    private LocalDateTime fechaActividad;

    @Column(name = "estado", length = 20)
    private String estado;
}