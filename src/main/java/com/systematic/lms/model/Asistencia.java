package com.systematic.lms.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "asistencias")
public class Asistencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idasistencia")
    private Long idAsistencia;

    @ManyToOne
    @JoinColumn(name = "idhorario", referencedColumnName = "idhorario", nullable = false)
    private Horario horario;

    @Column(name = "asistencia")
    private Boolean asistencia;

    @ManyToOne
    @JoinColumn(name = "idmatricula", referencedColumnName = "idmatricula", nullable = false)
    private Matricula matricula;
}