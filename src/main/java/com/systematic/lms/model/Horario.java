package com.systematic.lms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
@Entity
@Table(name = "horarios")
public class Horario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idhorario")
    private Long idHorario;

    @ManyToOne
    @JoinColumn(name = "idcapacitacion", referencedColumnName = "idcapacitacion", nullable = false)
    private Capacitacion capacitacion;

    @Column(name = "fecha")
    private LocalDate fecha;

    @Column(name = "inicio")
    private LocalTime inicio;

    @Column(name = "fin")
    private LocalTime fin;

    @OneToMany(mappedBy = "horario")
    private List<Asistencia> asistencias;
}