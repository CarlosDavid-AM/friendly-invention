package com.systematic.lms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "capacitaciones")
public class Capacitacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idcapacitacion")
    private Long idCapacitacion;

    @ManyToOne
    @JoinColumn(name = "idcurso", referencedColumnName = "idcurso", nullable = false)
    private Curso curso;

    @Column(name = "modalidad", length = 50)
    private String modalidad;

    @Column(name = "precio", precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(name = "fechacreacion")
    private LocalDateTime fechaCreacion;

    @ManyToOne
    @JoinColumn(name = "idprofesor", referencedColumnName = "idusuario")
    private Usuario profesor;

    @ManyToOne
    @JoinColumn(name = "idadministrador", referencedColumnName = "idusuario")
    private Usuario administrador;

    @Column(name = "estado", length = 20)
    private String estado;

    @OneToMany(mappedBy = "capacitacion")
    private List<Contenido> contenidos;

    @OneToMany(mappedBy = "capacitacion")
    private List<Evaluacion> evaluaciones;

    @OneToMany(mappedBy = "capacitacion")
    private List<Matricula> matriculas;

    @OneToMany(mappedBy = "capacitacion")
    private List<Horario> horarios;
}