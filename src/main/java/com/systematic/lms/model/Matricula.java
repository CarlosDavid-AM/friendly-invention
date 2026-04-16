package com.systematic.lms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "matriculas")
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idmatricula")
    private Long idMatricula;

    @ManyToOne
    @JoinColumn(name = "idcapacitacion", referencedColumnName = "idcapacitacion", nullable = false)
    private Capacitacion capacitacion;

    @Column(name = "fechamatricula")
    private LocalDateTime fechaMatricula;

    @Column(name = "becaporcentual")
    private Double becaPorcentual;

    @ManyToOne
    @JoinColumn(name = "idalumno", referencedColumnName = "idusuario", nullable = false)
    private Usuario alumno;

    @ManyToOne
    @JoinColumn(name = "idadministrador", referencedColumnName = "idusuario")
    private Usuario administrador;

    @Column(name = "estado", length = 20)
    private String estado;

    @OneToMany(mappedBy = "matricula")
    private List<Pago> pagos;

    @OneToMany(mappedBy = "matricula")
    private List<Progreso> progresos;

    @OneToMany(mappedBy = "matricula")
    private List<Asistencia> asistencias;

    @OneToMany(mappedBy = "matricula")
    private List<IntentoEvaluacion> intentos;
}